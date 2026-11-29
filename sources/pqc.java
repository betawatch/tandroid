// default package

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqc b;

    public /* synthetic */ pqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                if (wqcVar.c == 2) {
                    if (wqcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                        sb.append(wqcVar.y);
                        sb.append(" in=");
                        sb.append(wqcVar.w);
                        sb.append("B out=");
                        sb.append(wqcVar.x);
                        sb.append("B (ratio ");
                        sb.append(wqcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(wqcVar.w / wqcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = wqcVar.F;
                        ht2.x(sb, b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", "VoiceLive");
                        break;
                    } else {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                wqcVar.n("field send preview");
                break;
            case 2:
                if (wqcVar.c == 2) {
                    wqcVar.v();
                    break;
                }
                break;
            default:
                wqcVar.u();
                zv1 zv1Var = wqcVar.b.a.E3;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new rra());
                    break;
                }
                break;
        }
    }
}
