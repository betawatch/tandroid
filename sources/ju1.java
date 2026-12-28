// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ju1 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ iu1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju1(iu1 iu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = iu1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = iu1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = iu1Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        byte b = this.b;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                ((sa7) obj).e = f;
                View view = iu1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((sa7) obj).g = f;
                View view2 = iu1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((sa7) obj).f = f;
                View view3 = iu1Var.c.U.fragmentView;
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
                return Float.valueOf(((sa7) obj).e);
            case 1:
                return Float.valueOf(((sa7) obj).g);
            default:
                return Float.valueOf(((sa7) obj).f);
        }
    }
}
