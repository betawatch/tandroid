// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jf2 extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ vf2 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf2(vf2 vf2Var) {
        super(null);
        this.R1 = vf2Var;
    }

    @Override // org.telegram.messenger.ImageReceiver, xn
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                vf2 vf2Var = this.R1;
                if (vf2Var.F9 || vf2Var.f7 || vf2Var.o2() || vf2Var.n2()) {
                    vf2Var.invalidate();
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
        ix8 ix8Var;
        switch (this.Q1) {
            case 1:
                super.r0(iArr);
                vf2 vf2Var = this.R1;
                int[] iArr2 = vf2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = an.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                bg2 bg2Var = vf2Var.A2;
                if (bg2Var != null && (ix8Var = bg2Var.m) != null) {
                    ix8Var.b.r0(iArr2);
                    break;
                }
                break;
            default:
                super.r0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf2(vf2 vf2Var, vf2 vf2Var2) {
        super(vf2Var2);
        this.R1 = vf2Var;
    }
}
