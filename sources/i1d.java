// default package

import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q1d b;

    public /* synthetic */ i1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                q1dVar.k(true);
                break;
            case 1:
                if (q1dVar.c == 2) {
                    if (q1dVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(q1dVar.y);
                        sb.append(" in=");
                        sb.append(q1dVar.w);
                        sb.append("B out=");
                        sb.append(q1dVar.x);
                        sb.append("B (ratio ");
                        sb.append(q1dVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(q1dVar.w / q1dVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        nu9.s(q1dVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        zf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (q1dVar.c == 2) {
                    q1dVar.x();
                    break;
                }
                break;
            case 3:
                q1dVar.v();
                zv1 zv1Var = q1dVar.b.a.E3;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new m0b());
                    break;
                }
                break;
            default:
                boolean z = q1dVar.c == 4;
                q1dVar.l("field send preview", false);
                h1d h1dVar = q1dVar.O;
                if (h1dVar != null) {
                    bm.h3(new dtc(q1dVar, h1dVar, (byte) 18), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
