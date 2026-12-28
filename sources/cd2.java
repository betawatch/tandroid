// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cd2 extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ od2 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd2(od2 od2Var) {
        super(null);
        this.R1 = od2Var;
    }

    @Override // org.telegram.messenger.ImageReceiver, kn
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                od2 od2Var = this.R1;
                if (od2Var.F9 || od2Var.f7 || od2Var.o2() || od2Var.n2()) {
                    od2Var.invalidate();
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
        yp8 yp8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                od2 od2Var = this.R1;
                int[] iArr2 = od2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = nm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                ud2 ud2Var = od2Var.A2;
                if (ud2Var != null && (yp8Var = ud2Var.m) != null) {
                    yp8Var.b.q0(iArr2);
                    break;
                }
                break;
            default:
                super.q0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd2(od2 od2Var, od2 od2Var2) {
        super(od2Var2);
        this.R1 = od2Var;
    }
}
