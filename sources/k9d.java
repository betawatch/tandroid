// default package

import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class k9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;

    public /* synthetic */ k9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                u9dVar.h(true);
                break;
            case 1:
                if (u9dVar.c == 2) {
                    if (u9dVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(u9dVar.y);
                        sb.append(" in=");
                        sb.append(u9dVar.w);
                        sb.append("B out=");
                        sb.append(u9dVar.x);
                        sb.append("B (ratio ");
                        sb.append(u9dVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(u9dVar.w / u9dVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        hd9.r(u9dVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        rk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (u9dVar.c == 2) {
                    u9dVar.x();
                    break;
                }
                break;
            case 3:
                u9dVar.v();
                wx1 wx1Var = u9dVar.b.a.H3;
                if (wx1Var != null) {
                    wx1Var.presentFragment(new h7b());
                    break;
                }
                break;
            default:
                boolean z = u9dVar.c == 4;
                u9dVar.j("field send preview", false);
                j9d j9dVar = u9dVar.R;
                if (j9dVar != null) {
                    cn.h3(new l9d(u9dVar, j9dVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
