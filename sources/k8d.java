// default package

import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ k8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                s8dVar.h(true);
                break;
            case 1:
                if (s8dVar.c == 2) {
                    if (s8dVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(s8dVar.y);
                        sb.append(" in=");
                        sb.append(s8dVar.w);
                        sb.append("B out=");
                        sb.append(s8dVar.x);
                        sb.append("B (ratio ");
                        sb.append(s8dVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(s8dVar.w / s8dVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        le9.s(s8dVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        pj4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (s8dVar.c == 2) {
                    s8dVar.x();
                    break;
                }
                break;
            case 3:
                s8dVar.v();
                zw1 zw1Var = s8dVar.b.a.H3;
                if (zw1Var != null) {
                    zw1Var.presentFragment(new k6b());
                    break;
                }
                break;
            default:
                boolean z = s8dVar.c == 4;
                s8dVar.j("field send preview", false);
                j8d j8dVar = s8dVar.R;
                if (j8dVar != null) {
                    cm.g3(new gyc(s8dVar, j8dVar, (byte) 23), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
