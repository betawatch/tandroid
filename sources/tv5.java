// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tv5 implements lxa, ija {
    public static final tv5 c;
    public static final tv5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new tv5(b, true);
        d = new tv5(b, false);
    }

    public tv5(mz7 mz7Var, lz7 lz7Var) {
        this.a = (byte) 3;
        byte b = lz7Var.a;
        ByteBuffer byteBuffer = lz7Var.b;
        m7f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (mz7Var.a) {
            throw new kz7();
        }
        if (nf1Var.e()) {
            this.b = false;
            return;
        }
        int f = nf1Var.f(2);
        boolean e = nf1Var.e();
        if (mz7Var.b) {
            throw new kz7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : nf1Var.e();
        nf1Var.m();
        if (!mz7Var.d) {
            throw new kz7();
        }
        if (nf1Var.e()) {
            if (!mz7Var.e) {
                throw new kz7();
            }
            nf1Var.m();
        }
        if (mz7Var.c) {
            throw new kz7();
        }
        if (f != 3) {
            nf1Var.m();
        }
        nf1Var.n(mz7Var.f);
        if (f != 2 && f != 0 && !e2) {
            nf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? sv7.d4 : nf1Var.f(8)) != 0;
    }

    @Override // ija
    public final void C(bia biaVar, String str) {
    }

    @Override // ija
    public final void D(bia biaVar, String str) {
        MediaController y;
        bb7 bb7Var;
        af1 af1Var = (af1) biaVar;
        if (af1Var != null) {
            l7f.e("Must be called from the main thread.");
            vi9 vi9Var = af1Var.j;
            if (vi9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            vi9Var.p(new cf1());
            l7f.e("Must be called from the main thread.");
            if (vi9Var.w()) {
                vi9.x(new sld(vi9Var, (byte) 3));
            } else {
                vi9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                vpc vpcVar = PhotoViewer.r0().G2;
                if (vpcVar != null) {
                    j = vpcVar.S();
                }
            } else if (z && (bb7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(bb7Var);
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

    @Override // ija
    public final void f(bia biaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // ija
    public final void j(bia biaVar) {
    }

    @Override // ija
    public final void l(bia biaVar, int i) {
    }

    @Override // ija
    public final void r(bia biaVar) {
        gp.d(false);
        gp.E();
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

    @Override // ija
    public final void u(bia biaVar, boolean z) {
    }

    @Override // ija
    public final void w(bia biaVar, int i) {
    }

    @Override // ija
    public final void y(bia biaVar, int i) {
    }

    public /* synthetic */ tv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public tv5(Context context, Looper looper, arb arbVar) {
        this.a = (byte) 5;
        new aif(context.getApplicationContext());
        arbVar.a(looper, null);
        arbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ tv5() {
        this.a = (byte) 1;
    }
}
