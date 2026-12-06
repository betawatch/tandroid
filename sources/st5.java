// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class st5 implements iva, hha {
    public static final st5 c;
    public static final st5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new st5(b, true);
        d = new st5(b, false);
    }

    public st5(tx7 tx7Var, sx7 sx7Var) {
        this.a = (byte) 3;
        byte b = sx7Var.a;
        ByteBuffer byteBuffer = sx7Var.b;
        u4f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ef1 ef1Var = new ef1(min, bArr);
        if (tx7Var.a) {
            throw new rx7();
        }
        if (ef1Var.e()) {
            this.b = false;
            return;
        }
        int f = ef1Var.f(2);
        boolean e = ef1Var.e();
        if (tx7Var.b) {
            throw new rx7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ef1Var.e();
        ef1Var.m();
        if (!tx7Var.d) {
            throw new rx7();
        }
        if (ef1Var.e()) {
            if (!tx7Var.e) {
                throw new rx7();
            }
            ef1Var.m();
        }
        if (tx7Var.c) {
            throw new rx7();
        }
        if (f != 3) {
            ef1Var.m();
        }
        ef1Var.n(tx7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ef1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? yt7.d4 : ef1Var.f(8)) != 0;
    }

    @Override // hha
    public final void a(aga agaVar, int i) {
        yo.d(false);
        yo.E();
    }

    @Override // hha
    public final void b(aga agaVar) {
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // hha
    public final void d(aga agaVar, int i) {
    }

    @Override // hha
    public final void e(aga agaVar) {
        yo.d(false);
        yo.E();
    }

    @Override // hha
    public final void f(aga agaVar, boolean z) {
    }

    @Override // hha
    public final void g(aga agaVar, int i) {
    }

    @Override // hha
    public final void k(aga agaVar, int i) {
    }

    @Override // hha
    public final void l(aga agaVar, String str) {
    }

    @Override // hha
    public final void m(aga agaVar, String str) {
        MediaController z;
        k97 k97Var;
        se1 se1Var = (se1) agaVar;
        if (se1Var != null) {
            r4f.e("Must be called from the main thread.");
            vg9 vg9Var = se1Var.j;
            if (vg9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = yo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            vg9Var.p(new ue1());
            r4f.e("Must be called from the main thread.");
            if (vg9Var.w()) {
                vg9.x(new cjd(vg9Var, (byte) 3));
            } else {
                vg9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                inc incVar = PhotoViewer.r0().G2;
                if (incVar != null) {
                    j = incVar.S();
                }
            } else if (z2 && (k97Var = (z = MediaController.z()).v0) != null) {
                j = z.B(k97Var);
            }
            if (j >= 0) {
                yo.x(j);
            }
            yo.d(true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
                sb.append(!this.b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ st5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public st5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public st5(Context context, Looper looper, mob mobVar) {
        this.a = (byte) 5;
        new lff(context.getApplicationContext());
        mobVar.a(looper, null);
        mobVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ st5() {
        this.a = (byte) 1;
    }
}
