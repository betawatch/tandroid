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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn0 implements mn0, yz7, re, tbf, wva, xva, d11, wwa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, bk9, dua, pg9, rjf, ok {
    public final /* synthetic */ byte a;

    public /* synthetic */ pn0(je1 je1Var, int i, z41 z41Var) {
        this.a = (byte) 21;
    }

    public static /* bridge */ /* synthetic */ RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void k(String str) {
        throw new ParseException(str);
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override // rjf
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // yz7
    public final String b(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // xva
    public final void c(Object obj, float f) {
        ny0 ny0Var = (ny0) obj;
        ny0Var.c = f;
        ny0Var.f.invalidate();
        ny0Var.b0.setAlpha(f);
        ny0Var.J();
        ny0Var.H();
    }

    @Override // bk9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        switch (this.a) {
            case 0:
                return yle.q1(0.7f, yle.u0(yle.X5, uleVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // dua
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override // wva
    public final float get(Object obj) {
        return ((ny0) obj).c;
    }

    @Override // dua
    public final RecyclerView i(View view) {
        return ((tk1) view).a;
    }

    @Override // wwa
    public final void m(int i) {
        if (i == 0) {
            apa.B(3);
            return;
        }
        if (i == 1) {
            apa.B(0);
        } else if (i == 2) {
            apa.B(1);
        } else if (i == 3) {
            apa.B(2);
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // dua
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 3:
                zeVar.dismiss();
                break;
            case 4:
                zeVar.dismiss();
                break;
            case 8:
                zeVar.dismiss();
                break;
            case 9:
                zeVar.dismiss();
                break;
            case 16:
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }

    public /* synthetic */ pn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ pn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // d11
    public final void cancel() {
    }

    @Override // wwa
    public final void o() {
    }
}
