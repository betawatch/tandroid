// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt7 implements md, qf3, ora, pra, r08, hr5, av7, km0, kw7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, fx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qt7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k79 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // r08
    public final Typeface a() {
        switch (this.a) {
            case 11:
                return ol.o1("fonts/rmedium.ttf");
            case 12:
                return ol.o1("fonts/rmediumitalic.ttf");
            case 13:
                return Typeface.create("serif", 1);
            case 14:
                return ol.o1("fonts/rcondensedbold.ttf");
            case 15:
                return ol.o1("fonts/rmono.ttf");
            default:
                return ol.o1("fonts/mw_bold.ttf");
        }
    }

    @Override // fx4
    public final void b(Object obj, dx4 dx4Var, int[] iArr) {
        vc8 vc8Var = (vc8) obj;
        qp qpVar = vc8Var.e;
        if (qpVar.q(dx4Var, new rc8(vc8Var, (byte) 1)) || vc8Var.d == null) {
            byte b = vc8Var.E;
            vc8Var.d = (b == 1 || b == 2 || b == 10 || !vc8Var.F) ? (ArrayList) qpVar.e : (ArrayList) qpVar.d;
            FrameLayout frameLayout = vc8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            lc9 lc9Var = vc8Var.r;
            if (lc9Var != null && lc9Var.getEmptyView() == null) {
                vc8Var.r.setEmptyView(vc8Var.x);
            }
            p30 p30Var = vc8Var.s;
            if (p30Var != null) {
                p30Var.f();
            }
            vc8Var.h = false;
        }
    }

    @Override // av7
    public final String c(int i) {
        return i == 0 ? of6.M0(2131753784, null) : i == 1 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G(1, "Minutes", new Object[0])) : i == 2 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G(5, "Minutes", new Object[0])) : i == 3 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G(1, "Hours", new Object[0])) : i == 4 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // pra
    public final void d(Object obj, float f) {
        hz7 hz7Var = (hz7) obj;
        switch (this.a) {
            case 5:
                hz7Var.f = f;
                if (!hz7Var.E || hz7Var.G) {
                    hz7Var.c.setStrokeWidth(ol.S1(hz7Var.w, hz7Var.x, f));
                    hz7Var.f();
                }
                hz7Var.invalidate();
                break;
            case 6:
            default:
                hz7Var.s = f;
                hz7Var.f();
                break;
            case 7:
                hz7Var.n = f;
                if (!hz7Var.E || hz7Var.G) {
                    hz7Var.f();
                }
                hz7Var.invalidate();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 22:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // ora
    public final float get(Object obj) {
        hz7 hz7Var = (hz7) obj;
        switch (this.a) {
            case 4:
                return hz7Var.f;
            case 5:
            default:
                return hz7Var.s;
            case 6:
                return hz7Var.n;
        }
    }

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        Bitmap bitmap = n49.a;
        return (((int) my6.d(dod.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 1:
                pdVar.dismiss();
                break;
            case 2:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new xwc());
                    break;
                }
                break;
            case 26:
                pdVar.dismiss();
                break;
            case 27:
                pdVar.dismiss();
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        return d9d.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // qf3
    public final void i(e29 e29Var) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
