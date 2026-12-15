// default package

import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class byc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyc b;

    public /* synthetic */ byc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                jycVar.i(true);
                break;
            case 1:
                if (jycVar.c == 2) {
                    if (jycVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(jycVar.y);
                        sb.append(" in=");
                        sb.append(jycVar.w);
                        sb.append("B out=");
                        sb.append(jycVar.x);
                        sb.append("B (ratio ");
                        sb.append(jycVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(jycVar.w / jycVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        ss9.r(jycVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        cg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (jycVar.c == 2) {
                    jycVar.x();
                    break;
                }
                break;
            case 3:
                jycVar.v();
                gw1 gw1Var = jycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new oya());
                    break;
                }
                break;
            default:
                boolean z = jycVar.c == 4;
                jycVar.j("field send preview", false);
                ayc aycVar = jycVar.O;
                if (aycVar != null) {
                    bm.g3(new kwc(jycVar, aycVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
