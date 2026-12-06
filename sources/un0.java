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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class un0 implements sw7, td, lkc, ota, pta, p01, mua, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, eh9, esa, pd9, uqc, qm0, vj, xr5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ un0(yd1 yd1Var, int i, l41 l41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                break;
            default:
                MediaController.z().F0(1, i, z, false);
                break;
        }
    }

    @Override // uqc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // esa
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override // pta
    public final void c(Object obj, float f) {
        ay0 ay0Var = (ay0) obj;
        ay0Var.c = f;
        ay0Var.f.invalidate();
        ay0Var.Y.setAlpha(f);
        ay0Var.J();
        ay0Var.H();
    }

    @Override // eh9
    public final void call() {
        throw null;
    }

    @Override // sw7
    public final String d(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // esa
    public final RecyclerView g(View view) {
        return ((jk1) view).a;
    }

    @Override // ota
    public final float get(Object obj) {
        return ((ay0) obj).c;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // mua
    public final void j(int i) {
        if (i == 0) {
            fma.z(3);
            return;
        }
        if (i == 1) {
            fma.z(0);
        } else if (i == 2) {
            fma.z(1);
        } else if (i == 3) {
            fma.z(2);
        }
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // esa
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 1:
                wdVar.dismiss();
                break;
            case 2:
                wdVar.dismiss();
                break;
            case 6:
                wdVar.dismiss();
                break;
            case 7:
                wdVar.dismiss();
                break;
            case 14:
                wdVar.dismiss();
                break;
            default:
                wdVar.dismiss();
                break;
        }
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof d99) {
            d99 d99Var = (d99) t;
            d99Var.L(0);
            d99Var.stop();
            d99Var.P(false, 0.0f);
        }
    }

    public /* synthetic */ un0(byte b) {
        this.a = b;
    }

    public /* synthetic */ un0(Object obj, byte b) {
        this.a = b;
    }

    @Override // p01
    public final void cancel() {
    }

    @Override // mua
    public final void n() {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
