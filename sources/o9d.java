// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class o9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;

    public /* synthetic */ o9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                if (u9dVar.c == 3) {
                    if (u9dVar.b.c()) {
                        cn.h3(this, 300L);
                        break;
                    } else {
                        u9dVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = u9dVar.c0;
                if (u9dVar.c == 4) {
                    if (u9dVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - u9dVar.W) > 5.0E-4f || Math.abs(f2 - u9dVar.X) > 5.0E-4f || z != u9dVar.a0) {
                            if (z && !u9dVar.a0) {
                                u9dVar.Y = u9dVar.W;
                                u9dVar.Z = u9dVar.X;
                            }
                            if (z != u9dVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(u9dVar.V);
                                sb.append(" frozen=");
                                sb.append(u9dVar.m0 != null);
                                rk4.b(sb.toString());
                            }
                            u9dVar.W = f;
                            u9dVar.X = f2;
                            u9dVar.a0 = z;
                            u9dVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : u9dVar.d(u9dVar.a(), u9dVar.W, u9dVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = bxb.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(u9dVar.a().size());
                                l.append(" words cut, text ");
                                l.append(u9dVar.n.length());
                                l.append(" chars");
                                rk4.b(l.toString());
                            }
                        }
                    }
                    cn.h3(this, 50L);
                    break;
                }
                break;
            default:
                if (u9dVar.c != 0) {
                    u9dVar.v();
                    if (u9dVar.c != 0) {
                        cn.h3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
