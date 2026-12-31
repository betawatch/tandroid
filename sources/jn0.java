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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jn0 implements gn0, rv7, te, xjf, fpa, gpa, s01, eqa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, re9, mna, eb9, vrf, qk {
    public final /* synthetic */ byte a;

    public /* synthetic */ jn0(ud1 ud1Var, int i, n41 n41Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // vrf
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // rv7
    public final String b(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // gpa
    public final void c(Object obj, float f) {
        cy0 cy0Var = (cy0) obj;
        cy0Var.c = f;
        cy0Var.f.invalidate();
        cy0Var.b0.setAlpha(f);
        cy0Var.J();
        cy0Var.H();
    }

    @Override // re9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        switch (this.a) {
            case 0:
                return ave.q1(0.7f, ave.u0(ave.X5, wueVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // mna
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override // fpa
    public final float get(Object obj) {
        return ((cy0) obj).c;
    }

    @Override // mna
    public final RecyclerView i(View view) {
        return ((bk1) view).a;
    }

    @Override // eqa
    public final void m(int i) {
        if (i == 0) {
            oia.B(3);
            return;
        }
        if (i == 1) {
            oia.B(0);
        } else if (i == 2) {
            oia.B(1);
        } else if (i == 3) {
            oia.B(2);
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 3:
                bfVar.dismiss();
                break;
            case 4:
                bfVar.dismiss();
                break;
            case 8:
                bfVar.dismiss();
                break;
            case 9:
                bfVar.dismiss();
                break;
            case 16:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // mna
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    public /* synthetic */ jn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ jn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // s01
    public final void cancel() {
    }

    @Override // eqa
    public final void p() {
    }
}
