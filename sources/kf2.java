// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kf2 extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ wf2 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf2(wf2 wf2Var) {
        super(null);
        this.R1 = wf2Var;
    }

    @Override // org.telegram.messenger.ImageReceiver, xn
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                wf2 wf2Var = this.R1;
                if (wf2Var.F9 || wf2Var.f7 || wf2Var.o2() || wf2Var.n2()) {
                    wf2Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void r0(int[] iArr) {
        iy8 iy8Var;
        switch (this.Q1) {
            case 1:
                super.r0(iArr);
                wf2 wf2Var = this.R1;
                int[] iArr2 = wf2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = an.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                cg2 cg2Var = wf2Var.A2;
                if (cg2Var != null && (iy8Var = cg2Var.m) != null) {
                    iy8Var.b.r0(iArr2);
                    break;
                }
                break;
            default:
                super.r0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf2(wf2 wf2Var, wf2 wf2Var2) {
        super(wf2Var2);
        this.R1 = wf2Var;
    }
}
