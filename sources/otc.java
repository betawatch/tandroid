// default package

import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class otc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vtc b;

    public /* synthetic */ otc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                if (vtcVar.c == 2) {
                    if (vtcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(vtcVar.y);
                        sb.append(" in=");
                        sb.append(vtcVar.w);
                        sb.append("B out=");
                        sb.append(vtcVar.x);
                        sb.append("B (ratio ");
                        sb.append(vtcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(vtcVar.w / vtcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = vtcVar.F;
                        cn9.s(b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        ue4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (vtcVar.c == 2) {
                    vtcVar.u();
                    break;
                }
                break;
            case 2:
                vtcVar.t();
                bw1 bw1Var = vtcVar.b.a.E3;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new nua());
                    break;
                }
                break;
            default:
                boolean z = vtcVar.c == 4;
                vtcVar.k("field send preview", false);
                ntc ntcVar = vtcVar.L;
                if (ntcVar != null) {
                    ol.e3(new imc(vtcVar, ntcVar, (byte) 9), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
