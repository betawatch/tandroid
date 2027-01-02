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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gn0 implements dn0, ct7, te, wjf, ika, jka, n01, ila, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ya9, pia, n79, trf, qk {
    public final /* synthetic */ byte a;

    public /* synthetic */ gn0(od1 od1Var, int i, h41 h41Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void l(String str) {
        throw new ParseException(str);
    }

    @Override // trf
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // jka
    public final void b(Object obj, float f) {
        xx0 xx0Var = (xx0) obj;
        xx0Var.c = f;
        xx0Var.f.invalidate();
        xx0Var.b0.setAlpha(f);
        xx0Var.J();
        xx0Var.H();
    }

    @Override // ct7
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // ya9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // pia
    public final float e(RecyclerView recyclerView) {
        return ria.j(recyclerView);
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        switch (this.a) {
            case 0:
                return eve.q1(0.7f, eve.u0(eve.X5, aveVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // ika
    public final float get(Object obj) {
        return ((xx0) obj).c;
    }

    @Override // pia
    public final RecyclerView i(View view) {
        return ((uj1) view).a;
    }

    @Override // ila
    public final void k(int i) {
        if (i == 0) {
            yda.B(3);
            return;
        }
        if (i == 1) {
            yda.B(0);
        } else if (i == 2) {
            yda.B(1);
        } else if (i == 3) {
            yda.B(2);
        }
    }

    @Override // pia
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        s98.a(recyclerView);
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    public /* synthetic */ gn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ gn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // n01
    public final void cancel() {
    }

    @Override // ila
    public final void u() {
    }
}
