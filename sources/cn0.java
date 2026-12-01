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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn0 implements ku7, ed, rhc, yqa, zqa, xz0, xra, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, xe9, upa, ync, gb9, yl0, gj, oq5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ cn0(gd1 gd1Var, int i, t31 t31Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // ync
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // zqa
    public final void b(Object obj, float f) {
        ix0 ix0Var = (ix0) obj;
        ix0Var.c = f;
        ix0Var.f.invalidate();
        ix0Var.Y.setAlpha(f);
        ix0Var.J();
        ix0Var.H();
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof r69) {
            r69 r69Var = (r69) t;
            r69Var.K(0);
            r69Var.stop();
            r69Var.O(false, 0.0f);
        }
    }

    @Override // ku7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // xe9
    public final void call() {
        throw null;
    }

    @Override // upa
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // upa
    public final RecyclerView f(View view) {
        return ((qj1) view).a;
    }

    @Override // yqa
    public final float get(Object obj) {
        return ((ix0) obj).c;
    }

    @Override // xra
    public final void j(int i) {
        if (i == 0) {
            vja.z(3);
            return;
        }
        if (i == 1) {
            vja.z(0);
        } else if (i == 2) {
            vja.z(1);
        } else if (i == 3) {
            vja.z(2);
        }
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // upa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 1:
                hdVar.dismiss();
                break;
            case 2:
                hdVar.dismiss();
                break;
            case 6:
                hdVar.dismiss();
                break;
            case 7:
                hdVar.dismiss();
                break;
            case 14:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    @Override // gj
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

    public /* synthetic */ cn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ cn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // xz0
    public final void cancel() {
    }

    @Override // xra
    public final void m() {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }
}
