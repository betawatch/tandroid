// default package

import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svc b;

    public /* synthetic */ lvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                if (svcVar.c == 2) {
                    if (svcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(svcVar.y);
                        sb.append(" in=");
                        sb.append(svcVar.w);
                        sb.append("B out=");
                        sb.append(svcVar.x);
                        sb.append("B (ratio ");
                        sb.append(svcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(svcVar.w / svcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b2 = svcVar.F;
                        to9.s(b2 == 1 ? "MediaController" : b2 == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        if4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (svcVar.c == 2) {
                    svcVar.u();
                    break;
                }
                break;
            case 2:
                svcVar.t();
                gw1 gw1Var = svcVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new jwa());
                    break;
                }
                break;
            default:
                boolean z = svcVar.c == 4;
                svcVar.k("field send preview", false);
                kvc kvcVar = svcVar.L;
                if (kvcVar != null) {
                    ul.f3(new bnc(svcVar, kvcVar, (byte) 20), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
