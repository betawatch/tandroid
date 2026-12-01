// default package

import android.app.NotificationChannel;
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
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at7 implements ed, xe3, yqa, zqa, b08, oq5, ku7, yl0, uv7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, mw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ at7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font h(Object obj) {
        return (Font) obj;
    }

    @Override // b08
    public final Typeface a() {
        switch (this.a) {
            case 12:
                return gl.o1("fonts/rmedium.ttf");
            case 13:
                return gl.o1("fonts/rmediumitalic.ttf");
            case 14:
                return Typeface.create("serif", 1);
            case 15:
                return gl.o1("fonts/rcondensedbold.ttf");
            case 16:
                return gl.o1("fonts/rmono.ttf");
            default:
                return gl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override // zqa
    public final void b(Object obj, float f) {
        ry7 ry7Var = (ry7) obj;
        switch (this.a) {
            case 6:
                ry7Var.f = f;
                if (!ry7Var.E || ry7Var.G) {
                    ry7Var.c.setStrokeWidth(gl.S1(ry7Var.w, ry7Var.x, f));
                    ry7Var.f();
                }
                ry7Var.invalidate();
                break;
            case 7:
            default:
                ry7Var.s = f;
                ry7Var.f();
                break;
            case 8:
                ry7Var.n = f;
                if (!ry7Var.E || ry7Var.G) {
                    ry7Var.f();
                }
                ry7Var.invalidate();
                break;
        }
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        r69 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // ku7
    public final String c(int i) {
        return i == 0 ? ve6.M0(2131753784, null) : i == 1 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(1, "Minutes", new Object[0])) : i == 2 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(5, "Minutes", new Object[0])) : i == 3 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(1, "Hours", new Object[0])) : i == 4 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // mw4
    public final void d(Object obj, kw4 kw4Var, int[] iArr) {
        fc8 fc8Var = (fc8) obj;
        dp dpVar = fc8Var.e;
        if (dpVar.q(kw4Var, new bc8(fc8Var, (byte) 1)) || fc8Var.d == null) {
            byte b = fc8Var.E;
            fc8Var.d = (b == 1 || b == 2 || b == 10 || !fc8Var.F) ? (ArrayList) dpVar.e : (ArrayList) dpVar.d;
            FrameLayout frameLayout = fc8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            tb9 tb9Var = fc8Var.r;
            if (tb9Var != null && tb9Var.getEmptyView() == null) {
                fc8Var.r.setEmptyView(fc8Var.x);
            }
            c30 c30Var = fc8Var.s;
            if (c30Var != null) {
                c30Var.f();
            }
            fc8Var.h = false;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 23:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // yqa
    public final float get(Object obj) {
        ry7 ry7Var = (ry7) obj;
        switch (this.a) {
            case 5:
                return ry7Var.f;
            case 6:
            default:
                return ry7Var.s;
            case 7:
                return ry7Var.n;
        }
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        Bitmap bitmap = w39.a;
        return (((int) sw6.d(dnd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 2:
                hdVar.dismiss();
                break;
            case 3:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new cwc());
                    break;
                }
                break;
            case 27:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // xe3
    public final void f(n19 n19Var) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }
}
