// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ou1 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nu1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou1(nu1 nu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = nu1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = nu1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = nu1Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        nu1 nu1Var = this.c;
        switch (b) {
            case 0:
                ((za7) obj).e = f;
                View view = nu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((za7) obj).g = f;
                View view2 = nu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((za7) obj).f = f;
                View view3 = nu1Var.c.R.fragmentView;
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
                return Float.valueOf(((za7) obj).e);
            case 1:
                return Float.valueOf(((za7) obj).g);
            default:
                return Float.valueOf(((za7) obj).f);
        }
    }
}
