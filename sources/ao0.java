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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao0 implements ny7, vd, bnc, tva, uva, u01, rwa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, gj9, iua, tf9, itc, wm0, bk, au5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao0(ge1 ge1Var, int i, q41 q41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().A0(1, i, z, false);
                break;
            default:
                MediaController.y().A0(1, i, z, false);
                break;
        }
    }

    @Override // itc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // uva
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override // ny7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // gj9
    public final void call() {
        throw null;
    }

    @Override // iua
    public final float d(RecyclerView recyclerView) {
        return kua.j(recyclerView);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // tva
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override // iua
    public final RecyclerView h(View view) {
        return ((pk1) view).a;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // rwa
    public final void k(int i) {
        if (i == 0) {
            joa.z(3);
            return;
        }
        if (i == 1) {
            joa.z(0);
        } else if (i == 2) {
            joa.z(1);
        } else if (i == 3) {
            joa.z(2);
        }
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                break;
            case 2:
                deVar.dismiss();
                break;
            case 6:
                deVar.dismiss();
                break;
            case 7:
                deVar.dismiss();
                break;
            case 14:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // iua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ss9.d(recyclerView);
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof gb9) {
            gb9 gb9Var = (gb9) t;
            gb9Var.L(0);
            gb9Var.stop();
            gb9Var.P(false, 0.0f);
        }
    }

    public /* synthetic */ ao0(byte b) {
        this.a = b;
    }

    public /* synthetic */ ao0(Object obj, byte b) {
        this.a = b;
    }

    @Override // u01
    public final void cancel() {
    }

    @Override // rwa
    public final void p() {
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
