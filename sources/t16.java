// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t16 implements g6b, yra {
    public static final t16 c;
    public static final t16 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new t16(b, true);
        d = new t16(b, false);
    }

    public t16(q68 q68Var, p68 p68Var) {
        this.a = (byte) 3;
        byte b = p68Var.a;
        ByteBuffer byteBuffer = p68Var.b;
        tjf.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        bh1 bh1Var = new bh1(min, bArr);
        if (q68Var.a) {
            throw new o68();
        }
        if (bh1Var.e()) {
            this.b = false;
            return;
        }
        int f = bh1Var.f(2);
        boolean e = bh1Var.e();
        if (q68Var.b) {
            throw new o68();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : bh1Var.e();
        bh1Var.m();
        if (!q68Var.d) {
            throw new o68();
        }
        if (bh1Var.e()) {
            if (!q68Var.e) {
                throw new o68();
            }
            bh1Var.m();
        }
        if (q68Var.c) {
            throw new o68();
        }
        if (f != 3) {
            bh1Var.m();
        }
        bh1Var.n(q68Var.f);
        if (f != 2 && f != 0 && !e2) {
            bh1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? v28.d4 : bh1Var.f(8)) != 0;
    }

    @Override // yra
    public final void a(rqa rqaVar, int i) {
        hq.d(false);
        hq.E();
    }

    @Override // yra
    public final void b(rqa rqaVar) {
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // yra
    public final void d(rqa rqaVar, int i) {
    }

    @Override // yra
    public final void e(rqa rqaVar) {
        hq.d(false);
        hq.E();
    }

    @Override // yra
    public final void f(rqa rqaVar, boolean z) {
    }

    @Override // yra
    public final void j(rqa rqaVar, int i) {
    }

    @Override // yra
    public final void k(rqa rqaVar, int i) {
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

    @Override // yra
    public final void w(rqa rqaVar, String str) {
    }

    @Override // yra
    public final void z(rqa rqaVar, String str) {
        MediaController x;
        qh7 qh7Var;
        pg1 pg1Var = (pg1) rqaVar;
        if (pg1Var != null) {
            rjf.e("Must be called from the main thread.");
            lq9 lq9Var = pg1Var.j;
            if (lq9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = hq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            lq9Var.p(new rg1());
            rjf.e("Must be called from the main thread.");
            if (lq9Var.w()) {
                lq9.x(new mxd(lq9Var, (byte) 3));
            } else {
                lq9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                a1d a1dVar = PhotoViewer.r0().J2;
                if (a1dVar != null) {
                    j = a1dVar.S();
                }
            } else if (z && (qh7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(qh7Var);
            }
            if (j >= 0) {
                hq.x(j);
            }
            hq.d(true);
        }
    }

    public /* synthetic */ t16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public t16(Context context, Looper looper, yzb yzbVar) {
        this.a = (byte) 5;
        new dod(context.getApplicationContext());
        yzbVar.a(looper, null);
        yzbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ t16() {
        this.a = (byte) 1;
    }
}
