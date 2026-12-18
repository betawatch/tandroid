// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class n8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ n8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                if (s8dVar.c == 3) {
                    if (s8dVar.b.c()) {
                        cm.g3(this, 300L);
                        break;
                    } else {
                        s8dVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = s8dVar.c0;
                if (s8dVar.c == 4) {
                    if (s8dVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - s8dVar.W) > 5.0E-4f || Math.abs(f2 - s8dVar.X) > 5.0E-4f || z != s8dVar.a0) {
                            if (z && !s8dVar.a0) {
                                s8dVar.Y = s8dVar.W;
                                s8dVar.Z = s8dVar.X;
                            }
                            if (z != s8dVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(s8dVar.V);
                                sb.append(" frozen=");
                                sb.append(s8dVar.m0 != null);
                                pj4.b(sb.toString());
                            }
                            s8dVar.W = f;
                            s8dVar.X = f2;
                            s8dVar.a0 = z;
                            s8dVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : s8dVar.d(s8dVar.a(), s8dVar.W, s8dVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = le9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(s8dVar.a().size());
                                m.append(" words cut, text ");
                                m.append(s8dVar.n.length());
                                m.append(" chars");
                                pj4.b(m.toString());
                            }
                        }
                    }
                    cm.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (s8dVar.c != 0) {
                    s8dVar.v();
                    if (s8dVar.c != 0) {
                        cm.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
