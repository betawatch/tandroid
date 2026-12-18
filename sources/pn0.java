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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn0 implements mn0, o48, wd, xvc, o3b, p3b, k11, n4b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, cq9, c2b, om9, q3d, ck {
    public final /* synthetic */ byte a;

    public /* synthetic */ pn0(xe1 xe1Var, int i, h51 h51Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void i(String str) {
        throw new ParseException(str);
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // q3d
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // p3b
    public final void b(Object obj, float f) {
        ty0 ty0Var = (ty0) obj;
        ty0Var.c = f;
        ty0Var.f.invalidate();
        ty0Var.b0.setAlpha(f);
        ty0Var.J();
        ty0Var.H();
    }

    @Override // o48
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // cq9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // c2b
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override // o3b
    public final float get(Object obj) {
        return ((ty0) obj).c;
    }

    @Override // c2b
    public final RecyclerView j(View view) {
        return ((ll1) view).a;
    }

    @Override // n4b
    public final void n(int i) {
        if (i == 0) {
            hwa.z(3);
            return;
        }
        if (i == 1) {
            hwa.z(0);
        } else if (i == 2) {
            hwa.z(1);
        } else if (i == 3) {
            hwa.z(2);
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        switch (this.a) {
            case 0:
                return j6c.p1(0.7f, j6c.u0(j6c.X5, f6cVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 3:
                eeVar.dismiss();
                break;
            case 4:
                eeVar.dismiss();
                break;
            case 8:
                eeVar.dismiss();
                break;
            case 9:
                eeVar.dismiss();
                break;
            case 16:
                eeVar.dismiss();
                break;
            default:
                eeVar.dismiss();
                break;
        }
    }

    @Override // c2b
    public final /* synthetic */ void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    public /* synthetic */ pn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ pn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // k11
    public final void cancel() {
    }

    @Override // n4b
    public final void q() {
    }
}
