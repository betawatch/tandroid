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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements nd, qf3, bta, cta, z18, qr5, lw7, lm0, ux7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        return tad.b;
    }

    @Override // z18
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return pl.p1("fonts/rmedium.ttf");
            case 17:
                return pl.p1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return pl.p1("fonts/rcondensedbold.ttf");
            case 20:
                return pl.p1("fonts/rmono.ttf");
            default:
                return pl.p1("fonts/mw_bold.ttf");
        }
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u89 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // lw7
    public final String c(int i) {
        return i == 0 ? ag6.M0(2131753784, null) : i == 1 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(1, "Minutes", new Object[0])) : i == 2 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(5, "Minutes", new Object[0])) : i == 3 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(1, "Hours", new Object[0])) : i == 4 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // cta
    public final void d(Object obj, float f) {
        q08 q08Var = (q08) obj;
        switch (this.a) {
            case 10:
                q08Var.f = f;
                if (!q08Var.E || q08Var.G) {
                    q08Var.c.setStrokeWidth(pl.T1(q08Var.w, q08Var.x, f));
                    q08Var.f();
                }
                q08Var.invalidate();
                break;
            case 11:
            default:
                q08Var.s = f;
                q08Var.f();
                break;
            case 12:
                q08Var.n = f;
                if (!q08Var.E || q08Var.G) {
                    q08Var.f();
                }
                q08Var.invalidate();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 27:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // bta
    public final float get(Object obj) {
        q08 q08Var = (q08) obj;
        switch (this.a) {
            case 9:
                return q08Var.f;
            case 10:
            default:
                return q08Var.s;
            case 11:
                return q08Var.n;
        }
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        Bitmap bitmap = y59.a;
        return (((int) wx6.d(tpd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 6:
                qdVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new pyc());
                    break;
                }
                break;
        }
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qf3
    public final void h(m39 m39Var) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }
}
