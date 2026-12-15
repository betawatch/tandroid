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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements wm0, vd, mg3, rva, sva, i48, yt5, ly7, wz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ qs7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // i48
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

    @Override // sva
    public final void b(Object obj, float f) {
        y28 y28Var = (y28) obj;
        switch (this.a) {
            case 11:
                y28Var.f = f;
                if (!y28Var.E || y28Var.G) {
                    y28Var.c.setStrokeWidth(bm.U1(y28Var.w, y28Var.x, f));
                    y28Var.f();
                }
                y28Var.invalidate();
                break;
            case 12:
            default:
                y28Var.s = f;
                y28Var.f();
                break;
            case 13:
                y28Var.n = f;
                if (!y28Var.E || y28Var.G) {
                    y28Var.f();
                }
                y28Var.invalidate();
                break;
        }
    }

    @Override // ly7
    public final String c(int i) {
        return i == 0 ? ii6.M0(2131753785, null) : i == 1 ? ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(1, "Minutes", new Object[0])) : i == 2 ? ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(5, "Minutes", new Object[0])) : i == 3 ? ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(1, "Hours", new Object[0])) : i == 4 ? ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(5, "Hours", new Object[0])) : "";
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

    @Override // rva
    public final float get(Object obj) {
        y28 y28Var = (y28) obj;
        switch (this.a) {
            case 10:
                return y28Var.f;
            case 11:
            default:
                return y28Var.s;
            case 12:
                return y28Var.n;
        }
    }

    @Override // wm0
    public final int m(ayb aybVar, boolean z) {
        switch (this.a) {
            case 0:
                boolean e = ze6.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return s4e.m(f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.Il, aybVar));
            default:
                Bitmap bitmap = j89.a;
                return (((int) jo4.A(nsd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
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
                    S.presentFragment(new k1d());
                    break;
                }
                break;
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        return pdd.b;
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        eb9 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // mg3
    public final void d(b69 b69Var) {
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }
}
