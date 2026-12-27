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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lo0 implements io0, k58, ve, dge, e4b, f4b, d21, e5b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, pq9, j2b, cn9, rne, bl {
    public final /* synthetic */ byte a;

    public /* synthetic */ lo0(qf1 qf1Var, int i, a61 a61Var) {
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

    @Override // rne
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // f4b
    public final void b(Object obj, float f) {
        nz0 nz0Var = (nz0) obj;
        nz0Var.c = f;
        nz0Var.f.invalidate();
        nz0Var.b0.setAlpha(f);
        nz0Var.J();
        nz0Var.H();
    }

    @Override // k58
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // pq9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        switch (this.a) {
            case 0:
                return fqd.q1(0.7f, fqd.u0(fqd.X5, bqdVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // j2b
    public final float g(RecyclerView recyclerView) {
        return l2b.j(recyclerView);
    }

    @Override // e4b
    public final float get(Object obj) {
        return ((nz0) obj).c;
    }

    @Override // j2b
    public final RecyclerView i(View view) {
        return ((cm1) view).a;
    }

    @Override // e5b
    public final void m(int i) {
        if (i == 0) {
            pwa.B(3);
            return;
        }
        if (i == 1) {
            pwa.B(0);
        } else if (i == 2) {
            pwa.B(1);
        } else if (i == 3) {
            pwa.B(2);
        }
    }

    @Override // j2b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        dd9.a(recyclerView);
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

    @Override // d21
    public final void cancel() {
    }

    @Override // e5b
    public final void p() {
    }
}
