// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class mof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sof b;

    public /* synthetic */ mof(sof sofVar, byte b) {
        this.a = b;
        this.b = sofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sof sofVar = this.b;
        switch (b) {
            case 0:
                if (sofVar.c == 3) {
                    if (sofVar.b.c()) {
                        nm.i3(this, 300L);
                        break;
                    } else {
                        sofVar.f("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = sofVar.c0;
                if (sofVar.c == 4) {
                    if (sofVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - sofVar.W) > 5.0E-4f || Math.abs(f2 - sofVar.X) > 5.0E-4f || z != sofVar.a0) {
                            if (z && !sofVar.a0) {
                                sofVar.Y = sofVar.W;
                                sofVar.Z = sofVar.X;
                            }
                            if (z != sofVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(sofVar.V);
                                sb.append(" frozen=");
                                sb.append(sofVar.m0 != null);
                                ug4.b(sb.toString());
                            }
                            sofVar.W = f;
                            sofVar.X = f2;
                            sofVar.a0 = z;
                            sofVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : sofVar.d(sofVar.a(), sofVar.W, sofVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = mob.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(sofVar.a().size());
                                m.append(" words cut, text ");
                                m.append(sofVar.n.length());
                                m.append(" chars");
                                ug4.b(m.toString());
                            }
                        }
                    }
                    nm.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (sofVar.c != 0) {
                    sofVar.t();
                    if (sofVar.c != 0) {
                        nm.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
