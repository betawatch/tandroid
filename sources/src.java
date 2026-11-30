// default package

import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class src implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrc b;

    public /* synthetic */ src(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                if (wrcVar.c == 3) {
                    if (wrcVar.b.c()) {
                        hl.e3(this, 300L);
                        break;
                    } else {
                        wrcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = wrcVar.W;
                if (wrcVar.c == 4) {
                    if (wrcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - wrcVar.Q) > 5.0E-4f || Math.abs(f2 - wrcVar.R) > 5.0E-4f || z != wrcVar.U) {
                            if (z && !wrcVar.U) {
                                wrcVar.S = wrcVar.Q;
                                wrcVar.T = wrcVar.R;
                            }
                            if (z != wrcVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(wrcVar.P);
                                sb.append(" frozen=");
                                sb.append(wrcVar.g0 != null);
                                Log.d("VoiceLive", sb.toString());
                            }
                            wrcVar.Q = f;
                            wrcVar.R = f2;
                            wrcVar.U = z;
                            wrcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : wrcVar.j(wrcVar.b(), wrcVar.Q, wrcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = jl9.l(i, "field: trim applied, ", " of ");
                                l.append(wrcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(wrcVar.n.length());
                                l.append(" chars");
                                Log.d("VoiceLive", l.toString());
                            }
                        }
                    }
                    hl.e3(this, 50L);
                    break;
                }
                break;
            default:
                if (wrcVar.c != 0) {
                    wrcVar.u();
                    if (wrcVar.c != 0) {
                        hl.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
