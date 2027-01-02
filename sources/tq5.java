// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tq5 implements dma, h9a {
    public static final tq5 c;
    public static final tq5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new tq5(b, true);
        d = new tq5(b, false);
    }

    public tq5(bu7 bu7Var, au7 au7Var) {
        this.a = (byte) 3;
        byte b = au7Var.a;
        ByteBuffer byteBuffer = au7Var.b;
        d7i.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ue1 ue1Var = new ue1(min, bArr);
        if (bu7Var.a) {
            throw new zt7();
        }
        if (ue1Var.e()) {
            this.b = false;
            return;
        }
        int f = ue1Var.f(2);
        boolean e = ue1Var.e();
        if (bu7Var.b) {
            throw new zt7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : ue1Var.e();
        ue1Var.m();
        if (!bu7Var.d) {
            throw new zt7();
        }
        if (ue1Var.e()) {
            if (!bu7Var.e) {
                throw new zt7();
            }
            ue1Var.m();
        }
        if (bu7Var.c) {
            throw new zt7();
        }
        if (f != 3) {
            ue1Var.m();
        }
        ue1Var.n(bu7Var.f);
        if (f != 2 && f != 0 && !e2) {
            ue1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? jq7.d4 : ue1Var.f(8)) != 0;
    }

    @Override // h9a
    public final void J0(g8a g8aVar, boolean z) {
    }

    @Override // h9a
    public final void R0(g8a g8aVar, int i) {
    }

    @Override // h9a
    public final void S(g8a g8aVar, int i) {
    }

    @Override // h9a
    public final void X1(g8a g8aVar, String str) {
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // h9a
    public final void h2(g8a g8aVar, String str) {
        MediaController x;
        n57 n57Var;
        ie1 ie1Var = (ie1) g8aVar;
        if (ie1Var != null) {
            c7i.e("Must be called from the main thread.");
            pa9 pa9Var = ie1Var.j;
            if (pa9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = up.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            pa9Var.p(new ke1());
            c7i.e("Must be called from the main thread.");
            if (pa9Var.w()) {
                pa9.x(new mjg(pa9Var, (byte) 3));
            } else {
                pa9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                aof aofVar = PhotoViewer.s0().J2;
                if (aofVar != null) {
                    j = aofVar.S();
                }
            } else if (z && (n57Var = (x = MediaController.x()).y0) != null) {
                j = x.z(n57Var);
            }
            if (j >= 0) {
                up.z(j);
            }
            up.e(true);
        }
    }

    @Override // h9a
    public final void i(g8a g8aVar, int i) {
        up.e(false);
        up.G();
    }

    @Override // h9a
    public final void o1(g8a g8aVar, int i) {
    }

    @Override // h9a
    public final void r0(g8a g8aVar) {
        up.e(false);
        up.G();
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

    @Override // h9a
    public final void x(g8a g8aVar) {
    }

    public /* synthetic */ tq5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tq5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public tq5(Context context, Looper looper, peb pebVar) {
        this.a = (byte) 5;
        new rhf(context.getApplicationContext());
        pebVar.a(looper, null);
        pebVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ tq5() {
        this.a = (byte) 1;
    }
}
