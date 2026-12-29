// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ku1 extends ep {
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

    @Override // ep
    public final void c(Object obj, float f) {
        byte b = this.b;
        ju1 ju1Var = this.c;
        switch (b) {
            case 0:
                ((yb7) obj).e = f;
                View view = ju1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((yb7) obj).g = f;
                View view2 = ju1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((yb7) obj).f = f;
                View view3 = ju1Var.c.U.fragmentView;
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
                return Float.valueOf(((yb7) obj).e);
            case 1:
                return Float.valueOf(((yb7) obj).g);
            default:
                return Float.valueOf(((yb7) obj).f);
        }
    }
}
