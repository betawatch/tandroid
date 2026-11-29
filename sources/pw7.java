// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw7 implements toa, uoa, by7, jp5, js7, nm0, st7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, fe, pv4, lfc {
    public final /* synthetic */ byte a;

    public /* synthetic */ pw7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        return t5d.b;
    }

    @Override // by7
    public final Typeface a() {
        switch (this.a) {
            case 7:
                return hm.n1("fonts/rmedium.ttf");
            case 8:
                return hm.n1("fonts/rmediumitalic.ttf");
            case 9:
                return Typeface.create("serif", 1);
            case 10:
                return hm.n1("fonts/rcondensedbold.ttf");
            case 11:
                return hm.n1("fonts/rmono.ttf");
            default:
                return hm.n1("fonts/mw_bold.ttf");
        }
    }

    @Override // uoa
    public final void b(Object obj, float f) {
        qw7 qw7Var = (qw7) obj;
        switch (this.a) {
            case 1:
                qw7Var.f = f;
                if (!qw7Var.E || qw7Var.G) {
                    qw7Var.c.setStrokeWidth(hm.R1(qw7Var.w, qw7Var.x, f));
                    qw7Var.f();
                }
                qw7Var.invalidate();
                break;
            case 2:
            default:
                qw7Var.s = f;
                qw7Var.f();
                break;
            case 3:
                qw7Var.n = f;
                if (!qw7Var.E || qw7Var.G) {
                    qw7Var.f();
                }
                qw7Var.invalidate();
                break;
        }
    }

    @Override // js7
    public final String c(int i) {
        return i == 0 ? nd6.M0(2131753760, null) : i == 1 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(1, "Minutes", new Object[0])) : i == 2 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(5, "Minutes", new Object[0])) : i == 3 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(1, "Hours", new Object[0])) : i == 4 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // pv4
    public final void d(Object obj, nv4 nv4Var, int[] iArr) {
        fa8 fa8Var = (fa8) obj;
        eq eqVar = fa8Var.e;
        if (eqVar.q(nv4Var, new ba8(fa8Var, (byte) 1)) || fa8Var.d == null) {
            byte b = fa8Var.E;
            fa8Var.d = (b == 1 || b == 2 || b == 10 || !fa8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = fa8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            u99 u99Var = fa8Var.r;
            if (u99Var != null && u99Var.getEmptyView() == null) {
                fa8Var.r.setEmptyView(fa8Var.x);
            }
            s30 s30Var = fa8Var.s;
            if (s30Var != null) {
                s30Var.f();
            }
            fa8Var.h = false;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 18:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        Bitmap bitmap = u19.a;
        return (((int) ow6.d(okd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // toa
    public final float get(Object obj) {
        qw7 qw7Var = (qw7) obj;
        switch (this.a) {
            case 0:
                return qw7Var.f;
            case 1:
            default:
                return qw7Var.s;
            case 2:
                return qw7Var.n;
        }
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        return num.intValue() == 0 ? h2b.b1(false, nd6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : nd6.E(r4.intValue(), ',');
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 22:
                ieVar.dismiss();
                break;
            case 23:
                ieVar.dismiss();
                break;
            case 24:
            default:
                ieVar.dismiss();
                break;
            case 25:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 26:
                ieVar.dismiss();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q49 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
