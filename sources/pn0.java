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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn0 implements mn0, sy7, re, c8f, cua, dua, c11, bva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ji9, ksa, xe9, uff, ok {
    public final /* synthetic */ byte a;

    public /* synthetic */ pn0(ie1 ie1Var, int i, y41 y41Var) {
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

    @Override // uff
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // sy7
    public final String b(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override // dua
    public final void c(Object obj, float f) {
        ny0 ny0Var = (ny0) obj;
        ny0Var.c = f;
        ny0Var.f.invalidate();
        ny0Var.b0.setAlpha(f);
        ny0Var.J();
        ny0Var.H();
    }

    @Override // ji9
    public final void call() {
        throw null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        switch (this.a) {
            case 0:
                return aje.q1(0.7f, aje.u0(aje.X5, wieVar));
            default:
                return TLObject.FLAG_31;
        }
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // ksa
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override // cua
    public final float get(Object obj) {
        return ((ny0) obj).c;
    }

    @Override // ksa
    public final RecyclerView i(View view) {
        return ((sk1) view).a;
    }

    @Override // bva
    public final void m(int i) {
        if (i == 0) {
            fna.B(3);
            return;
        }
        if (i == 1) {
            fna.B(0);
        } else if (i == 2) {
            fna.B(1);
        } else if (i == 3) {
            fna.B(2);
        }
    }

    @Override // ksa
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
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

    @Override // c11
    public final void cancel() {
    }

    @Override // bva
    public final void o() {
    }
}
