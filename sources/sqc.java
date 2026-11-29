// default package

import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class sqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqc b;

    public /* synthetic */ sqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                if (wqcVar.c == 3) {
                    if (wqcVar.b.c()) {
                        hm.d3(this, 300L);
                        break;
                    } else {
                        wqcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = wqcVar.W;
                if (wqcVar.c == 4) {
                    if (wqcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - wqcVar.Q) > 5.0E-4f || Math.abs(f2 - wqcVar.R) > 5.0E-4f || z != wqcVar.U) {
                            if (z && !wqcVar.U) {
                                wqcVar.S = wqcVar.Q;
                                wqcVar.T = wqcVar.R;
                            }
                            if (z != wqcVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(wqcVar.P);
                                sb.append(" frozen=");
                                sb.append(wqcVar.g0 != null);
                                Log.d("VoiceLive", sb.toString());
                            }
                            wqcVar.Q = f;
                            wqcVar.R = f2;
                            wqcVar.U = z;
                            wqcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : wqcVar.j(wqcVar.b(), wqcVar.Q, wqcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = mk9.m(i, "field: trim applied, ", " of ");
                                m.append(wqcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(wqcVar.n.length());
                                m.append(" chars");
                                Log.d("VoiceLive", m.toString());
                            }
                        }
                    }
                    hm.d3(this, 50L);
                    break;
                }
                break;
            default:
                if (wqcVar.c != 0) {
                    wqcVar.u();
                    if (wqcVar.c != 0) {
                        hm.d3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
