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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm0 implements yr7, ed, ffc, loa, moa, mz0, lpa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, mc9, gna, nlc, y89, nl0, gj, no5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rm0(uc1 uc1Var, int i, i31 i31Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void i(String str) {
        throw new ParseException(str);
    }

    @Override // nlc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // moa
    public final void b(Object obj, float f) {
        xw0 xw0Var = (xw0) obj;
        xw0Var.c = f;
        xw0Var.f.invalidate();
        xw0Var.Y.setAlpha(f);
        xw0Var.J();
        xw0Var.H();
    }

    @Override // yr7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // mc9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // gna
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override // loa
    public final float get(Object obj) {
        return ((xw0) obj).c;
    }

    @Override // gna
    public final RecyclerView j(View view) {
        return ((ej1) view).a;
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // lpa
    public final void l(int i) {
        if (i == 0) {
            kha.z(3);
            return;
        }
        if (i == 1) {
            kha.z(0);
        } else if (i == 2) {
            kha.z(1);
        } else if (i == 3) {
            kha.z(2);
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$1(audioSamples);
    }

    @Override // gna
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof j49) {
            j49 j49Var = (j49) t;
            j49Var.K(0);
            j49Var.stop();
            j49Var.O(false, 0.0f);
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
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
                MediaController.z().G0(1, i, z, false);
                break;
            default:
                MediaController.z().G0(1, i, z, false);
                break;
        }
    }

    public /* synthetic */ rm0(byte b) {
        this.a = b;
    }

    public /* synthetic */ rm0(Object obj, byte b) {
        this.a = b;
    }

    @Override // mz0
    public final void cancel() {
    }

    @Override // lpa
    public final void n() {
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }
}
