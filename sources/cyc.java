// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class cyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyc b;

    public /* synthetic */ cyc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                if (hycVar.c == 3) {
                    if (hycVar.b.c()) {
                        bm.g3(this, 300L);
                        break;
                    } else {
                        hycVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = hycVar.Z;
                if (hycVar.c == 4) {
                    if (hycVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - hycVar.T) > 5.0E-4f || Math.abs(f2 - hycVar.U) > 5.0E-4f || z != hycVar.X) {
                            if (z && !hycVar.X) {
                                hycVar.V = hycVar.T;
                                hycVar.W = hycVar.U;
                            }
                            if (z != hycVar.X) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(hycVar.S);
                                sb.append(" frozen=");
                                sb.append(hycVar.j0 != null);
                                cg4.b(sb.toString());
                            }
                            hycVar.T = f;
                            hycVar.U = f2;
                            hycVar.X = z;
                            hycVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : hycVar.g(hycVar.b(), hycVar.T, hycVar.U)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = qs9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(hycVar.b().size());
                                l.append(" words cut, text ");
                                l.append(hycVar.n.length());
                                l.append(" chars");
                                cg4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (hycVar.c != 0) {
                    hycVar.v();
                    if (hycVar.c != 0) {
                        bm.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
