// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class skf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykf b;

    public /* synthetic */ skf(ykf ykfVar, byte b) {
        this.a = b;
        this.b = ykfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ykf ykfVar = this.b;
        switch (b) {
            case 0:
                if (ykfVar.c == 3) {
                    if (ykfVar.b.c()) {
                        nm.i3(this, 300L);
                        break;
                    } else {
                        ykfVar.f("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = ykfVar.c0;
                if (ykfVar.c == 4) {
                    if (ykfVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - ykfVar.W) > 5.0E-4f || Math.abs(f2 - ykfVar.X) > 5.0E-4f || z != ykfVar.a0) {
                            if (z && !ykfVar.a0) {
                                ykfVar.Y = ykfVar.W;
                                ykfVar.Z = ykfVar.X;
                            }
                            if (z != ykfVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(ykfVar.V);
                                sb.append(" frozen=");
                                sb.append(ykfVar.m0 != null);
                                tg4.b(sb.toString());
                            }
                            ykfVar.W = f;
                            ykfVar.X = f2;
                            ykfVar.a0 = z;
                            ykfVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : ykfVar.d(ykfVar.a(), ykfVar.W, ykfVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = emb.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(ykfVar.a().size());
                                m.append(" words cut, text ");
                                m.append(ykfVar.n.length());
                                m.append(" chars");
                                tg4.b(m.toString());
                            }
                        }
                    }
                    nm.i3(this, 50L);
                    break;
                }
                break;
            default:
                if (ykfVar.c != 0) {
                    ykfVar.t();
                    if (ykfVar.c != 0) {
                        nm.i3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
