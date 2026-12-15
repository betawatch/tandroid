// default package

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao0 implements ky7, vd, wmc, qva, rva, u01, owa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, dj9, fua, qf9, etc, wm0, bk, xt5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao0(ge1 ge1Var, int i, q41 q41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().A0(1, i, z, false);
                break;
            default:
                MediaController.y().A0(1, i, z, false);
                break;
        }
    }

    @Override // etc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // rva
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override // ky7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // dj9
    public final void call() {
        throw null;
    }

    @Override // fua
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // qva
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override // fua
    public final RecyclerView h(View view) {
        return ((pk1) view).a;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // owa
    public final void k(int i) {
        if (i == 0) {
            goa.z(3);
            return;
        }
        if (i == 1) {
            goa.z(0);
        } else if (i == 2) {
            goa.z(1);
        } else if (i == 3) {
            goa.z(2);
        }
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                break;
            case 2:
                deVar.dismiss();
                break;
            case 6:
                deVar.dismiss();
                break;
            case 7:
                deVar.dismiss();
                break;
            case 14:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // fua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof db9) {
            db9 db9Var = (db9) t;
            db9Var.L(0);
            db9Var.stop();
            db9Var.P(false, 0.0f);
        }
    }

    public /* synthetic */ ao0(byte b) {
        this.a = b;
    }

    public /* synthetic */ ao0(Object obj, byte b) {
        this.a = b;
    }

    @Override // u01
    public final void cancel() {
    }

    @Override // owa
    public final void p() {
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }
}
