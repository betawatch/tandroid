// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw7 implements moa, qx7, no5, yr7, nl0, it7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ed, afc, lpa {
    public final /* synthetic */ byte a;

    public /* synthetic */ gw7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ Font e(Object obj) {
        return (Font) obj;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        return i5d.b;
    }

    @Override // qx7
    public final Typeface a() {
        switch (this.a) {
            case 2:
                return gl.o1("fonts/rmedium.ttf");
            case 3:
                return gl.o1("fonts/rmediumitalic.ttf");
            case 4:
                return Typeface.create("serif", 1);
            case 5:
                return gl.o1("fonts/rcondensedbold.ttf");
            case 6:
                return gl.o1("fonts/rmono.ttf");
            default:
                return gl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override // moa
    public final void b(Object obj, float f) {
        hw7 hw7Var = (hw7) obj;
        hw7Var.s = f;
        hw7Var.f();
    }

    @Override // yr7
    public final String c(int i) {
        return i == 0 ? sc6.M0(2131753784, null) : i == 1 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(1, "Minutes", new Object[0])) : i == 2 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(5, "Minutes", new Object[0])) : i == 3 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(1, "Hours", new Object[0])) : i == 4 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 13:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? b2b.a1(false, sc6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : sc6.E(r4.intValue(), ',');
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        Bitmap bitmap = m19.a;
        return (((int) uv6.d(bkd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // lpa
    public final void l(int i) {
        kha.X0 = i;
        kha.x();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        j49 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 17:
                hdVar.dismiss();
                break;
            case 18:
                hdVar.dismiss();
                break;
            case 19:
                Drawable[] drawableArr = PhotoViewer.d9;
                break;
            case 20:
                hdVar.dismiss();
                break;
            case 21:
                hdVar.dismiss();
                break;
            case 22:
            case 23:
            default:
                hdVar.dismiss();
                break;
            case 24:
                RectF rectF = ProfileActivity.Z6;
                hdVar.dismiss();
                break;
            case 25:
                hdVar.dismiss();
                break;
        }
    }

    @Override // lpa
    public final void n() {
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }
}
