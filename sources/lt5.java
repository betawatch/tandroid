// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lt5 implements ava, wga {
    public static final lt5 c;
    public static final lt5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new lt5(b, true);
        d = new lt5(b, false);
    }

    public lt5(mx7 mx7Var, lx7 lx7Var) {
        this.a = (byte) 3;
        byte b = lx7Var.a;
        ByteBuffer byteBuffer = lx7Var.b;
        q4f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (mx7Var.a) {
            throw new kx7();
        }
        if (af1Var.e()) {
            this.b = false;
            return;
        }
        int f = af1Var.f(2);
        boolean e = af1Var.e();
        if (mx7Var.b) {
            throw new kx7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : af1Var.e();
        af1Var.m();
        if (!mx7Var.d) {
            throw new kx7();
        }
        if (af1Var.e()) {
            if (!mx7Var.e) {
                throw new kx7();
            }
            af1Var.m();
        }
        if (mx7Var.c) {
            throw new kx7();
        }
        if (f != 3) {
            af1Var.m();
        }
        af1Var.n(mx7Var.f);
        if (f != 2 && f != 0 && !e2) {
            af1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? rt7.d4 : af1Var.f(8)) != 0;
    }

    @Override // wga
    public final void a(pfa pfaVar, int i) {
        to.d(false);
        to.E();
    }

    @Override // wga
    public final void b(pfa pfaVar) {
    }

    @Override // wga
    public final void c(pfa pfaVar, int i) {
    }

    public final void d(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // wga
    public final void e(pfa pfaVar) {
        to.d(false);
        to.E();
    }

    @Override // wga
    public final void h(pfa pfaVar, boolean z) {
    }

    @Override // wga
    public final void j(pfa pfaVar, int i) {
    }

    @Override // wga
    public final void m(pfa pfaVar, int i) {
    }

    @Override // wga
    public final void o(pfa pfaVar, String str) {
    }

    @Override // wga
    public final void p(pfa pfaVar, String str) {
        MediaController z;
        e97 e97Var;
        ne1 ne1Var = (ne1) pfaVar;
        if (ne1Var != null) {
            n4f.e("Must be called from the main thread.");
            kg9 kg9Var = ne1Var.j;
            if (kg9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = to.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            kg9Var.p(new pe1());
            n4f.e("Must be called from the main thread.");
            if (kg9Var.w()) {
                kg9.x(new wid(kg9Var, (byte) 3));
            } else {
                kg9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                bnc bncVar = PhotoViewer.r0().G2;
                if (bncVar != null) {
                    j = bncVar.S();
                }
            } else if (z2 && (e97Var = (z = MediaController.z()).v0) != null) {
                j = z.B(e97Var);
            }
            if (j >= 0) {
                to.x(j);
            }
            to.d(true);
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

    public /* synthetic */ lt5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lt5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public lt5(Context context, Looper looper, eob eobVar) {
        this.a = (byte) 5;
        new fff(context.getApplicationContext());
        eobVar.a(looper, null);
        eobVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ lt5() {
        this.a = (byte) 1;
    }
}
