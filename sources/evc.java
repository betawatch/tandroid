// default package

import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class evc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvc b;

    public /* synthetic */ evc(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lvc lvcVar = this.b;
        switch (b) {
            case 0:
                if (lvcVar.c == 2) {
                    if (lvcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(lvcVar.y);
                        sb.append(" in=");
                        sb.append(lvcVar.w);
                        sb.append("B out=");
                        sb.append(lvcVar.x);
                        sb.append("B (ratio ");
                        sb.append(lvcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(lvcVar.w / lvcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = lvcVar.F;
                        io9.r(b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        ef4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (lvcVar.c == 2) {
                    lvcVar.u();
                    break;
                }
                break;
            case 2:
                lvcVar.t();
                bw1 bw1Var = lvcVar.b.a.E3;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new bwa());
                    break;
                }
                break;
            default:
                boolean z = lvcVar.c == 4;
                lvcVar.i("field send preview", false);
                dvc dvcVar = lvcVar.L;
                if (dvcVar != null) {
                    pl.f3(new umc(lvcVar, dvcVar, (byte) 20), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
