// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class is5 implements usa, afa {
    public static final is5 c;
    public static final is5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new is5(b, true);
        d = new is5(b, false);
    }

    public is5(nv7 nv7Var, mv7 mv7Var) {
        this.a = (byte) 3;
        byte b = mv7Var.a;
        ByteBuffer byteBuffer = mv7Var.b;
        y1f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(min, bArr);
        if (nv7Var.a) {
            throw new lv7();
        }
        if (ne1Var.e()) {
            this.b = false;
            return;
        }
        int f = ne1Var.f(2);
        boolean e = ne1Var.e();
        if (nv7Var.b) {
            throw new lv7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ne1Var.e();
        ne1Var.m();
        if (!nv7Var.d) {
            throw new lv7();
        }
        if (ne1Var.e()) {
            if (!nv7Var.e) {
                throw new lv7();
            }
            ne1Var.m();
        }
        if (nv7Var.c) {
            throw new lv7();
        }
        if (f != 3) {
            ne1Var.m();
        }
        ne1Var.n(nv7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ne1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? or7.d4 : ne1Var.f(8)) != 0;
    }

    @Override // afa
    public final void C(tda tdaVar) {
        fo.d(false);
        fo.E();
    }

    @Override // afa
    public final void E(tda tdaVar, boolean z) {
    }

    @Override // afa
    public final void F(tda tdaVar, int i) {
    }

    @Override // afa
    public final void L(tda tdaVar, int i) {
    }

    @Override // afa
    public final void Q(tda tdaVar, String str) {
    }

    @Override // afa
    public final void S(tda tdaVar, String str) {
        MediaController z;
        z77 z77Var;
        ae1 ae1Var = (ae1) tdaVar;
        if (ae1Var != null) {
            x1f.e("Must be called from the main thread.");
            pe9 pe9Var = ae1Var.j;
            if (pe9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            pe9Var.p(new ce1());
            x1f.e("Must be called from the main thread.");
            if (pe9Var.w()) {
                pe9.x(new jgd(pe9Var, (byte) 3));
            } else {
                pe9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                rkc rkcVar = PhotoViewer.r0().G2;
                if (rkcVar != null) {
                    j = rkcVar.S();
                }
            } else if (z2 && (z77Var = (z = MediaController.z()).v0) != null) {
                j = z.B(z77Var);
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

    @Override // afa
    public final void o(tda tdaVar, int i) {
        fo.d(false);
        fo.E();
    }

    @Override // afa
    public final void q(tda tdaVar) {
    }

    @Override // afa
    public final void r(tda tdaVar, int i) {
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

    public /* synthetic */ is5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public is5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public is5(Context context, Looper looper, ylb ylbVar) {
        this.a = (byte) 5;
        new rcf(context.getApplicationContext());
        ylbVar.a(looper, null);
        ylbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ is5() {
        this.a = (byte) 1;
    }
}
