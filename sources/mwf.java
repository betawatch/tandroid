// default package

import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class mwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwf b;

    public /* synthetic */ mwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                vwfVar.f(true);
                break;
            case 1:
                if (vwfVar.c == 2) {
                    if (vwfVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(vwfVar.y);
                        sb.append(" in=");
                        sb.append(vwfVar.w);
                        sb.append("B out=");
                        sb.append(vwfVar.x);
                        sb.append("B (ratio ");
                        sb.append(vwfVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(vwfVar.w / vwfVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        dd8.q(vwfVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        qe4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (vwfVar.c == 2) {
                    vwfVar.x();
                    break;
                }
                break;
            case 3:
                vwfVar.v();
                wu1 wu1Var = vwfVar.b.a.H3;
                if (wu1Var != null) {
                    wu1Var.presentFragment(new asa());
                    break;
                }
                break;
            default:
                boolean z = vwfVar.c == 4;
                vwfVar.j("field send preview", false);
                lwf lwfVar = vwfVar.R;
                if (lwfVar != null) {
                    pm.i3(new psf(vwfVar, lwfVar, (byte) 7), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
