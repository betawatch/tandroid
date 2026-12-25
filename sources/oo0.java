// default package

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class oo0 implements lo0, p58, we, bxc, l4b, m4b, i21, l5b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, uq9, q2b, hn9, p4d, cl {
    public final /* synthetic */ byte a;

    public /* synthetic */ oo0(vf1 vf1Var, int i, f61 f61Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // p4d
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // m4b
    public final void b(Object obj, float f) {
        rz0 rz0Var = (rz0) obj;
        rz0Var.c = f;
        rz0Var.f.invalidate();
        rz0Var.b0.setAlpha(f);
        rz0Var.J();
        rz0Var.H();
    }

    @Override // p58
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // uq9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // q2b
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override // l4b
    public final float get(Object obj) {
        return ((rz0) obj).c;
    }

    @Override // q2b
    public final RecyclerView h(View view) {
        return ((hm1) view).a;
    }

    @Override // l5b
    public final void j(int i) {
        if (i == 0) {
            xwa.B(3);
            return;
        }
        if (i == 1) {
            xwa.B(0);
        } else if (i == 2) {
            xwa.B(1);
        } else if (i == 3) {
            xwa.B(2);
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        switch (this.a) {
            case 0:
                return d7c.q1(0.7f, d7c.u0(d7c.X5, z6cVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // q2b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 3:
                efVar.dismiss();
                break;
            case 4:
                efVar.dismiss();
                break;
            case 8:
                efVar.dismiss();
                break;
            case 9:
                efVar.dismiss();
                break;
            case 16:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    public /* synthetic */ oo0(byte b) {
        this.a = b;
    }

    public /* synthetic */ oo0(Object obj, byte b) {
        this.a = b;
    }

    @Override // i21
    public final void cancel() {
    }

    @Override // l5b
    public final void o() {
    }
}
