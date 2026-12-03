// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class et5 implements nta, pfa {
    public static final et5 c;
    public static final et5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new et5(b, true);
        d = new et5(b, false);
    }

    public et5(dw7 dw7Var, cw7 cw7Var) {
        this.a = (byte) 3;
        byte b = cw7Var.a;
        ByteBuffer byteBuffer = cw7Var.b;
        v2f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (dw7Var.a) {
            throw new bw7();
        }
        if (af1Var.e()) {
            this.b = false;
            return;
        }
        int f = af1Var.f(2);
        boolean e = af1Var.e();
        if (dw7Var.b) {
            throw new bw7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : af1Var.e();
        af1Var.m();
        if (!dw7Var.d) {
            throw new bw7();
        }
        if (af1Var.e()) {
            if (!dw7Var.e) {
                throw new bw7();
            }
            af1Var.m();
        }
        if (dw7Var.c) {
            throw new bw7();
        }
        if (f != 3) {
            af1Var.m();
        }
        af1Var.n(dw7Var.f);
        if (f != 2 && f != 0 && !e2) {
            af1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? es7.d4 : af1Var.f(8)) != 0;
    }

    @Override // pfa
    public final void a(iea ieaVar, int i) {
        to.d(false);
        to.E();
    }

    @Override // pfa
    public final void b(iea ieaVar) {
    }

    @Override // pfa
    public final void c(iea ieaVar, int i) {
    }

    @Override // pfa
    public final void d(iea ieaVar) {
        to.d(false);
        to.E();
    }

    public final void e(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // pfa
    public final void f(iea ieaVar, boolean z) {
    }

    @Override // pfa
    public final void j(iea ieaVar, int i) {
    }

    @Override // pfa
    public final void k(iea ieaVar, int i) {
    }

    @Override // pfa
    public final void m(iea ieaVar, String str) {
    }

    @Override // pfa
    public final void o(iea ieaVar, String str) {
        MediaController z;
        u87 u87Var;
        ne1 ne1Var = (ne1) ieaVar;
        if (ne1Var != null) {
            u2f.e("Must be called from the main thread.");
            ff9 ff9Var = ne1Var.j;
            if (ff9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = to.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ff9Var.p(new pe1());
            u2f.e("Must be called from the main thread.");
            if (ff9Var.w()) {
                ff9.x(new hhd(ff9Var, (byte) 3));
            } else {
                ff9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                mlc mlcVar = PhotoViewer.r0().G2;
                if (mlcVar != null) {
                    j = mlcVar.S();
                }
            } else if (z2 && (u87Var = (z = MediaController.z()).v0) != null) {
                j = z.B(u87Var);
            }
            if (j >= 0) {
                to.x(j);
            }
            to.d(true);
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

    public /* synthetic */ et5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public et5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public et5(Context context, Looper looper, rmb rmbVar) {
        this.a = (byte) 5;
        new qdf(context.getApplicationContext());
        rmbVar.a(looper, null);
        rmbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ et5() {
        this.a = (byte) 1;
    }
}
