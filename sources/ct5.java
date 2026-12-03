// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ct5 implements mta, ofa {
    public static final ct5 c;
    public static final ct5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new ct5(b, true);
        d = new ct5(b, false);
    }

    public ct5(cw7 cw7Var, bw7 bw7Var) {
        this.a = (byte) 3;
        byte b = bw7Var.a;
        ByteBuffer byteBuffer = bw7Var.b;
        v2f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (cw7Var.a) {
            throw new aw7();
        }
        if (ze1Var.e()) {
            this.b = false;
            return;
        }
        int f = ze1Var.f(2);
        boolean e = ze1Var.e();
        if (cw7Var.b) {
            throw new aw7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ze1Var.e();
        ze1Var.m();
        if (!cw7Var.d) {
            throw new aw7();
        }
        if (ze1Var.e()) {
            if (!cw7Var.e) {
                throw new aw7();
            }
            ze1Var.m();
        }
        if (cw7Var.c) {
            throw new aw7();
        }
        if (f != 3) {
            ze1Var.m();
        }
        ze1Var.n(cw7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ze1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ds7.d4 : ze1Var.f(8)) != 0;
    }

    @Override // ofa
    public final void a(hea heaVar, int i) {
        so.d(false);
        so.E();
    }

    @Override // ofa
    public final void b(hea heaVar) {
    }

    @Override // ofa
    public final void c(hea heaVar, int i) {
    }

    @Override // ofa
    public final void d(hea heaVar) {
        so.d(false);
        so.E();
    }

    public final void e(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // ofa
    public final void f(hea heaVar, boolean z) {
    }

    @Override // ofa
    public final void j(hea heaVar, int i) {
    }

    @Override // ofa
    public final void k(hea heaVar, int i) {
    }

    @Override // ofa
    public final void m(hea heaVar, String str) {
    }

    @Override // ofa
    public final void o(hea heaVar, String str) {
        MediaController y;
        s87 s87Var;
        me1 me1Var = (me1) heaVar;
        if (me1Var != null) {
            u2f.e("Must be called from the main thread.");
            ef9 ef9Var = me1Var.j;
            if (ef9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = so.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ef9Var.p(new oe1());
            u2f.e("Must be called from the main thread.");
            if (ef9Var.w()) {
                ef9.x(new hhd(ef9Var, (byte) 3));
            } else {
                ef9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                llc llcVar = PhotoViewer.r0().G2;
                if (llcVar != null) {
                    j = llcVar.S();
                }
            } else if (z && (s87Var = (y = MediaController.y()).v0) != null) {
                j = y.A(s87Var);
            }
            if (j >= 0) {
                so.x(j);
            }
            so.d(true);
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

    public /* synthetic */ ct5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ct5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public ct5(Context context, Looper looper, qmb qmbVar) {
        this.a = (byte) 5;
        new qdf(context.getApplicationContext());
        qmbVar.a(looper, null);
        qmbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ ct5() {
        this.a = (byte) 1;
    }
}
