// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q06 implements j5b, hra {
    public static final q06 c;
    public static final q06 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new q06(b, true);
        d = new q06(b, false);
    }

    public q06(p58 p58Var, o58 o58Var) {
        this.a = (byte) 3;
        byte b = o58Var.a;
        ByteBuffer byteBuffer = o58Var.b;
        nif.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        eg1 eg1Var = new eg1(min, bArr);
        if (p58Var.a) {
            throw new n58();
        }
        if (eg1Var.e()) {
            this.b = false;
            return;
        }
        int f = eg1Var.f(2);
        boolean e = eg1Var.e();
        if (p58Var.b) {
            throw new n58();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : eg1Var.e();
        eg1Var.m();
        if (!p58Var.d) {
            throw new n58();
        }
        if (eg1Var.e()) {
            if (!p58Var.e) {
                throw new n58();
            }
            eg1Var.m();
        }
        if (p58Var.c) {
            throw new n58();
        }
        if (f != 3) {
            eg1Var.m();
        }
        eg1Var.n(p58Var.f);
        if (f != 2 && f != 0 && !e2) {
            eg1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? v18.d4 : eg1Var.f(8)) != 0;
    }

    @Override // hra
    public final void C(aqa aqaVar, int i) {
    }

    @Override // hra
    public final void F(aqa aqaVar, int i) {
    }

    @Override // hra
    public final void L(aqa aqaVar, String str) {
    }

    @Override // hra
    public final void P(aqa aqaVar, String str) {
        MediaController x;
        ug7 ug7Var;
        rf1 rf1Var = (rf1) aqaVar;
        if (rf1Var != null) {
            mif.e("Must be called from the main thread.");
            tp9 tp9Var = rf1Var.j;
            if (tp9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = hp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            tp9Var.p(new tf1());
            mif.e("Must be called from the main thread.");
            if (tp9Var.w()) {
                tp9.x(new hwd(tp9Var, (byte) 3));
            } else {
                tp9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                b0d b0dVar = PhotoViewer.q0().J2;
                if (b0dVar != null) {
                    j = b0dVar.S();
                }
            } else if (z && (ug7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(ug7Var);
            }
            if (j >= 0) {
                hp.x(j);
            }
            hp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // hra
    public final void c(aqa aqaVar, int i) {
        hp.d(false);
        hp.E();
    }

    @Override // hra
    public final void i(aqa aqaVar) {
    }

    @Override // hra
    public final void k(aqa aqaVar, int i) {
    }

    @Override // hra
    public final void t(aqa aqaVar) {
        hp.d(false);
        hp.E();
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

    @Override // hra
    public final void z(aqa aqaVar, boolean z) {
    }

    public /* synthetic */ q06(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q06(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public q06(Context context, Looper looper, dzb dzbVar) {
        this.a = (byte) 5;
        new ymd(context.getApplicationContext());
        dzbVar.a(looper, null);
        dzbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ q06() {
        this.a = (byte) 1;
    }
}
