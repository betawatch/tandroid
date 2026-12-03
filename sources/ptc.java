// default package

import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ptc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtc b;

    public /* synthetic */ ptc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                if (wtcVar.c == 2) {
                    if (wtcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(wtcVar.y);
                        sb.append(" in=");
                        sb.append(wtcVar.w);
                        sb.append("B out=");
                        sb.append(wtcVar.x);
                        sb.append("B (ratio ");
                        sb.append(wtcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(wtcVar.w / wtcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = wtcVar.F;
                        dn9.s(b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        ve4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (wtcVar.c == 2) {
                    wtcVar.u();
                    break;
                }
                break;
            case 2:
                wtcVar.t();
                bw1 bw1Var = wtcVar.b.a.E3;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new oua());
                    break;
                }
                break;
            default:
                boolean z = wtcVar.c == 4;
                wtcVar.k("field send preview", false);
                otc otcVar = wtcVar.L;
                if (otcVar != null) {
                    ol.e3(new jmc(wtcVar, otcVar, (byte) 9), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
