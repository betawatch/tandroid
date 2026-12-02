// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dt5 implements nta, pfa {
    public static final dt5 c;
    public static final dt5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new dt5(b, true);
        d = new dt5(b, false);
    }

    public dt5(dw7 dw7Var, cw7 cw7Var) {
        this.a = (byte) 3;
        byte b = cw7Var.a;
        ByteBuffer byteBuffer = cw7Var.b;
        w2f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (dw7Var.a) {
            throw new bw7();
        }
        if (ze1Var.e()) {
            this.b = false;
            return;
        }
        int f = ze1Var.f(2);
        boolean e = ze1Var.e();
        if (dw7Var.b) {
            throw new bw7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ze1Var.e();
        ze1Var.m();
        if (!dw7Var.d) {
            throw new bw7();
        }
        if (ze1Var.e()) {
            if (!dw7Var.e) {
                throw new bw7();
            }
            ze1Var.m();
        }
        if (dw7Var.c) {
            throw new bw7();
        }
        if (f != 3) {
            ze1Var.m();
        }
        ze1Var.n(dw7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ze1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? es7.d4 : ze1Var.f(8)) != 0;
    }

    @Override // pfa
    public final void a(iea ieaVar, int i) {
        so.d(false);
        so.E();
    }

    @Override // pfa
    public final void b(iea ieaVar) {
    }

    @Override // pfa
    public final void c(iea ieaVar, int i) {
    }

    @Override // pfa
    public final void d(iea ieaVar) {
        so.d(false);
        so.E();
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
        MediaController y;
        t87 t87Var;
        me1 me1Var = (me1) ieaVar;
        if (me1Var != null) {
            v2f.e("Must be called from the main thread.");
            ff9 ff9Var = me1Var.j;
            if (ff9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = so.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ff9Var.p(new oe1());
            v2f.e("Must be called from the main thread.");
            if (ff9Var.w()) {
                ff9.x(new ihd(ff9Var, (byte) 3));
            } else {
                ff9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                mlc mlcVar = PhotoViewer.r0().G2;
                if (mlcVar != null) {
                    j = mlcVar.S();
                }
            } else if (z && (t87Var = (y = MediaController.y()).v0) != null) {
                j = y.A(t87Var);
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

    public /* synthetic */ dt5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dt5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public dt5(Context context, Looper looper, rmb rmbVar) {
        this.a = (byte) 5;
        new rdf(context.getApplicationContext());
        rmbVar.a(looper, null);
        rmbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ dt5() {
        this.a = (byte) 1;
    }
}
