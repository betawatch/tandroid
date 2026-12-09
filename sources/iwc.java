// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class iwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;

    public /* synthetic */ iwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                if (mwcVar.c == 3) {
                    if (mwcVar.b.c()) {
                        bm.g3(this, 300L);
                        break;
                    } else {
                        mwcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = mwcVar.W;
                if (mwcVar.c == 4) {
                    if (mwcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - mwcVar.Q) > 5.0E-4f || Math.abs(f2 - mwcVar.R) > 5.0E-4f || z != mwcVar.U) {
                            if (z && !mwcVar.U) {
                                mwcVar.S = mwcVar.Q;
                                mwcVar.T = mwcVar.R;
                            }
                            if (z != mwcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(mwcVar.P);
                                sb.append(" frozen=");
                                sb.append(mwcVar.g0 != null);
                                mf4.b(sb.toString());
                            }
                            mwcVar.Q = f;
                            mwcVar.R = f2;
                            mwcVar.U = z;
                            mwcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : mwcVar.h(mwcVar.b(), mwcVar.Q, mwcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = op9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(mwcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(mwcVar.n.length());
                                m.append(" chars");
                                mf4.b(m.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (mwcVar.c != 0) {
                    mwcVar.t();
                    if (mwcVar.c != 0) {
                        bm.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
