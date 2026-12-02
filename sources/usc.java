// default package

import android.util.Log;
import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class usc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btc b;

    public /* synthetic */ usc(btc btcVar, byte b) {
        this.a = b;
        this.b = btcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        btc btcVar = this.b;
        switch (b) {
            case 0:
                if (btcVar.c == 2) {
                    if (btcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                        sb.append(btcVar.y);
                        sb.append(" in=");
                        sb.append(btcVar.w);
                        sb.append("B out=");
                        sb.append(btcVar.x);
                        sb.append("B (ratio ");
                        sb.append(btcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(btcVar.w / btcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = btcVar.F;
                        et2.w(sb, b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", "VoiceLive");
                        break;
                    } else {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                btcVar.n("field send preview");
                break;
            case 2:
                if (btcVar.c == 2) {
                    btcVar.v();
                    break;
                }
                break;
            default:
                btcVar.u();
                ov1 ov1Var = btcVar.b.a.E3;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new vta());
                    break;
                }
                break;
        }
    }
}
