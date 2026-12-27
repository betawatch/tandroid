// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p16 implements y6b, qsa {
    public static final p16 c;
    public static final p16 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new p16(b, true);
        d = new p16(b, false);
    }

    public p16(z68 z68Var, y68 y68Var) {
        this.a = (byte) 3;
        byte b = y68Var.a;
        ByteBuffer byteBuffer = y68Var.b;
        i4h.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        xg1 xg1Var = new xg1(min, bArr);
        if (z68Var.a) {
            throw new x68();
        }
        if (xg1Var.e()) {
            this.b = false;
            return;
        }
        int f = xg1Var.f(2);
        boolean e = xg1Var.e();
        if (z68Var.b) {
            throw new x68();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : xg1Var.e();
        xg1Var.m();
        if (!z68Var.d) {
            throw new x68();
        }
        if (xg1Var.e()) {
            if (!z68Var.e) {
                throw new x68();
            }
            xg1Var.m();
        }
        if (z68Var.c) {
            throw new x68();
        }
        if (f != 3) {
            xg1Var.m();
        }
        xg1Var.n(z68Var.f);
        if (f != 2 && f != 0 && !e2) {
            xg1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? e38.d4 : xg1Var.f(8)) != 0;
    }

    @Override // qsa
    public final void C(jra jraVar, String str) {
    }

    @Override // qsa
    public final void D(jra jraVar, String str) {
        MediaController x;
        vh7 vh7Var;
        lg1 lg1Var = (lg1) jraVar;
        if (lg1Var != null) {
            g4h.e("Must be called from the main thread.");
            fr9 fr9Var = lg1Var.j;
            if (fr9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            fr9Var.p(new ng1());
            g4h.e("Must be called from the main thread.");
            if (fr9Var.w()) {
                fr9.x(new cif(fr9Var, (byte) 3));
            } else {
                fr9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                rle rleVar = PhotoViewer.s0().J2;
                if (rleVar != null) {
                    j = rleVar.S();
                }
            } else if (z && (vh7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(vh7Var);
            }
            if (j >= 0) {
                fq.x(j);
            }
            fq.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // qsa
    public final void d(jra jraVar, int i) {
        fq.d(false);
        fq.E();
    }

    @Override // qsa
    public final void m(jra jraVar) {
    }

    @Override // qsa
    public final void n(jra jraVar, int i) {
    }

    @Override // qsa
    public final void o(jra jraVar) {
        fq.d(false);
        fq.E();
    }

    @Override // qsa
    public final void r(jra jraVar, boolean z) {
    }

    @Override // qsa
    public final void t(jra jraVar, int i) {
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

    @Override // qsa
    public final void y(jra jraVar, int i) {
    }

    public /* synthetic */ p16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public p16(Context context, Looper looper, y0c y0cVar) {
        this.a = (byte) 5;
        new s8f(context.getApplicationContext());
        y0cVar.a(looper, null);
        y0cVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ p16() {
        this.a = (byte) 1;
    }
}
