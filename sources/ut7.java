// default package

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut7 implements um0, vd, jg3, sxa, txa, z58, ku5, qz7, l18, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ut7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel d(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        return bhd.b;
    }

    @Override // z58
    public final Typeface a() {
        switch (this.a) {
            case 17:
                return bm.r1("fonts/rmedium.ttf");
            case 18:
                return bm.r1("fonts/rmediumitalic.ttf");
            case 19:
                return Typeface.create("serif", 1);
            case 20:
                return bm.r1("fonts/rcondensedbold.ttf");
            case 21:
                return bm.r1("fonts/rmono.ttf");
            default:
                return bm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // txa
    public final void b(Object obj, float f) {
        n48 n48Var = (n48) obj;
        switch (this.a) {
            case 11:
                n48Var.f = f;
                if (!n48Var.E || n48Var.G) {
                    n48Var.c.setStrokeWidth(bm.V1(n48Var.w, n48Var.x, f));
                    n48Var.f();
                }
                n48Var.invalidate();
                break;
            case 12:
            default:
                n48Var.s = f;
                n48Var.f();
                break;
            case 13:
                n48Var.n = f;
                if (!n48Var.E || n48Var.G) {
                    n48Var.f();
                }
                n48Var.invalidate();
                break;
        }
    }

    @Override // qz7
    public final String c(int i) {
        return i == 0 ? wi6.M0(2131753785, null) : i == 1 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(1, "Minutes", new Object[0])) : i == 2 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(5, "Minutes", new Object[0])) : i == 3 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(1, "Hours", new Object[0])) : i == 4 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        PeerConnection.lambda$dispose$48(j);
    }

    @Override // sxa
    public final float get(Object obj) {
        n48 n48Var = (n48) obj;
        switch (this.a) {
            case 10:
                return n48Var.f;
            case 11:
            default:
                return n48Var.s;
            case 12:
                return n48Var.n;
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        switch (this.a) {
            case 0:
                boolean e = nf6.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return v7e.n(f, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Il, k0cVar));
            default:
                Bitmap bitmap = ga9.a;
                return (((int) ho4.A(svd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 7:
                deVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new s4d());
                    break;
                }
                break;
        }
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        cd9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // jg3
    public final void g(x79 x79Var) {
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
