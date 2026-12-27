// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n16 implements z5b, rra {
    public static final n16 c;
    public static final n16 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new n16(b, true);
        d = new n16(b, false);
    }

    public n16(l68 l68Var, k68 k68Var) {
        this.a = (byte) 3;
        byte b = k68Var.a;
        ByteBuffer byteBuffer = k68Var.b;
        v2h.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        wg1 wg1Var = new wg1(min, bArr);
        if (l68Var.a) {
            throw new j68();
        }
        if (wg1Var.e()) {
            this.b = false;
            return;
        }
        int f = wg1Var.f(2);
        boolean e = wg1Var.e();
        if (l68Var.b) {
            throw new j68();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : wg1Var.e();
        wg1Var.m();
        if (!l68Var.d) {
            throw new j68();
        }
        if (wg1Var.e()) {
            if (!l68Var.e) {
                throw new j68();
            }
            wg1Var.m();
        }
        if (l68Var.c) {
            throw new j68();
        }
        if (f != 3) {
            wg1Var.m();
        }
        wg1Var.n(l68Var.f);
        if (f != 2 && f != 0 && !e2) {
            wg1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? q28.d4 : wg1Var.f(8)) != 0;
    }

    @Override // rra
    public final void C(kqa kqaVar, String str) {
    }

    @Override // rra
    public final void D(kqa kqaVar, String str) {
        MediaController x;
        hh7 hh7Var;
        kg1 kg1Var = (kg1) kqaVar;
        if (kg1Var != null) {
            t2h.e("Must be called from the main thread.");
            gq9 gq9Var = kg1Var.j;
            if (gq9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            gq9Var.p(new mg1());
            t2h.e("Must be called from the main thread.");
            if (gq9Var.w()) {
                gq9.x(new ngf(gq9Var, (byte) 3));
            } else {
                gq9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                cke ckeVar = PhotoViewer.s0().J2;
                if (ckeVar != null) {
                    j = ckeVar.S();
                }
            } else if (z && (hh7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(hh7Var);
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

    @Override // rra
    public final void d(kqa kqaVar, int i) {
        fq.d(false);
        fq.E();
    }

    @Override // rra
    public final void m(kqa kqaVar) {
    }

    @Override // rra
    public final void n(kqa kqaVar, int i) {
    }

    @Override // rra
    public final void o(kqa kqaVar) {
        fq.d(false);
        fq.E();
    }

    @Override // rra
    public final void r(kqa kqaVar, boolean z) {
    }

    @Override // rra
    public final void t(kqa kqaVar, int i) {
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

    @Override // rra
    public final void y(kqa kqaVar, int i) {
    }

    public /* synthetic */ n16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public n16(Context context, Looper looper, rzb rzbVar) {
        this.a = (byte) 5;
        new d7f(context.getApplicationContext());
        rzbVar.a(looper, null);
        rzbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ n16() {
        this.a = (byte) 1;
    }
}
