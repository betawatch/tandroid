// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bb2 extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ nb2 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb2(nb2 nb2Var) {
        super(null);
        this.R1 = nb2Var;
    }

    @Override // org.telegram.messenger.ImageReceiver, mn
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                nb2 nb2Var = this.R1;
                if (nb2Var.S9 || nb2Var.f7 || nb2Var.q2() || nb2Var.p2()) {
                    nb2Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void q0(int[] iArr) {
        ak8 ak8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                nb2 nb2Var = this.R1;
                int[] iArr2 = nb2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = pm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                sb2 sb2Var = nb2Var.A2;
                if (sb2Var != null && (ak8Var = sb2Var.m) != null) {
                    ak8Var.b.q0(iArr2);
                    break;
                }
                break;
            default:
                super.q0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb2(nb2 nb2Var, nb2 nb2Var2) {
        super(nb2Var2);
        this.R1 = nb2Var;
    }
}
