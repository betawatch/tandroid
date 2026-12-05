// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvc b;

    public /* synthetic */ hvc(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lvc lvcVar = this.b;
        switch (b) {
            case 0:
                if (lvcVar.c == 3) {
                    if (lvcVar.b.c()) {
                        pl.f3(this, 300L);
                        break;
                    } else {
                        lvcVar.i("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = lvcVar.W;
                if (lvcVar.c == 4) {
                    if (lvcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - lvcVar.Q) > 5.0E-4f || Math.abs(f2 - lvcVar.R) > 5.0E-4f || z != lvcVar.U) {
                            if (z && !lvcVar.U) {
                                lvcVar.S = lvcVar.Q;
                                lvcVar.T = lvcVar.R;
                            }
                            if (z != lvcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(lvcVar.P);
                                sb.append(" frozen=");
                                sb.append(lvcVar.g0 != null);
                                ef4.b(sb.toString());
                            }
                            lvcVar.Q = f;
                            lvcVar.R = f2;
                            lvcVar.U = z;
                            lvcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : lvcVar.g(lvcVar.b(), lvcVar.Q, lvcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = io9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(lvcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(lvcVar.n.length());
                                l.append(" chars");
                                ef4.b(l.toString());
                            }
                        }
                    }
                    pl.f3(this, 50L);
                    break;
                }
                break;
            default:
                if (lvcVar.c != 0) {
                    lvcVar.t();
                    if (lvcVar.c != 0) {
                        pl.f3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
