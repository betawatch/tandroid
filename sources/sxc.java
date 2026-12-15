// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class sxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wxc b;

    public /* synthetic */ sxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                if (wxcVar.c == 3) {
                    if (wxcVar.b.c()) {
                        bm.g3(this, 300L);
                        break;
                    } else {
                        wxcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = wxcVar.W;
                if (wxcVar.c == 4) {
                    if (wxcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - wxcVar.Q) > 5.0E-4f || Math.abs(f2 - wxcVar.R) > 5.0E-4f || z != wxcVar.U) {
                            if (z && !wxcVar.U) {
                                wxcVar.S = wxcVar.Q;
                                wxcVar.T = wxcVar.R;
                            }
                            if (z != wxcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(wxcVar.P);
                                sb.append(" frozen=");
                                sb.append(wxcVar.g0 != null);
                                zf4.b(sb.toString());
                            }
                            wxcVar.Q = f;
                            wxcVar.R = f2;
                            wxcVar.U = z;
                            wxcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : wxcVar.h(wxcVar.b(), wxcVar.Q, wxcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ms9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(wxcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(wxcVar.n.length());
                                l.append(" chars");
                                zf4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (wxcVar.c != 0) {
                    wxcVar.t();
                    if (wxcVar.c != 0) {
                        bm.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
