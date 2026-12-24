// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fw5 implements lza, gla {
    public static final fw5 c;
    public static final fw5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new fw5(b, true);
        d = new fw5(b, false);
    }

    public fw5(s08 s08Var, r08 r08Var) {
        this.a = (byte) 3;
        byte b = r08Var.a;
        ByteBuffer byteBuffer = r08Var.b;
        vaf.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        jf1 jf1Var = new jf1(min, bArr);
        if (s08Var.a) {
            throw new q08();
        }
        if (jf1Var.e()) {
            this.b = false;
            return;
        }
        int f = jf1Var.f(2);
        boolean e = jf1Var.e();
        if (s08Var.b) {
            throw new q08();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : jf1Var.e();
        jf1Var.m();
        if (!s08Var.d) {
            throw new q08();
        }
        if (jf1Var.e()) {
            if (!s08Var.e) {
                throw new q08();
            }
            jf1Var.m();
        }
        if (s08Var.c) {
            throw new q08();
        }
        if (f != 3) {
            jf1Var.m();
        }
        jf1Var.n(s08Var.f);
        if (f != 2 && f != 0 && !e2) {
            jf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? xw7.d4 : jf1Var.f(8)) != 0;
    }

    @Override // gla
    public final void C(zja zjaVar, String str) {
    }

    @Override // gla
    public final void D(zja zjaVar, String str) {
        MediaController y;
        fc7 fc7Var;
        we1 we1Var = (we1) zjaVar;
        if (we1Var != null) {
            saf.e("Must be called from the main thread.");
            sk9 sk9Var = we1Var.j;
            if (sk9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            sk9Var.p(new ye1());
            saf.e("Must be called from the main thread.");
            if (sk9Var.w()) {
                sk9.x(new cpd(sk9Var, (byte) 3));
            } else {
                sk9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                ctc ctcVar = PhotoViewer.s0().G2;
                if (ctcVar != null) {
                    j = ctcVar.S();
                }
            } else if (z && (fc7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(fc7Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // gla
    public final void f(zja zjaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // gla
    public final void h(zja zjaVar) {
    }

    @Override // gla
    public final void j(zja zjaVar, int i) {
    }

    @Override // gla
    public final void k(zja zjaVar) {
        gp.d(false);
        gp.E();
    }

    @Override // gla
    public final void m(zja zjaVar, boolean z) {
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

    @Override // gla
    public final void v(zja zjaVar, int i) {
    }

    @Override // gla
    public final void y(zja zjaVar, int i) {
    }

    public /* synthetic */ fw5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fw5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public fw5(Context context, Looper looper, itb itbVar) {
        this.a = (byte) 5;
        new llf(context.getApplicationContext());
        itbVar.a(looper, null);
        itbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ fw5() {
        this.a = (byte) 1;
    }
}
