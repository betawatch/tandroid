// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dw1 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw1(cw1 cw1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = cw1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = cw1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = cw1Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        byte b = this.b;
        cw1 cw1Var = this.c;
        switch (b) {
            case 0:
                ((mh7) obj).e = f;
                View view = cw1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((mh7) obj).g = f;
                View view2 = cw1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((mh7) obj).f = f;
                View view3 = cw1Var.c.U.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((mh7) obj).e);
            case 1:
                return Float.valueOf(((mh7) obj).g);
            default:
                return Float.valueOf(((mh7) obj).f);
        }
    }
}
