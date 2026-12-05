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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements lw7, nd, ekc, bta, cta, k01, dua, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, tg9, rra, gd9, nqc, lm0, pj, qr5 {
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

    @Override // nqc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // rra
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof u89) {
            u89 u89Var = (u89) t;
            u89Var.L(0);
            u89Var.stop();
            u89Var.P(false, 0.0f);
        }
    }

    @Override // lw7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // tg9
    public final void call() {
        throw null;
    }

    @Override // cta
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

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // bta
    public final float get(Object obj) {
        return ((vx0) obj).c;
    }

    @Override // rra
    public final RecyclerView h(View view) {
        return ((dk1) view).a;
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // dua
    public final void l(int i) {
        if (i == 0) {
            tla.z(3);
            return;
        }
        if (i == 1) {
            tla.z(0);
        } else if (i == 2) {
            tla.z(1);
        } else if (i == 3) {
            tla.z(2);
        }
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

    @Override // rra
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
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

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // k01
    public final void cancel() {
    }

    @Override // dua
    public final void p() {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }
}
