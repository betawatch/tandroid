// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lue b;

    public /* synthetic */ fue(lue lueVar, byte b) {
        this.a = b;
        this.b = lueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lue lueVar = this.b;
        switch (b) {
            case 0:
                if (lueVar.c == 3) {
                    if (lueVar.b.c()) {
                        an.i3(this, 300L);
                        break;
                    } else {
                        lueVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = lueVar.c0;
                if (lueVar.c == 4) {
                    if (lueVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - lueVar.W) > 5.0E-4f || Math.abs(f2 - lueVar.X) > 5.0E-4f || z != lueVar.a0) {
                            if (z && !lueVar.a0) {
                                lueVar.Y = lueVar.W;
                                lueVar.Z = lueVar.X;
                            }
                            if (z != lueVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(lueVar.V);
                                sb.append(" frozen=");
                                sb.append(lueVar.m0 != null);
                                mk4.b(sb.toString());
                            }
                            lueVar.W = f;
                            lueVar.X = f2;
                            lueVar.a0 = z;
                            lueVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : lueVar.d(lueVar.a(), lueVar.W, lueVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ayb.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(lueVar.a().size());
                                l.append(" words cut, text ");
                                l.append(lueVar.n.length());
                                l.append(" chars");
                                mk4.b(l.toString());
                            }
                        }
                    }
                    an.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (lueVar.c != 0) {
                    lueVar.v();
                    if (lueVar.c != 0) {
                        an.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
