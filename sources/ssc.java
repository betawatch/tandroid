// default package

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ssc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zsc b;

    public /* synthetic */ ssc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                if (zscVar.c == 2) {
                    if (zscVar.y != 0) {
                        StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                        sb.append(zscVar.y);
                        sb.append(" in=");
                        sb.append(zscVar.w);
                        sb.append("B out=");
                        sb.append(zscVar.x);
                        sb.append("B (ratio ");
                        sb.append(zscVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(zscVar.w / zscVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = zscVar.F;
                        et2.w(sb, b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", "VoiceLive");
                        break;
                    } else {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                zscVar.n("field send preview");
                break;
            case 2:
                if (zscVar.c == 2) {
                    zscVar.v();
                    break;
                }
                break;
            default:
                zscVar.u();
                ov1 ov1Var = zscVar.b.a.E3;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new uta());
                    break;
                }
                break;
        }
    }
}
