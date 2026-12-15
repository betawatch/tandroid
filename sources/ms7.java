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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements wm0, vd, mg3, nva, ova, d48, vt5, hy7, sz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // d48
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

    @Override // ova
    public final void b(Object obj, float f) {
        t28 t28Var = (t28) obj;
        switch (this.a) {
            case 11:
                t28Var.f = f;
                if (!t28Var.E || t28Var.G) {
                    t28Var.c.setStrokeWidth(bm.U1(t28Var.w, t28Var.x, f));
                    t28Var.f();
                }
                t28Var.invalidate();
                break;
            case 12:
            default:
                t28Var.s = f;
                t28Var.f();
                break;
            case 13:
                t28Var.n = f;
                if (!t28Var.E || t28Var.G) {
                    t28Var.f();
                }
                t28Var.invalidate();
                break;
        }
    }

    @Override // hy7
    public final String c(int i) {
        return i == 0 ? fi6.M0(2131753785, null) : i == 1 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(1, "Minutes", new Object[0])) : i == 2 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(5, "Minutes", new Object[0])) : i == 3 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(1, "Hours", new Object[0])) : i == 4 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(5, "Hours", new Object[0])) : "";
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

    @Override // nva
    public final float get(Object obj) {
        t28 t28Var = (t28) obj;
        switch (this.a) {
            case 10:
                return t28Var.f;
            case 11:
            default:
                return t28Var.s;
            case 12:
                return t28Var.n;
        }
    }

    @Override // wm0
    public final int m(rxb rxbVar, boolean z) {
        switch (this.a) {
            case 0:
                boolean e = we6.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return g4e.m(f, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Il, rxbVar));
            default:
                Bitmap bitmap = f89.a;
                return (((int) go4.A(bsd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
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
                    S.presentFragment(new z0d());
                    break;
                }
                break;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        return edd.b;
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ab9 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // mg3
    public final void d(x59 x59Var) {
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }
}
