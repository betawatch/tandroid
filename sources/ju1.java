// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ju1 extends fo {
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

    @Override // fo
    public final void c(Object obj, float f) {
        byte b = this.b;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                ((a97) obj).e = f;
                View view = iu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((a97) obj).g = f;
                View view2 = iu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((a97) obj).f = f;
                View view3 = iu1Var.c.R.fragmentView;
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
                return Float.valueOf(((a97) obj).e);
            case 1:
                return Float.valueOf(((a97) obj).g);
            default:
                return Float.valueOf(((a97) obj).f);
        }
    }
}
