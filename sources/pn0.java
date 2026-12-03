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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements bv7, nd, pic, pra, qra, k01, rsa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, of9, lqa, xoc, zb9, lm0, pj, jr5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ pn0(td1 td1Var, int i, g41 g41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof l79) {
            l79 l79Var = (l79) t;
            l79Var.L(0);
            l79Var.stop();
            l79Var.P(false, 0.0f);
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
        vx0 vx0Var = (vx0) obj;
        vx0Var.c = f;
        vx0Var.f.invalidate();
        vx0Var.Y.setAlpha(f);
        vx0Var.J();
        vx0Var.H();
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
        return ((vx0) obj).c;
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        return ((ek1) view).a;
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

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                qdVar.dismiss();
                break;
            case 2:
                qdVar.dismiss();
                break;
            case 6:
                qdVar.dismiss();
                break;
            case 7:
                qdVar.dismiss();
                break;
            case 14:
                qdVar.dismiss();
                break;
            default:
                qdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        ep9.d(recyclerView);
    }

    @Override // pj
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

    public /* synthetic */ pn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ pn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // k01
    public final void cancel() {
    }

    @Override // rsa
    public final void p() {
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
