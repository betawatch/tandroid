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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements bv7, md, pic, pra, qra, j01, rsa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, of9, lqa, xoc, zb9, km0, oj, ir5 {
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

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof l79) {
            l79 l79Var = (l79) t;
            l79Var.K(0);
            l79Var.stop();
            l79Var.O(false, 0.0f);
        }
    }

    @Override // xoc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // lqa
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override // bv7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // of9
    public final void call() {
        throw null;
    }

    @Override // qra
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

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // pra
    public final float get(Object obj) {
        return ((ux0) obj).c;
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        return ((dk1) view).a;
    }

    @Override // rsa
    public final void k(int i) {
        if (i == 0) {
            mka.z(3);
            return;
        }
        if (i == 1) {
            mka.z(0);
        } else if (i == 2) {
            mka.z(1);
        } else if (i == 3) {
            mka.z(2);
        }
    }

    @Override // km0
    public final int l(stb stbVar, boolean z) {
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

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        dn9.d(recyclerView);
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

    @Override // rsa
    public final void p() {
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }
}
