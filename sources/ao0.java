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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao0 implements kx7, ud, wkc, fua, gua, u01, dva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, yh9, tsa, le9, drc, wm0, ak, at5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao0(de1 de1Var, int i, q41 q41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode e(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void i(String str) {
        throw new ParseException(str);
    }

    @Override // drc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof z99) {
            z99 z99Var = (z99) t;
            z99Var.L(0);
            z99Var.stop();
            z99Var.P(false, 0.0f);
        }
    }

    @Override // gua
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override // yh9
    public final void call() {
        throw null;
    }

    @Override // kx7
    public final String d(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // tsa
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override // fua
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // tsa
    public final RecyclerView j(View view) {
        return ((mk1) view).a;
    }

    @Override // dva
    public final void k(int i) {
        if (i == 0) {
            uma.z(3);
            return;
        }
        if (i == 1) {
            uma.z(0);
        } else if (i == 2) {
            uma.z(1);
        } else if (i == 3) {
            uma.z(2);
        }
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                ceVar.dismiss();
                break;
            case 2:
                ceVar.dismiss();
                break;
            case 6:
                ceVar.dismiss();
                break;
            case 7:
                ceVar.dismiss();
                break;
            case 14:
                ceVar.dismiss();
                break;
            default:
                ceVar.dismiss();
                break;
        }
    }

    @Override // tsa
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().B0(1, i, z, false);
                break;
            default:
                MediaController.y().B0(1, i, z, false);
                break;
        }
    }

    public /* synthetic */ ao0(byte b) {
        this.a = b;
    }

    public /* synthetic */ ao0(Object obj, byte b) {
        this.a = b;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // u01
    public final void cancel() {
    }

    @Override // dva
    public final void n() {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
