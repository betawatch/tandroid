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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss7 implements wm0, vd, mg3, tva, uva, k48, au5, ny7, yz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ss7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // k48
    public final Typeface a() {
        switch (this.a) {
            case 17:
                return bm.q1("fonts/rmedium.ttf");
            case 18:
                return bm.q1("fonts/rmediumitalic.ttf");
            case 19:
                return Typeface.create("serif", 1);
            case 20:
                return bm.q1("fonts/rcondensedbold.ttf");
            case 21:
                return bm.q1("fonts/rmono.ttf");
            default:
                return bm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override // uva
    public final void b(Object obj, float f) {
        b38 b38Var = (b38) obj;
        switch (this.a) {
            case 11:
                b38Var.f = f;
                if (!b38Var.E || b38Var.G) {
                    b38Var.c.setStrokeWidth(bm.U1(b38Var.w, b38Var.x, f));
                    b38Var.f();
                }
                b38Var.invalidate();
                break;
            case 12:
            default:
                b38Var.s = f;
                b38Var.f();
                break;
            case 13:
                b38Var.n = f;
                if (!b38Var.E || b38Var.G) {
                    b38Var.f();
                }
                b38Var.invalidate();
                break;
        }
    }

    @Override // ny7
    public final String c(int i) {
        return i == 0 ? ki6.M0(2131753785, null) : i == 1 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(1, "Minutes", new Object[0])) : i == 2 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(5, "Minutes", new Object[0])) : i == 3 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(1, "Hours", new Object[0])) : i == 4 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(5, "Hours", new Object[0])) : "";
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

    @Override // tva
    public final float get(Object obj) {
        b38 b38Var = (b38) obj;
        switch (this.a) {
            case 10:
                return b38Var.f;
            case 11:
            default:
                return b38Var.s;
            case 12:
                return b38Var.n;
        }
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        switch (this.a) {
            case 0:
                boolean e = bf6.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return u4e.m(f, gyb.u0(gyb.X5, cybVar), gyb.u0(gyb.Il, cybVar));
            default:
                Bitmap bitmap = l89.a;
                return (((int) jo4.A(psd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 7:
                deVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new m1d());
                    break;
                }
                break;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        return rdd.b;
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        gb9 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // mg3
    public final void d(d69 d69Var) {
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
