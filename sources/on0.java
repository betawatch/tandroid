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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements av7, md, oic, ora, pra, j01, qsa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, nf9, kqa, woc, yb9, km0, oj, hr5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ on0(sd1 sd1Var, int i, f41 f41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof k79) {
            k79 k79Var = (k79) t;
            k79Var.L(0);
            k79Var.stop();
            k79Var.P(false, 0.0f);
        }
    }

    @Override // woc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // kqa
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
    }

    @Override // av7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // nf9
    public final void call() {
        throw null;
    }

    @Override // pra
    public final void d(Object obj, float f) {
        ux0 ux0Var = (ux0) obj;
        ux0Var.c = f;
        ux0Var.f.invalidate();
        ux0Var.Y.setAlpha(f);
        ux0Var.J();
        ux0Var.H();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // ora
    public final float get(Object obj) {
        return ((ux0) obj).c;
    }

    @Override // kqa
    public final RecyclerView i(View view) {
        return ((dk1) view).a;
    }

    @Override // qsa
    public final void k(int i) {
        if (i == 0) {
            lka.z(3);
            return;
        }
        if (i == 1) {
            lka.z(0);
        } else if (i == 2) {
            lka.z(1);
        } else if (i == 3) {
            lka.z(2);
        }
    }

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 1:
                pdVar.dismiss();
                break;
            case 2:
                pdVar.dismiss();
                break;
            case 6:
                pdVar.dismiss();
                break;
            case 7:
                pdVar.dismiss();
                break;
            case 14:
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // kqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().E0(1, i, z, false);
                break;
            default:
                MediaController.y().E0(1, i, z, false);
                break;
        }
    }

    public /* synthetic */ on0(byte b) {
        this.a = b;
    }

    public /* synthetic */ on0(Object obj, byte b) {
        this.a = b;
    }

    @Override // j01
    public final void cancel() {
    }

    @Override // qsa
    public final void p() {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
