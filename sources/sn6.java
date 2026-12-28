// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sn6 extends ql6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ fva f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn6(un6 un6Var, Context context, byte b) {
        super(un6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = un6Var;
                super(un6Var.y0, context);
                break;
            default:
                this.f = un6Var;
                break;
        }
    }

    @Override // ql6
    public final boolean a() {
        byte b = this.e;
        fva fvaVar = this.f;
        switch (b) {
            case 0:
                return ((un6) fvaVar).o0;
            case 1:
                return ((un6) fvaVar).o0;
            default:
                return ((qm6) fvaVar).Q;
        }
    }

    @Override // ql6
    public final boolean b() {
        byte b = this.e;
        fva fvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    un6 un6Var = (un6) fvaVar;
                    if (un6Var.e0 <= 0 || un6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                un6 un6Var2 = (un6) fvaVar;
                if (isClickable() && getVisibility() == 0 && !un6Var2.j0) {
                    sn6 sn6Var = un6Var2.w;
                    if ((sn6Var == null || sn6Var.getVisibility() == 8) && !un6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    qm6 qm6Var = (qm6) fvaVar;
                    if (qm6Var.T <= 0 || qm6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn6(qm6 qm6Var, Context context) {
        super(qm6Var.e0, context);
        this.e = (byte) 2;
        this.f = qm6Var;
    }
}
