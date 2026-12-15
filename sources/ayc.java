// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ayc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ ayc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                if (fycVar.c == 3) {
                    if (fycVar.b.c()) {
                        bm.g3(this, 300L);
                        break;
                    } else {
                        fycVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = fycVar.Z;
                if (fycVar.c == 4) {
                    if (fycVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - fycVar.T) > 5.0E-4f || Math.abs(f2 - fycVar.U) > 5.0E-4f || z != fycVar.X) {
                            if (z && !fycVar.X) {
                                fycVar.V = fycVar.T;
                                fycVar.W = fycVar.U;
                            }
                            if (z != fycVar.X) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(fycVar.S);
                                sb.append(" frozen=");
                                sb.append(fycVar.j0 != null);
                                bg4.b(sb.toString());
                            }
                            fycVar.T = f;
                            fycVar.U = f2;
                            fycVar.X = z;
                            fycVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : fycVar.g(fycVar.b(), fycVar.T, fycVar.U)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ps9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(fycVar.b().size());
                                l.append(" words cut, text ");
                                l.append(fycVar.n.length());
                                l.append(" chars");
                                bg4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (fycVar.c != 0) {
                    fycVar.v();
                    if (fycVar.c != 0) {
                        bm.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
