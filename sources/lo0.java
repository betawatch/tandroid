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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lo0 implements io0, y58, ve, phe, d5b, e5b, e21, d6b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, or9, i3b, bo9, gpe, bl {
    public final /* synthetic */ byte a;

    public /* synthetic */ lo0(rf1 rf1Var, int i, b61 b61Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // gpe
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // e5b
    public final void b(Object obj, float f) {
        nz0 nz0Var = (nz0) obj;
        nz0Var.c = f;
        nz0Var.f.invalidate();
        nz0Var.b0.setAlpha(f);
        nz0Var.J();
        nz0Var.H();
    }

    @Override // y58
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // or9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        switch (this.a) {
            case 0:
                return ord.q1(0.7f, ord.u0(ord.X5, krdVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // i3b
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override // d5b
    public final float get(Object obj) {
        return ((nz0) obj).c;
    }

    @Override // i3b
    public final RecyclerView i(View view) {
        return ((dm1) view).a;
    }

    @Override // d6b
    public final void m(int i) {
        if (i == 0) {
            pxa.B(3);
            return;
        }
        if (i == 1) {
            pxa.B(0);
        } else if (i == 2) {
            pxa.B(1);
        } else if (i == 3) {
            pxa.B(2);
        }
    }

    @Override // i3b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 3:
                dfVar.dismiss();
                break;
            case 4:
                dfVar.dismiss();
                break;
            case 8:
                dfVar.dismiss();
                break;
            case 9:
                dfVar.dismiss();
                break;
            case 16:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    public /* synthetic */ lo0(byte b) {
        this.a = b;
    }

    public /* synthetic */ lo0(Object obj, byte b) {
        this.a = b;
    }

    @Override // e21
    public final void cancel() {
    }

    @Override // d6b
    public final void p() {
    }
}
