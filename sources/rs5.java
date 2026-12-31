// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rs5 implements zqa, uda {
    public static final rs5 c;
    public static final rs5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new rs5(b, true);
        d = new rs5(b, false);
    }

    public rs5(rw7 rw7Var, qw7 qw7Var) {
        this.a = (byte) 3;
        byte b = qw7Var.a;
        ByteBuffer byteBuffer = qw7Var.b;
        a7i.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (rw7Var.a) {
            throw new pw7();
        }
        if (af1Var.e()) {
            this.b = false;
            return;
        }
        int f = af1Var.f(2);
        boolean e = af1Var.e();
        if (rw7Var.b) {
            throw new pw7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : af1Var.e();
        af1Var.m();
        if (!rw7Var.d) {
            throw new pw7();
        }
        if (af1Var.e()) {
            if (!rw7Var.e) {
                throw new pw7();
            }
            af1Var.m();
        }
        if (rw7Var.c) {
            throw new pw7();
        }
        if (f != 3) {
            af1Var.m();
        }
        af1Var.n(rw7Var.f);
        if (f != 2 && f != 0 && !e2) {
            af1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ws7.d4 : af1Var.f(8)) != 0;
    }

    @Override // uda
    public final void E(tca tcaVar, boolean z) {
    }

    @Override // uda
    public final void V(tca tcaVar, int i) {
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // uda
    public final void g0(tca tcaVar, int i) {
    }

    @Override // uda
    public final void h(tca tcaVar, int i) {
        up.e(false);
        up.G();
    }

    @Override // uda
    public final void r(tca tcaVar) {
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

    @Override // uda
    public final void x(tca tcaVar, int i) {
    }

    @Override // uda
    public final void y(tca tcaVar) {
        up.e(false);
        up.G();
    }

    @Override // uda
    public final void y0(tca tcaVar, String str) {
    }

    @Override // uda
    public final void z0(tca tcaVar, String str) {
        MediaController x;
        z77 z77Var;
        oe1 oe1Var = (oe1) tcaVar;
        if (oe1Var != null) {
            z6i.e("Must be called from the main thread.");
            ie9 ie9Var = oe1Var.j;
            if (ie9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = up.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ie9Var.p(new qe1());
            z6i.e("Must be called from the main thread.");
            if (ie9Var.w()) {
                ie9.x(new sjg(ie9Var, (byte) 3));
            } else {
                ie9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                bof bofVar = PhotoViewer.q0().J2;
                if (bofVar != null) {
                    j = bofVar.S();
                }
            } else if (z && (z77Var = (x = MediaController.x()).y0) != null) {
                j = x.z(z77Var);
            }
            if (j >= 0) {
                up.z(j);
            }
            up.e(true);
        }
    }

    public /* synthetic */ rs5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rs5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public rs5(Context context, Looper looper, xjb xjbVar) {
        this.a = (byte) 5;
        new shf(context.getApplicationContext());
        xjbVar.a(looper, null);
        xjbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ rs5() {
        this.a = (byte) 1;
    }
}
