// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rse implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xse b;

    public /* synthetic */ rse(xse xseVar, byte b) {
        this.a = b;
        this.b = xseVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xse xseVar = this.b;
        switch (b) {
            case 0:
                if (xseVar.c == 3) {
                    if (xseVar.b.c()) {
                        an.i3(this, 300L);
                        break;
                    } else {
                        xseVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = xseVar.c0;
                if (xseVar.c == 4) {
                    if (xseVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - xseVar.W) > 5.0E-4f || Math.abs(f2 - xseVar.X) > 5.0E-4f || z != xseVar.a0) {
                            if (z && !xseVar.a0) {
                                xseVar.Y = xseVar.W;
                                xseVar.Z = xseVar.X;
                            }
                            if (z != xseVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(xseVar.V);
                                sb.append(" frozen=");
                                sb.append(xseVar.m0 != null);
                                lk4.b(sb.toString());
                            }
                            xseVar.W = f;
                            xseVar.X = f2;
                            xseVar.a0 = z;
                            xseVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : xseVar.d(xseVar.a(), xseVar.W, xseVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = uwb.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(xseVar.a().size());
                                l.append(" words cut, text ");
                                l.append(xseVar.n.length());
                                l.append(" chars");
                                lk4.b(l.toString());
                            }
                        }
                    }
                    an.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (xseVar.c != 0) {
                    xseVar.v();
                    if (xseVar.c != 0) {
                        an.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
