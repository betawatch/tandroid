// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hv1 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv1(gv1 gv1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gv1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = gv1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = gv1Var;
                break;
        }
    }

    @Override // to
    public final void b(Object obj, float f) {
        byte b = this.b;
        gv1 gv1Var = this.c;
        switch (b) {
            case 0:
                ((qg7) obj).e = f;
                View view = gv1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((qg7) obj).g = f;
                View view2 = gv1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((qg7) obj).f = f;
                View view3 = gv1Var.c.U.fragmentView;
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
                return Float.valueOf(((qg7) obj).e);
            case 1:
                return Float.valueOf(((qg7) obj).g);
            default:
                return Float.valueOf(((qg7) obj).f);
        }
    }
}
