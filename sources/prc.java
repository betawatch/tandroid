// default package

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class prc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrc b;

    public /* synthetic */ prc(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                if (wrcVar.c == 2) {
                    if (wrcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                        sb.append(wrcVar.y);
                        sb.append(" in=");
                        sb.append(wrcVar.w);
                        sb.append("B out=");
                        sb.append(wrcVar.x);
                        sb.append("B (ratio ");
                        sb.append(wrcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(wrcVar.w / wrcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = wrcVar.F;
                        ls2.w(sb, b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", "VoiceLive");
                        break;
                    } else {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                wrcVar.n("field send preview");
                break;
            case 2:
                if (wrcVar.c == 2) {
                    wrcVar.v();
                    break;
                }
                break;
            default:
                wrcVar.u();
                cv1 cv1Var = wrcVar.b.a.E3;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new qsa());
                    break;
                }
                break;
        }
    }
}
