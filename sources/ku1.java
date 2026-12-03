// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ku1 extends fo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ju1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(ju1 ju1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ju1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = ju1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = ju1Var;
                break;
        }
    }

    @Override // fo
    public final void c(Object obj, float f) {
        byte b = this.b;
        ju1 ju1Var = this.c;
        switch (b) {
            case 0:
                ((q87) obj).e = f;
                View view = ju1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((q87) obj).g = f;
                View view2 = ju1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((q87) obj).f = f;
                View view3 = ju1Var.c.R.fragmentView;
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
                return Float.valueOf(((q87) obj).e);
            case 1:
                return Float.valueOf(((q87) obj).g);
            default:
                return Float.valueOf(((q87) obj).f);
        }
    }
}
