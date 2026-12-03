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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt7 implements nd, rf3, pra, qra, s08, jr5, bv7, lm0, lw7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, hx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rt7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // s08
    public final Typeface a() {
        switch (this.a) {
            case 11:
                return pl.p1("fonts/rmedium.ttf");
            case 12:
                return pl.p1("fonts/rmediumitalic.ttf");
            case 13:
                return Typeface.create("serif", 1);
            case 14:
                return pl.p1("fonts/rcondensedbold.ttf");
            case 15:
                return pl.p1("fonts/rmono.ttf");
            default:
                return pl.p1("fonts/mw_bold.ttf");
        }
    }

    @Override // hx4
    public final void b(Object obj, fx4 fx4Var, int[] iArr) {
        wc8 wc8Var = (wc8) obj;
        rp rpVar = wc8Var.e;
        if (rpVar.q(fx4Var, new sc8(wc8Var, (byte) 1)) || wc8Var.d == null) {
            byte b = wc8Var.E;
            wc8Var.d = (b == 1 || b == 2 || b == 10 || !wc8Var.F) ? (ArrayList) rpVar.e : (ArrayList) rpVar.d;
            FrameLayout frameLayout = wc8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            mc9 mc9Var = wc8Var.r;
            if (mc9Var != null && mc9Var.getEmptyView() == null) {
                wc8Var.r.setEmptyView(wc8Var.x);
            }
            q30 q30Var = wc8Var.s;
            if (q30Var != null) {
                q30Var.f();
            }
            wc8Var.h = false;
        }
    }

    @Override // bv7
    public final String c(int i) {
        return i == 0 ? qf6.M0(2131753784, null) : i == 1 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G(1, "Minutes", new Object[0])) : i == 2 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G(5, "Minutes", new Object[0])) : i == 3 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G(1, "Hours", new Object[0])) : i == 4 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // qra
    public final void d(Object obj, float f) {
        iz7 iz7Var = (iz7) obj;
        switch (this.a) {
            case 5:
                iz7Var.f = f;
                if (!iz7Var.E || iz7Var.G) {
                    iz7Var.c.setStrokeWidth(pl.T1(iz7Var.w, iz7Var.x, f));
                    iz7Var.f();
                }
                iz7Var.invalidate();
                break;
            case 6:
            default:
                iz7Var.s = f;
                iz7Var.f();
                break;
            case 7:
                iz7Var.n = f;
                if (!iz7Var.E || iz7Var.G) {
                    iz7Var.f();
                }
                iz7Var.invalidate();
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

    @Override // pra
    public final float get(Object obj) {
        iz7 iz7Var = (iz7) obj;
        switch (this.a) {
            case 4:
                return iz7Var.f;
            case 5:
            default:
                return iz7Var.s;
            case 6:
                return iz7Var.n;
        }
    }

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        Bitmap bitmap = o49.a;
        return (((int) en4.A(dod.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                qdVar.dismiss();
                break;
            case 2:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ywc());
                    break;
                }
                break;
            case 26:
                qdVar.dismiss();
                break;
            case 27:
                qdVar.dismiss();
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        return d9d.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // rf3
    public final void i(f29 f29Var) {
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
