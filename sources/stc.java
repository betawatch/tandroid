// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class stc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtc b;

    public /* synthetic */ stc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                if (wtcVar.c == 3) {
                    if (wtcVar.b.c()) {
                        ol.e3(this, 300L);
                        break;
                    } else {
                        wtcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = wtcVar.W;
                if (wtcVar.c == 4) {
                    if (wtcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - wtcVar.Q) > 5.0E-4f || Math.abs(f2 - wtcVar.R) > 5.0E-4f || z != wtcVar.U) {
                            if (z && !wtcVar.U) {
                                wtcVar.S = wtcVar.Q;
                                wtcVar.T = wtcVar.R;
                            }
                            if (z != wtcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(wtcVar.P);
                                sb.append(" frozen=");
                                sb.append(wtcVar.g0 != null);
                                ve4.b(sb.toString());
                            }
                            wtcVar.Q = f;
                            wtcVar.R = f2;
                            wtcVar.U = z;
                            wtcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : wtcVar.j(wtcVar.b(), wtcVar.Q, wtcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = dn9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(wtcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(wtcVar.n.length());
                                m.append(" chars");
                                ve4.b(m.toString());
                            }
                        }
                    }
                    ol.e3(this, 50L);
                    break;
                }
                break;
            default:
                if (wtcVar.c != 0) {
                    wtcVar.t();
                    if (wtcVar.c != 0) {
                        ol.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
