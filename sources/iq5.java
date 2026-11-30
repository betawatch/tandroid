// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iq5 implements hqa, pca {
    public static final iq5 c;
    public static final iq5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new iq5(b, true);
        d = new iq5(b, false);
    }

    public iq5(at7 at7Var, zs7 zs7Var) {
        this.a = (byte) 3;
        byte b = zs7Var.a;
        ByteBuffer byteBuffer = zs7Var.b;
        yye.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        be1 be1Var = new be1(min, bArr);
        if (at7Var.a) {
            throw new ys7();
        }
        if (be1Var.e()) {
            this.b = false;
            return;
        }
        int f = be1Var.f(2);
        boolean e = be1Var.e();
        if (at7Var.b) {
            throw new ys7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : be1Var.e();
        be1Var.m();
        if (!at7Var.d) {
            throw new ys7();
        }
        if (be1Var.e()) {
            if (!at7Var.e) {
                throw new ys7();
            }
            be1Var.m();
        }
        if (at7Var.c) {
            throw new ys7();
        }
        if (f != 3) {
            be1Var.m();
        }
        be1Var.n(at7Var.f);
        if (f != 2 && f != 0 && !e2) {
            be1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ep7.d4 : be1Var.f(8)) != 0;
    }

    @Override // pca
    public final void B(iba ibaVar) {
        fo.d(false);
        fo.E();
    }

    @Override // pca
    public final void C(iba ibaVar, boolean z) {
    }

    @Override // pca
    public final void D(iba ibaVar, int i) {
    }

    @Override // pca
    public final void J(iba ibaVar, int i) {
    }

    @Override // pca
    public final void N(iba ibaVar, String str) {
    }

    @Override // pca
    public final void P(iba ibaVar, String str) {
        MediaController z;
        y57 y57Var;
        od1 od1Var = (od1) ibaVar;
        if (od1Var != null) {
            vye.e("Must be called from the main thread.");
            dc9 dc9Var = od1Var.j;
            if (dc9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            dc9Var.p(new qd1());
            vye.e("Must be called from the main thread.");
            if (dc9Var.w()) {
                dc9.x(new ndd(dc9Var, (byte) 3));
            } else {
                dc9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                bic bicVar = PhotoViewer.q0().G2;
                if (bicVar != null) {
                    j = bicVar.S();
                }
            } else if (z2 && (y57Var = (z = MediaController.z()).v0) != null) {
                j = z.B(y57Var);
            }
            if (j >= 0) {
                fo.x(j);
            }
            fo.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // pca
    public final void m(iba ibaVar, int i) {
        fo.d(false);
        fo.E();
    }

    @Override // pca
    public final void n(iba ibaVar) {
    }

    @Override // pca
    public final void p(iba ibaVar, int i) {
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

    public /* synthetic */ iq5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public iq5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public iq5(Context context, Looper looper, ljb ljbVar) {
        this.a = (byte) 5;
        new w9f(context.getApplicationContext());
        ljbVar.a(looper, null);
        ljbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ iq5() {
        this.a = (byte) 1;
    }
}
