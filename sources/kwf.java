// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class kwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twf b;

    public /* synthetic */ kwf(twf twfVar, byte b) {
        this.a = b;
        this.b = twfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        twf twfVar = this.b;
        switch (b) {
            case 0:
                twfVar.f(true);
                break;
            case 1:
                if (twfVar.c == 2) {
                    if (twfVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(twfVar.y);
                        sb.append(" in=");
                        sb.append(twfVar.w);
                        sb.append("B out=");
                        sb.append(twfVar.x);
                        sb.append("B (ratio ");
                        sb.append(twfVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(twfVar.w / twfVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        s98.q(twfVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        xc4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (twfVar.c == 2) {
                    twfVar.y();
                    break;
                }
                break;
            case 3:
                twfVar.w();
                ku1 ku1Var = twfVar.b.a.H3;
                if (ku1Var != null) {
                    ku1Var.presentFragment(new ena());
                    break;
                }
                break;
            default:
                boolean z = twfVar.c == 4;
                twfVar.i("field send preview", false);
                jwf jwfVar = twfVar.R;
                if (jwfVar != null) {
                    pm.i3(new nsf(twfVar, jwfVar, (byte) 7), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
