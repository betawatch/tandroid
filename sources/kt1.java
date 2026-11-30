// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kt1 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jt1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(jt1 jt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jt1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = jt1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = jt1Var;
                break;
        }
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        jt1 jt1Var = this.c;
        switch (b) {
            case 0:
                ((u57) obj).e = f;
                View view = jt1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((u57) obj).g = f;
                View view2 = jt1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((u57) obj).f = f;
                View view3 = jt1Var.c.R.fragmentView;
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
                return Float.valueOf(((u57) obj).e);
            case 1:
                return Float.valueOf(((u57) obj).g);
            default:
                return Float.valueOf(((u57) obj).f);
        }
    }
}
