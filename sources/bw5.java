// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bw5 implements rxa, cka {
    public static final bw5 c;
    public static final bw5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new bw5(b, true);
        d = new bw5(b, false);
    }

    public bw5(y08 y08Var, x08 x08Var) {
        this.a = (byte) 3;
        byte b = x08Var.a;
        ByteBuffer byteBuffer = x08Var.b;
        wyh.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        pf1 pf1Var = new pf1(min, bArr);
        if (y08Var.a) {
            throw new w08();
        }
        if (pf1Var.e()) {
            this.b = false;
            return;
        }
        int f = pf1Var.f(2);
        boolean e = pf1Var.e();
        if (y08Var.b) {
            throw new w08();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : pf1Var.e();
        pf1Var.m();
        if (!y08Var.d) {
            throw new w08();
        }
        if (pf1Var.e()) {
            if (!y08Var.e) {
                throw new w08();
            }
            pf1Var.m();
        }
        if (y08Var.c) {
            throw new w08();
        }
        if (f != 3) {
            pf1Var.m();
        }
        pf1Var.n(y08Var.f);
        if (f != 2 && f != 0 && !e2) {
            pf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ex7.d4 : pf1Var.f(8)) != 0;
    }

    @Override // cka
    public final void B(aja ajaVar) {
        sp.d(false);
        sp.E();
    }

    @Override // cka
    public final void C(aja ajaVar, boolean z) {
    }

    @Override // cka
    public final void D(aja ajaVar, int i) {
    }

    @Override // cka
    public final void T(aja ajaVar, int i) {
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // cka
    public final void g(aja ajaVar, int i) {
        sp.d(false);
        sp.E();
    }

    @Override // cka
    public final void k(aja ajaVar) {
    }

    @Override // cka
    public final void n0(aja ajaVar, String str) {
    }

    @Override // cka
    public final void o0(aja ajaVar, String str) {
        MediaController x;
        dc7 dc7Var;
        df1 df1Var = (df1) ajaVar;
        if (df1Var != null) {
            ryh.e("Must be called from the main thread.");
            sj9 sj9Var = df1Var.j;
            if (sj9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = sp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            sj9Var.p(new ff1());
            ryh.e("Must be called from the main thread.");
            if (sj9Var.w()) {
                sj9.x(new dcg(sj9Var, (byte) 3));
            } else {
                sj9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                yff yffVar = PhotoViewer.s0().J2;
                if (yffVar != null) {
                    j = yffVar.S();
                }
            } else if (z && (dc7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(dc7Var);
            }
            if (j >= 0) {
                sp.x(j);
            }
            sp.d(true);
        }
    }

    @Override // cka
    public final void s(aja ajaVar, int i) {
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

    public /* synthetic */ bw5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bw5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public bw5(Context context, Looper looper, irb irbVar) {
        this.a = (byte) 5;
        new w2g(context.getApplicationContext());
        irbVar.a(looper, null);
        irbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ bw5() {
        this.a = (byte) 1;
    }
}
