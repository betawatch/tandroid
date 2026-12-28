// default package

import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class okf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykf b;

    public /* synthetic */ okf(ykf ykfVar, byte b) {
        this.a = b;
        this.b = ykfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ykf ykfVar = this.b;
        switch (b) {
            case 0:
                ykfVar.e(true);
                break;
            case 1:
                if (ykfVar.c == 2) {
                    if (ykfVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(ykfVar.y);
                        sb.append(" in=");
                        sb.append(ykfVar.w);
                        sb.append("B out=");
                        sb.append(ykfVar.x);
                        sb.append("B (ratio ");
                        sb.append(ykfVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(ykfVar.w / ykfVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        g59.r(ykfVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        tg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (ykfVar.c == 2) {
                    ykfVar.v();
                    break;
                }
                break;
            case 3:
                ykfVar.t();
                yv1 yv1Var = ykfVar.b.a.H3;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new xwa());
                    break;
                }
                break;
            default:
                boolean z = ykfVar.c == 4;
                ykfVar.f("field send preview", false);
                nkf nkfVar = ykfVar.R;
                if (nkfVar != null) {
                    nm.i3(new qkf(ykfVar, nkfVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
