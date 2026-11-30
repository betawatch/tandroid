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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm0 implements gt7, fd, mgc, spa, tpa, mz0, tqa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, td9, noa, vmc, ea9, nl0, hj, rp5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rm0(vc1 vc1Var, int i, i31 i31Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // vmc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // noa
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    @Override // gt7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // td9
    public final void call() {
        throw null;
    }

    @Override // tpa
    public final void d(Object obj, float f) {
        xw0 xw0Var = (xw0) obj;
        xw0Var.c = f;
        xw0Var.f.invalidate();
        xw0Var.Y.setAlpha(f);
        xw0Var.J();
        xw0Var.H();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // spa
    public final float get(Object obj) {
        return ((xw0) obj).c;
    }

    @Override // noa
    public final RecyclerView i(View view) {
        return ((ej1) view).a;
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // tqa
    public final void l(int i) {
        if (i == 0) {
            qia.z(3);
            return;
        }
        if (i == 1) {
            qia.z(0);
        } else if (i == 2) {
            qia.z(1);
        } else if (i == 3) {
            qia.z(2);
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // noa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 1:
                idVar.dismiss();
                break;
            case 2:
                idVar.dismiss();
                break;
            case 6:
                idVar.dismiss();
                break;
            case 7:
                idVar.dismiss();
                break;
            case 14:
                idVar.dismiss();
                break;
            default:
                idVar.dismiss();
                break;
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof p59) {
            p59 p59Var = (p59) t;
            p59Var.K(0);
            p59Var.stop();
            p59Var.O(false, 0.0f);
        }
    }

    @Override // hj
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

    public /* synthetic */ rm0(byte b) {
        this.a = b;
    }

    public /* synthetic */ rm0(Object obj, byte b) {
        this.a = b;
    }

    @Override // mz0
    public final void cancel() {
    }

    @Override // tqa
    public final void o() {
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
