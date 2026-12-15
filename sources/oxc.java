// default package

import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wxc b;

    public /* synthetic */ oxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                if (wxcVar.c == 2) {
                    if (wxcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(wxcVar.y);
                        sb.append(" in=");
                        sb.append(wxcVar.w);
                        sb.append("B out=");
                        sb.append(wxcVar.x);
                        sb.append("B (ratio ");
                        sb.append(wxcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(wxcVar.w / wxcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        ms9.r(wxcVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        zf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (wxcVar.c == 2) {
                    wxcVar.v();
                    break;
                }
                break;
            case 2:
                wxcVar.t();
                gw1 gw1Var = wxcVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new iya());
                    break;
                }
                break;
            default:
                boolean z = wxcVar.c == 4;
                wxcVar.k("field send preview", false);
                nxc nxcVar = wxcVar.L;
                if (nxcVar != null) {
                    bm.g3(new qxc(wxcVar, nxcVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
