// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mr5 implements pra, vda {
    public static final mr5 c;
    public static final mr5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new mr5(b, true);
        d = new mr5(b, false);
    }

    public mr5(iu7 iu7Var, hu7 hu7Var) {
        this.a = (byte) 3;
        byte b = hu7Var.a;
        ByteBuffer byteBuffer = hu7Var.b;
        u0f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ae1 ae1Var = new ae1(min, bArr);
        if (iu7Var.a) {
            throw new gu7();
        }
        if (ae1Var.e()) {
            this.b = false;
            return;
        }
        int f = ae1Var.f(2);
        boolean e = ae1Var.e();
        if (iu7Var.b) {
            throw new gu7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ae1Var.e();
        ae1Var.m();
        if (!iu7Var.d) {
            throw new gu7();
        }
        if (ae1Var.e()) {
            if (!iu7Var.e) {
                throw new gu7();
            }
            ae1Var.m();
        }
        if (iu7Var.c) {
            throw new gu7();
        }
        if (f != 3) {
            ae1Var.m();
        }
        ae1Var.n(iu7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ae1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? lq7.d4 : ae1Var.f(8)) != 0;
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // vda
    public final void c(oca ocaVar, int i) {
        go.d(false);
        go.E();
    }

    @Override // vda
    public final void d(oca ocaVar) {
    }

    @Override // vda
    public final void e(oca ocaVar, int i) {
    }

    @Override // vda
    public final void h(oca ocaVar) {
        go.d(false);
        go.E();
    }

    @Override // vda
    public final void j(oca ocaVar, boolean z) {
    }

    @Override // vda
    public final void l(oca ocaVar, int i) {
    }

    @Override // vda
    public final void m(oca ocaVar, int i) {
    }

    @Override // vda
    public final void p(oca ocaVar, String str) {
    }

    @Override // vda
    public final void q(oca ocaVar, String str) {
        MediaController z;
        a77 a77Var;
        od1 od1Var = (od1) ocaVar;
        if (od1Var != null) {
            r0f.e("Must be called from the main thread.");
            kd9 kd9Var = od1Var.j;
            if (kd9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = go.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            kd9Var.p(new qd1());
            r0f.e("Must be called from the main thread.");
            if (kd9Var.w()) {
                kd9.x(new ffd(kd9Var, (byte) 3));
            } else {
                kd9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                jjc jjcVar = PhotoViewer.r0().G2;
                if (jjcVar != null) {
                    j = jjcVar.S();
                }
            } else if (z2 && (a77Var = (z = MediaController.z()).v0) != null) {
                j = z.B(a77Var);
            }
            if (j >= 0) {
                go.x(j);
            }
            go.d(true);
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

    public /* synthetic */ mr5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mr5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public mr5(Context context, Looper looper, skb skbVar) {
        this.a = (byte) 5;
        new obf(context.getApplicationContext());
        skbVar.a(looper, null);
        skbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ mr5() {
        this.a = (byte) 1;
    }
}
