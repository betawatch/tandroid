// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwf b;

    public /* synthetic */ pwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                if (vwfVar.c == 3) {
                    if (vwfVar.b.c()) {
                        pm.i3(this, 300L);
                        break;
                    } else {
                        vwfVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = vwfVar.c0;
                if (vwfVar.c == 4) {
                    if (vwfVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - vwfVar.W) > 5.0E-4f || Math.abs(f2 - vwfVar.X) > 5.0E-4f || z != vwfVar.a0) {
                            if (z && !vwfVar.a0) {
                                vwfVar.Y = vwfVar.W;
                                vwfVar.Z = vwfVar.X;
                            }
                            if (z != vwfVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(vwfVar.V);
                                sb.append(" frozen=");
                                sb.append(vwfVar.m0 != null);
                                qe4.b(sb.toString());
                            }
                            vwfVar.W = f;
                            vwfVar.X = f2;
                            vwfVar.a0 = z;
                            vwfVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : vwfVar.e(vwfVar.a(), vwfVar.W, vwfVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder n = loa.n(i, "VoiceLive: field: trim applied, ", " of ");
                                n.append(vwfVar.a().size());
                                n.append(" words cut, text ");
                                n.append(vwfVar.n.length());
                                n.append(" chars");
                                qe4.b(n.toString());
                            }
                        }
                    }
                    pm.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (vwfVar.c != 0) {
                    vwfVar.v();
                    if (vwfVar.c != 0) {
                        pm.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
