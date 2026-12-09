// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class su1 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ru1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su1(ru1 ru1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ru1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = ru1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = ru1Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        ru1 ru1Var = this.c;
        switch (b) {
            case 0:
                ((la7) obj).e = f;
                View view = ru1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((la7) obj).g = f;
                View view2 = ru1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((la7) obj).f = f;
                View view3 = ru1Var.c.R.fragmentView;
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
                return Float.valueOf(((la7) obj).e);
            case 1:
                return Float.valueOf(((la7) obj).g);
            default:
                return Float.valueOf(((la7) obj).f);
        }
    }
}
