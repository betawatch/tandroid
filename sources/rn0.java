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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements js7, fe, qfc, toa, uoa, l01, tpa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, wc9, pna, ylc, h99, nm0, hk, jp5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rn0(ud1 ud1Var, int i, h41 h41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // ylc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // uoa
    public final void b(Object obj, float f) {
        wx0 wx0Var = (wx0) obj;
        wx0Var.c = f;
        wx0Var.f.invalidate();
        wx0Var.Y.setAlpha(f);
        wx0Var.J();
        wx0Var.H();
    }

    @Override // js7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // wc9
    public final void call() {
        throw null;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // pna
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override // toa
    public final float get(Object obj) {
        return ((wx0) obj).c;
    }

    @Override // pna
    public final RecyclerView k(View view) {
        return ((dk1) view).a;
    }

    @Override // tpa
    public final void l(int i) {
        if (i == 0) {
            rha.z(3);
            return;
        }
        if (i == 1) {
            rha.z(0);
        } else if (i == 2) {
            rha.z(1);
        } else if (i == 3) {
            rha.z(2);
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$1(audioSamples);
    }

    @Override // pna
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 1:
                ieVar.dismiss();
                break;
            case 2:
                ieVar.dismiss();
                break;
            case 6:
                ieVar.dismiss();
                break;
            case 7:
                ieVar.dismiss();
                break;
            case 14:
                ieVar.dismiss();
                break;
            default:
                ieVar.dismiss();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof q49) {
            q49 q49Var = (q49) t;
            q49Var.K(0);
            q49Var.stop();
            q49Var.O(false, 0.0f);
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                break;
            default:
                MediaController.z().F0(1, i, z, false);
                break;
        }
    }

    public /* synthetic */ rn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ rn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // l01
    public final void cancel() {
    }

    @Override // tpa
    public final void n() {
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
