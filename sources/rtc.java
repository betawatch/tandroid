// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class rtc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vtc b;

    public /* synthetic */ rtc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                if (vtcVar.c == 3) {
                    if (vtcVar.b.c()) {
                        ol.e3(this, 300L);
                        break;
                    } else {
                        vtcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = vtcVar.W;
                if (vtcVar.c == 4) {
                    if (vtcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - vtcVar.Q) > 5.0E-4f || Math.abs(f2 - vtcVar.R) > 5.0E-4f || z != vtcVar.U) {
                            if (z && !vtcVar.U) {
                                vtcVar.S = vtcVar.Q;
                                vtcVar.T = vtcVar.R;
                            }
                            if (z != vtcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(vtcVar.P);
                                sb.append(" frozen=");
                                sb.append(vtcVar.g0 != null);
                                ue4.b(sb.toString());
                            }
                            vtcVar.Q = f;
                            vtcVar.R = f2;
                            vtcVar.U = z;
                            vtcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : vtcVar.j(vtcVar.b(), vtcVar.Q, vtcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = cn9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(vtcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(vtcVar.n.length());
                                m.append(" chars");
                                ue4.b(m.toString());
                            }
                        }
                    }
                    ol.e3(this, 50L);
                    break;
                }
                break;
            default:
                if (vtcVar.c != 0) {
                    vtcVar.t();
                    if (vtcVar.c != 0) {
                        ol.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
