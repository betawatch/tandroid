// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dt1 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ct1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(ct1 ct1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ct1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = ct1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = ct1Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        ct1 ct1Var = this.c;
        switch (b) {
            case 0:
                ((j57) obj).e = f;
                View view = ct1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((j57) obj).g = f;
                View view2 = ct1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((j57) obj).f = f;
                View view3 = ct1Var.c.U.fragmentView;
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
                return Float.valueOf(((j57) obj).e);
            case 1:
                return Float.valueOf(((j57) obj).g);
            default:
                return Float.valueOf(((j57) obj).f);
        }
    }
}
