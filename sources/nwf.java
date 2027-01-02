// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twf b;

    public /* synthetic */ nwf(twf twfVar, byte b) {
        this.a = b;
        this.b = twfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        twf twfVar = this.b;
        switch (b) {
            case 0:
                if (twfVar.c == 3) {
                    if (twfVar.b.c()) {
                        pm.i3(this, 300L);
                        break;
                    } else {
                        twfVar.i("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = twfVar.c0;
                if (twfVar.c == 4) {
                    if (twfVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - twfVar.W) > 5.0E-4f || Math.abs(f2 - twfVar.X) > 5.0E-4f || z != twfVar.a0) {
                            if (z && !twfVar.a0) {
                                twfVar.Y = twfVar.W;
                                twfVar.Z = twfVar.X;
                            }
                            if (z != twfVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(twfVar.V);
                                sb.append(" frozen=");
                                sb.append(twfVar.m0 != null);
                                xc4.b(sb.toString());
                            }
                            twfVar.W = f;
                            twfVar.X = f2;
                            twfVar.a0 = z;
                            twfVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : twfVar.e(twfVar.a(), twfVar.W, twfVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = dja.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(twfVar.a().size());
                                m.append(" words cut, text ");
                                m.append(twfVar.n.length());
                                m.append(" chars");
                                xc4.b(m.toString());
                            }
                        }
                    }
                    pm.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (twfVar.c != 0) {
                    twfVar.w();
                    if (twfVar.c != 0) {
                        pm.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
