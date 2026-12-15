// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sv5 implements kxa, hja {
    public static final sv5 c;
    public static final sv5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new sv5(b, true);
        d = new sv5(b, false);
    }

    public sv5(lz7 lz7Var, kz7 kz7Var) {
        this.a = (byte) 3;
        byte b = kz7Var.a;
        ByteBuffer byteBuffer = kz7Var.b;
        k7f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (lz7Var.a) {
            throw new jz7();
        }
        if (nf1Var.e()) {
            this.b = false;
            return;
        }
        int f = nf1Var.f(2);
        boolean e = nf1Var.e();
        if (lz7Var.b) {
            throw new jz7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : nf1Var.e();
        nf1Var.m();
        if (!lz7Var.d) {
            throw new jz7();
        }
        if (nf1Var.e()) {
            if (!lz7Var.e) {
                throw new jz7();
            }
            nf1Var.m();
        }
        if (lz7Var.c) {
            throw new jz7();
        }
        if (f != 3) {
            nf1Var.m();
        }
        nf1Var.n(lz7Var.f);
        if (f != 2 && f != 0 && !e2) {
            nf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? rv7.d4 : nf1Var.f(8)) != 0;
    }

    @Override // hja
    public final void C(aia aiaVar, String str) {
    }

    @Override // hja
    public final void D(aia aiaVar, String str) {
        MediaController y;
        ab7 ab7Var;
        af1 af1Var = (af1) aiaVar;
        if (af1Var != null) {
            j7f.e("Must be called from the main thread.");
            ui9 ui9Var = af1Var.j;
            if (ui9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ui9Var.p(new cf1());
            j7f.e("Must be called from the main thread.");
            if (ui9Var.w()) {
                ui9.x(new qld(ui9Var, (byte) 3));
            } else {
                ui9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                tpc tpcVar = PhotoViewer.r0().G2;
                if (tpcVar != null) {
                    j = tpcVar.S();
                }
            } else if (z && (ab7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(ab7Var);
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

    @Override // hja
    public final void f(aia aiaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // hja
    public final void j(aia aiaVar) {
    }

    @Override // hja
    public final void l(aia aiaVar, int i) {
    }

    @Override // hja
    public final void r(aia aiaVar) {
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

    @Override // hja
    public final void u(aia aiaVar, boolean z) {
    }

    @Override // hja
    public final void w(aia aiaVar, int i) {
    }

    @Override // hja
    public final void y(aia aiaVar, int i) {
    }

    public /* synthetic */ sv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public sv5(Context context, Looper looper, wqb wqbVar) {
        this.a = (byte) 5;
        new yhf(context.getApplicationContext());
        wqbVar.a(looper, null);
        wqbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ sv5() {
        this.a = (byte) 1;
    }
}
