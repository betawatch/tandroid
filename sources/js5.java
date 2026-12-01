// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class js5 implements tsa, zea {
    public static final js5 c;
    public static final js5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new js5(b, true);
        d = new js5(b, false);
    }

    public js5(mv7 mv7Var, lv7 lv7Var) {
        this.a = (byte) 3;
        byte b = lv7Var.a;
        ByteBuffer byteBuffer = lv7Var.b;
        x1f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(min, bArr);
        if (mv7Var.a) {
            throw new kv7();
        }
        if (ne1Var.e()) {
            this.b = false;
            return;
        }
        int f = ne1Var.f(2);
        boolean e = ne1Var.e();
        if (mv7Var.b) {
            throw new kv7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ne1Var.e();
        ne1Var.m();
        if (!mv7Var.d) {
            throw new kv7();
        }
        if (ne1Var.e()) {
            if (!mv7Var.e) {
                throw new kv7();
            }
            ne1Var.m();
        }
        if (mv7Var.c) {
            throw new kv7();
        }
        if (f != 3) {
            ne1Var.m();
        }
        ne1Var.n(mv7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ne1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? nr7.d4 : ne1Var.f(8)) != 0;
    }

    @Override // zea
    public final void C(sda sdaVar) {
        fo.d(false);
        fo.E();
    }

    @Override // zea
    public final void E(sda sdaVar, boolean z) {
    }

    @Override // zea
    public final void F(sda sdaVar, int i) {
    }

    @Override // zea
    public final void L(sda sdaVar, int i) {
    }

    @Override // zea
    public final void Q(sda sdaVar, String str) {
    }

    @Override // zea
    public final void S(sda sdaVar, String str) {
        MediaController z;
        a87 a87Var;
        ae1 ae1Var = (ae1) sdaVar;
        if (ae1Var != null) {
            w1f.e("Must be called from the main thread.");
            oe9 oe9Var = ae1Var.j;
            if (oe9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            oe9Var.p(new ce1());
            w1f.e("Must be called from the main thread.");
            if (oe9Var.w()) {
                oe9.x(new igd(oe9Var, (byte) 3));
            } else {
                oe9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                okc okcVar = PhotoViewer.r0().G2;
                if (okcVar != null) {
                    j = okcVar.S();
                }
            } else if (z2 && (a87Var = (z = MediaController.z()).v0) != null) {
                j = z.B(a87Var);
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

    @Override // zea
    public final void o(sda sdaVar, int i) {
        fo.d(false);
        fo.E();
    }

    @Override // zea
    public final void q(sda sdaVar) {
    }

    @Override // zea
    public final void r(sda sdaVar, int i) {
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

    public /* synthetic */ js5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public js5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public js5(Context context, Looper looper, xlb xlbVar) {
        this.a = (byte) 5;
        new qcf(context.getApplicationContext());
        xlbVar.a(looper, null);
        xlbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ js5() {
        this.a = (byte) 1;
    }
}
