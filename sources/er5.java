// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class er5 implements qqa, vca {
    public static final er5 c;
    public static final er5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new er5(b, true);
        d = new er5(b, false);
    }

    public er5(kt7 kt7Var, jt7 jt7Var) {
        this.a = (byte) 3;
        byte b = jt7Var.a;
        ByteBuffer byteBuffer = jt7Var.b;
        kze.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (kt7Var.a) {
            throw new it7();
        }
        if (ze1Var.e()) {
            this.b = false;
            return;
        }
        int f = ze1Var.f(2);
        boolean e = ze1Var.e();
        if (kt7Var.b) {
            throw new it7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ze1Var.e();
        ze1Var.m();
        if (!kt7Var.d) {
            throw new it7();
        }
        if (ze1Var.e()) {
            if (!kt7Var.e) {
                throw new it7();
            }
            ze1Var.m();
        }
        if (kt7Var.c) {
            throw new it7();
        }
        if (f != 3) {
            ze1Var.m();
        }
        ze1Var.n(kt7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ze1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? op7.d4 : ze1Var.f(8)) != 0;
    }

    @Override // vca
    public final void a(oba obaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // vca
    public final void b(oba obaVar) {
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // vca
    public final void d(oba obaVar, int i) {
    }

    @Override // vca
    public final void e(oba obaVar) {
        gp.d(false);
        gp.E();
    }

    @Override // vca
    public final void f(oba obaVar, boolean z) {
    }

    @Override // vca
    public final void j(oba obaVar, int i) {
    }

    @Override // vca
    public final void k(oba obaVar, int i) {
    }

    @Override // vca
    public final void p(oba obaVar, String str) {
    }

    @Override // vca
    public final void q(oba obaVar, String str) {
        MediaController z;
        s67 s67Var;
        ne1 ne1Var = (ne1) obaVar;
        if (ne1Var != null) {
            hze.e("Must be called from the main thread.");
            nc9 nc9Var = ne1Var.j;
            if (nc9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            nc9Var.p(new pe1());
            hze.e("Must be called from the main thread.");
            if (nc9Var.w()) {
                nc9.x(new zdd(nc9Var, (byte) 3));
            } else {
                nc9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                mic micVar = PhotoViewer.r0().G2;
                if (micVar != null) {
                    j = micVar.S();
                }
            } else if (z2 && (s67Var = (z = MediaController.z()).v0) != null) {
                j = z.B(s67Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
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

    public /* synthetic */ er5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public er5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public er5(Context context, Looper looper, vjb vjbVar) {
        this.a = (byte) 5;
        new iaf(context.getApplicationContext());
        vjbVar.a(looper, null);
        vjbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ er5() {
        this.a = (byte) 1;
    }
}
