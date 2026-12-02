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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn0 implements lu7, ed, uhc, zqa, ara, xz0, yra, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ye9, vpa, coc, hb9, yl0, gj, nq5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ cn0(gd1 gd1Var, int i, t31 t31Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // coc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // vpa
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof t69) {
            t69 t69Var = (t69) t;
            t69Var.K(0);
            t69Var.stop();
            t69Var.O(false, 0.0f);
        }
    }

    @Override // lu7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // ye9
    public final void call() {
        throw null;
    }

    @Override // ara
    public final void d(Object obj, float f) {
        ix0 ix0Var = (ix0) obj;
        ix0Var.c = f;
        ix0Var.f.invalidate();
        ix0Var.Y.setAlpha(f);
        ix0Var.J();
        ix0Var.H();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // zqa
    public final float get(Object obj) {
        return ((ix0) obj).c;
    }

    @Override // vpa
    public final RecyclerView i(View view) {
        return ((qj1) view).a;
    }

    @Override // yra
    public final void l(int i) {
        if (i == 0) {
            wja.z(3);
            return;
        }
        if (i == 1) {
            wja.z(0);
        } else if (i == 2) {
            wja.z(1);
        } else if (i == 3) {
            wja.z(2);
        }
    }

    @Override // yl0
    public final int m(atb atbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // vpa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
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

    @Override // xz0
    public final void cancel() {
    }

    @Override // yra
    public final void n() {
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
