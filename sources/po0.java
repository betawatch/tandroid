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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class po0 implements mo0, d68, we, jyc, k5b, l5b, k21, k6b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ur9, q3b, ho9, a6d, cl {
    public final /* synthetic */ byte a;

    public /* synthetic */ po0(xf1 xf1Var, int i, h61 h61Var) {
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

    @Override // a6d
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // l5b
    public final void b(Object obj, float f) {
        sz0 sz0Var = (sz0) obj;
        sz0Var.c = f;
        sz0Var.f.invalidate();
        sz0Var.b0.setAlpha(f);
        sz0Var.J();
        sz0Var.H();
    }

    @Override // d68
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // ur9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // q3b
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override // k5b
    public final float get(Object obj) {
        return ((sz0) obj).c;
    }

    @Override // q3b
    public final RecyclerView h(View view) {
        return ((jm1) view).a;
    }

    @Override // k6b
    public final void j(int i) {
        if (i == 0) {
            yxa.B(3);
            return;
        }
        if (i == 1) {
            yxa.B(0);
        } else if (i == 2) {
            yxa.B(1);
        } else if (i == 3) {
            yxa.B(2);
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        switch (this.a) {
            case 0:
                return l8c.q1(0.7f, l8c.u0(l8c.X5, h8cVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // q3b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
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

    public /* synthetic */ po0(byte b) {
        this.a = b;
    }

    public /* synthetic */ po0(Object obj, byte b) {
        this.a = b;
    }

    @Override // k21
    public final void cancel() {
    }

    @Override // k6b
    public final void o() {
    }
}
