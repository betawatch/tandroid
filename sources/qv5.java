// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qv5 implements hxa, eja {
    public static final qv5 c;
    public static final qv5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new qv5(b, true);
        d = new qv5(b, false);
    }

    public qv5(iz7 iz7Var, hz7 hz7Var) {
        this.a = (byte) 3;
        byte b = hz7Var.a;
        ByteBuffer byteBuffer = hz7Var.b;
        a7f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (iz7Var.a) {
            throw new gz7();
        }
        if (nf1Var.e()) {
            this.b = false;
            return;
        }
        int f = nf1Var.f(2);
        boolean e = nf1Var.e();
        if (iz7Var.b) {
            throw new gz7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : nf1Var.e();
        nf1Var.m();
        if (!iz7Var.d) {
            throw new gz7();
        }
        if (nf1Var.e()) {
            if (!iz7Var.e) {
                throw new gz7();
            }
            nf1Var.m();
        }
        if (iz7Var.c) {
            throw new gz7();
        }
        if (f != 3) {
            nf1Var.m();
        }
        nf1Var.n(iz7Var.f);
        if (f != 2 && f != 0 && !e2) {
            nf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ov7.d4 : nf1Var.f(8)) != 0;
    }

    @Override // eja
    public final void C(xha xhaVar, String str) {
    }

    @Override // eja
    public final void D(xha xhaVar, String str) {
        MediaController y;
        xa7 xa7Var;
        af1 af1Var = (af1) xhaVar;
        if (af1Var != null) {
            z6f.e("Must be called from the main thread.");
            ri9 ri9Var = af1Var.j;
            if (ri9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ri9Var.p(new cf1());
            z6f.e("Must be called from the main thread.");
            if (ri9Var.w()) {
                ri9.x(new hld(ri9Var, (byte) 3));
            } else {
                ri9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                mpc mpcVar = PhotoViewer.r0().G2;
                if (mpcVar != null) {
                    j = mpcVar.S();
                }
            } else if (z && (xa7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(xa7Var);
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

    @Override // eja
    public final void f(xha xhaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // eja
    public final void j(xha xhaVar) {
    }

    @Override // eja
    public final void l(xha xhaVar, int i) {
    }

    @Override // eja
    public final void r(xha xhaVar) {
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

    @Override // eja
    public final void u(xha xhaVar, boolean z) {
    }

    @Override // eja
    public final void w(xha xhaVar, int i) {
    }

    @Override // eja
    public final void y(xha xhaVar, int i) {
    }

    public /* synthetic */ qv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public qv5(Context context, Looper looper, pqb pqbVar) {
        this.a = (byte) 5;
        new ohf(context.getApplicationContext());
        pqbVar.a(looper, null);
        pqbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ qv5() {
        this.a = (byte) 1;
    }
}
