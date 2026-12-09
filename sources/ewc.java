// default package

import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ewc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;

    public /* synthetic */ ewc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                if (mwcVar.c == 2) {
                    if (mwcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(mwcVar.y);
                        sb.append(" in=");
                        sb.append(mwcVar.w);
                        sb.append("B out=");
                        sb.append(mwcVar.x);
                        sb.append("B (ratio ");
                        sb.append(mwcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(mwcVar.w / mwcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        byte b3 = mwcVar.F;
                        op9.s(b3 == 1 ? "MediaController" : b3 == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        mf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (mwcVar.c == 2) {
                    mwcVar.u();
                    break;
                }
                break;
            case 2:
                mwcVar.t();
                kw1 kw1Var = mwcVar.b.a.E3;
                if (kw1Var != null) {
                    kw1Var.presentFragment(new fxa());
                    break;
                }
                break;
            default:
                boolean z = mwcVar.c == 4;
                mwcVar.k("field send preview", false);
                dwc dwcVar = mwcVar.L;
                if (dwcVar != null) {
                    bm.g3(new gwc(mwcVar, dwcVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
