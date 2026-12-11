// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pu1 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ou1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(ou1 ou1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ou1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = ou1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = ou1Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        ou1 ou1Var = this.c;
        switch (b) {
            case 0:
                ((y97) obj).e = f;
                View view = ou1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((y97) obj).g = f;
                View view2 = ou1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((y97) obj).f = f;
                View view3 = ou1Var.c.R.fragmentView;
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
                return Float.valueOf(((y97) obj).e);
            case 1:
                return Float.valueOf(((y97) obj).g);
            default:
                return Float.valueOf(((y97) obj).f);
        }
    }
}
