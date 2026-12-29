// default package

import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class jof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sof b;

    public /* synthetic */ jof(sof sofVar, byte b) {
        this.a = b;
        this.b = sofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sof sofVar = this.b;
        switch (b) {
            case 0:
                sofVar.e(true);
                break;
            case 1:
                if (sofVar.c == 2) {
                    if (sofVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(sofVar.y);
                        sb.append(" in=");
                        sb.append(sofVar.w);
                        sb.append("B out=");
                        sb.append(sofVar.x);
                        sb.append("B (ratio ");
                        sb.append(sofVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(sofVar.w / sofVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        y69.r(sofVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        ug4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (sofVar.c == 2) {
                    sofVar.v();
                    break;
                }
                break;
            case 3:
                sofVar.t();
                yv1 yv1Var = sofVar.b.a.H3;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new sya());
                    break;
                }
                break;
            default:
                boolean z = sofVar.c == 4;
                sofVar.f("field send preview", false);
                iof iofVar = sofVar.R;
                if (iofVar != null) {
                    nm.i3(new lkf(sofVar, iofVar, (byte) 7), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
