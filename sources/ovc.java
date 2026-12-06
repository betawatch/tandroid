// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ovc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svc b;

    public /* synthetic */ ovc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                if (svcVar.c == 3) {
                    if (svcVar.b.c()) {
                        ul.f3(this, 300L);
                        break;
                    } else {
                        svcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = svcVar.W;
                if (svcVar.c == 4) {
                    if (svcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - svcVar.Q) > 5.0E-4f || Math.abs(f2 - svcVar.R) > 5.0E-4f || z != svcVar.U) {
                            if (z && !svcVar.U) {
                                svcVar.S = svcVar.Q;
                                svcVar.T = svcVar.R;
                            }
                            if (z != svcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(svcVar.P);
                                sb.append(" frozen=");
                                sb.append(svcVar.g0 != null);
                                if4.b(sb.toString());
                            }
                            svcVar.Q = f;
                            svcVar.R = f2;
                            svcVar.U = z;
                            svcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : svcVar.j(svcVar.b(), svcVar.Q, svcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = to9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(svcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(svcVar.n.length());
                                m.append(" chars");
                                if4.b(m.toString());
                            }
                        }
                    }
                    ul.f3(this, 50L);
                    break;
                }
                break;
            default:
                if (svcVar.c != 0) {
                    svcVar.t();
                    if (svcVar.c != 0) {
                        ul.f3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
