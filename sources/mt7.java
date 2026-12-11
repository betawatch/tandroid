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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt7 implements ud, zf3, fua, gua, a38, at5, kx7, wm0, ty7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ mt7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        return kbd.b;
    }

    @Override // a38
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return am.q1("fonts/rmedium.ttf");
            case 17:
                return am.q1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return am.q1("fonts/rcondensedbold.ttf");
            case 20:
                return am.q1("fonts/rmono.ttf");
            default:
                return am.q1("fonts/mw_bold.ttf");
        }
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z99 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // gua
    public final void b(Object obj, float f) {
        r18 r18Var = (r18) obj;
        switch (this.a) {
            case 10:
                r18Var.f = f;
                if (!r18Var.E || r18Var.G) {
                    r18Var.c.setStrokeWidth(am.U1(r18Var.w, r18Var.x, f));
                    r18Var.f();
                }
                r18Var.invalidate();
                break;
            case 11:
            default:
                r18Var.s = f;
                r18Var.f();
                break;
            case 12:
                r18Var.n = f;
                if (!r18Var.E || r18Var.G) {
                    r18Var.f();
                }
                r18Var.invalidate();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // kx7
    public final String d(int i) {
        return i == 0 ? jh6.M0(2131753785, null) : i == 1 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(1, "Minutes", new Object[0])) : i == 2 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(5, "Minutes", new Object[0])) : i == 3 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(1, "Hours", new Object[0])) : i == 4 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(5, "Hours", new Object[0])) : "";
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

    @Override // fua
    public final float get(Object obj) {
        r18 r18Var = (r18) obj;
        switch (this.a) {
            case 9:
                return r18Var.f;
            case 10:
            default:
                return r18Var.s;
            case 11:
                return r18Var.n;
        }
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        Bitmap bitmap = e79.a;
        return (((int) xz6.d(jqd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 6:
                ceVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new hzc());
                    break;
                }
                break;
        }
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // zf3
    public final void e(v49 v49Var) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
