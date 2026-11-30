// default package

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ fqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                if (mqcVar.c == 2) {
                    if (mqcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                        sb.append(mqcVar.y);
                        sb.append(" in=");
                        sb.append(mqcVar.w);
                        sb.append("B out=");
                        sb.append(mqcVar.x);
                        sb.append("B (ratio ");
                        sb.append(mqcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(mqcVar.w / mqcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = mqcVar.F;
                        ks2.x(sb, b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", "VoiceLive");
                        break;
                    } else {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                mqcVar.n("field send preview");
                break;
            case 2:
                if (mqcVar.c == 2) {
                    mqcVar.v();
                    break;
                }
                break;
            default:
                mqcVar.u();
                cv1 cv1Var = mqcVar.b.a.E3;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new ira());
                    break;
                }
                break;
        }
    }
}
