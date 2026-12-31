// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mt1 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lt1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(lt1 lt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = lt1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = lt1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = lt1Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        lt1 lt1Var = this.c;
        switch (b) {
            case 0:
                ((v77) obj).e = f;
                View view = lt1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((v77) obj).g = f;
                View view2 = lt1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((v77) obj).f = f;
                View view3 = lt1Var.c.U.fragmentView;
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
                return Float.valueOf(((v77) obj).e);
            case 1:
                return Float.valueOf(((v77) obj).g);
            default:
                return Float.valueOf(((v77) obj).f);
        }
    }
}
