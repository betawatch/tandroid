// default package

import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nse implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xse b;

    public /* synthetic */ nse(xse xseVar, byte b) {
        this.a = b;
        this.b = xseVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        xse xseVar = this.b;
        switch (b) {
            case 0:
                xseVar.h(true);
                break;
            case 1:
                if (xseVar.c == 2) {
                    if (xseVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(xseVar.y);
                        sb.append(" in=");
                        sb.append(xseVar.w);
                        sb.append("B out=");
                        sb.append(xseVar.x);
                        sb.append("B (ratio ");
                        sb.append(xseVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(xseVar.w / xseVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        dd9.r(xseVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        lk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (xseVar.c == 2) {
                    xseVar.x();
                    break;
                }
                break;
            case 3:
                xseVar.v();
                qx1 qx1Var = xseVar.b.a.H3;
                if (qx1Var != null) {
                    qx1Var.presentFragment(new a7b());
                    break;
                }
                break;
            default:
                boolean z = xseVar.c == 4;
                xseVar.k("field send preview", false);
                mse mseVar = xseVar.R;
                if (mseVar != null) {
                    an.i3(new pse(xseVar, mseVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
