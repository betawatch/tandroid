// default package

import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class iqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ iqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                if (mqcVar.c == 3) {
                    if (mqcVar.b.c()) {
                        gl.e3(this, 300L);
                        break;
                    } else {
                        mqcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = mqcVar.W;
                if (mqcVar.c == 4) {
                    if (mqcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - mqcVar.Q) > 5.0E-4f || Math.abs(f2 - mqcVar.R) > 5.0E-4f || z != mqcVar.U) {
                            if (z && !mqcVar.U) {
                                mqcVar.S = mqcVar.Q;
                                mqcVar.T = mqcVar.R;
                            }
                            if (z != mqcVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(mqcVar.P);
                                sb.append(" frozen=");
                                sb.append(mqcVar.g0 != null);
                                Log.d("VoiceLive", sb.toString());
                            }
                            mqcVar.Q = f;
                            mqcVar.R = f2;
                            mqcVar.U = z;
                            mqcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : mqcVar.j(mqcVar.b(), mqcVar.Q, mqcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = ck9.m(i, "field: trim applied, ", " of ");
                                m.append(mqcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(mqcVar.n.length());
                                m.append(" chars");
                                Log.d("VoiceLive", m.toString());
                            }
                        }
                    }
                    gl.e3(this, 50L);
                    break;
                }
                break;
            default:
                if (mqcVar.c != 0) {
                    mqcVar.u();
                    if (mqcVar.c != 0) {
                        gl.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
