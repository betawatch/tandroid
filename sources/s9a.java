// default package

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s9a implements l21 {
    public final HandlerThread a;
    public final Handler b;
    public final i31 c;
    public final m9a d;
    public final w21 e;
    public ae4 f;
    public r9a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final i8a n = new i8a(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public s9a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, m9a m9aVar) {
        this.d = m9aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new i31(i, inputGroupCall, i2, true, new dj2(this, (byte) 5), new jk9((Object) this, (byte) 19));
        this.e = new w21(this, false);
    }

    @Override // l21
    public final void a(String str) {
        if (g41.a) {
            tk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // l21
    public final void b(float f) {
        ae4 ae4Var = this.f;
        if (ae4Var != null) {
            ae4Var.b(new ow8(f));
        }
    }

    @Override // l21
    public final void c(s21 s21Var) {
        int i;
        boolean z;
        n67 n67Var;
        ly3 j;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s21Var.c;
            int i2 = s21Var.b;
            long j2 = s21Var.a;
            lf0 a = lf0.a(s21Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j2);
                return;
            }
            byte[] bArr2 = s21Var.c;
            int i3 = a.b;
            h81 h81Var = new h81(Arrays.copyOfRange(bArr2, i3, i + i3));
            xc8 xc8Var = new xc8(new ov9((byte) 9), (byte) 26);
            Object obj = new Object();
            sye syeVar = new sye();
            Uri parse = Uri.parse("tgstream://part/" + j2);
            s67 s67Var = s67.g;
            g67 g67Var = new g67();
            j67 j67Var = new j67();
            List list = Collections.EMPTY_LIST;
            bw4 bw4Var = b16.b;
            zq9 zq9Var = zq9.e;
            l67 l67Var = new l67();
            o67 o67Var = o67.d;
            alf.q(j67Var.b == null || j67Var.a != null);
            if (parse != null) {
                k67 k67Var = j67Var.a != null ? new k67(j67Var) : null;
                z = false;
                n67Var = new n67(parse, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
            } else {
                z = false;
                n67Var = null;
            }
            s67 s67Var2 = new s67("", new i67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
            s67Var2.b.getClass();
            boolean z2 = z;
            s67Var2.b.getClass();
            k67 k67Var2 = s67Var2.b.c;
            if (k67Var2 == null) {
                j = ly3.u;
            } else {
                synchronized (obj) {
                    j = k67Var2.equals(null) ? null : b73.j(k67Var2);
                    j.getClass();
                }
            }
            wd9 wd9Var = new wd9(s67Var2, h81Var, xc8Var, j, syeVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                ax2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            ae4 ae4Var = this.f;
            ae4Var.B1();
            List singletonList = Collections.singletonList(wd9Var);
            ae4Var.B1();
            ae4Var.Q0(ae4Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j2));
            if (!isEmpty) {
                if (this.l) {
                    this.l = z2;
                    this.f.k1(arrayDeque.size() - 1, 0L, z2);
                    return;
                }
                return;
            }
            long j3 = this.k;
            long max = j3 >= 0 ? Math.max(0L, j3 - j2) : 0L;
            this.k = -1L;
            this.f.k1(z2 ? 1 : 0, max, z2);
            this.f.d();
        }
    }

    @Override // l21
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // l21
    public final void e(c21 c21Var) {
        this.c.b(c21Var);
    }

    @Override // l21
    public final void f() {
        m9a m9aVar = this.d;
        if (m9aVar != null) {
            m9aVar.onRejoinRequested();
        }
    }

    @Override // l21
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // l21
    public final ri i(p21 p21Var, o21 o21Var) {
        return this.c.a(p21Var, o21Var);
    }

    @Override // l21
    public final k21 j(Runnable runnable, long j) {
        byte b = 0;
        k9a k9aVar = new k9a(this, runnable, b);
        this.b.postDelayed(k9aVar, Math.max(0L, j));
        return new l9a(this, k9aVar, b);
    }

    public final void k(boolean z) {
        this.b.post(new ad8((byte) 9, (Object) this, z));
    }

    public final void l(r9a r9aVar, Runnable runnable) {
        if (this.b.post(new dd9(this, r9aVar, runnable, (byte) 18)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // l21
    public final void g(long j, int i, long j2) {
    }
}
