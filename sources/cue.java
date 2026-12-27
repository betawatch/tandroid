// default package

import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lue b;

    public /* synthetic */ cue(lue lueVar, byte b) {
        this.a = b;
        this.b = lueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lue lueVar = this.b;
        switch (b) {
            case 0:
                lueVar.h(true);
                break;
            case 1:
                if (lueVar.c == 2) {
                    if (lueVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(lueVar.y);
                        sb.append(" in=");
                        sb.append(lueVar.w);
                        sb.append("B out=");
                        sb.append(lueVar.x);
                        sb.append("B (ratio ");
                        sb.append(lueVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(lueVar.w / lueVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        de9.r(lueVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        mk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (lueVar.c == 2) {
                    lueVar.x();
                    break;
                }
                break;
            case 3:
                lueVar.v();
                rx1 rx1Var = lueVar.b.a.H3;
                if (rx1Var != null) {
                    rx1Var.presentFragment(new z7b());
                    break;
                }
                break;
            default:
                boolean z = lueVar.c == 4;
                lueVar.k("field send preview", false);
                bue bueVar = lueVar.R;
                if (bueVar != null) {
                    an.i3(new lse(lueVar, bueVar, (byte) 3), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
