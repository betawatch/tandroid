// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fw1 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ew1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw1(ew1 ew1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ew1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = ew1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = ew1Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        byte b = this.b;
        ew1 ew1Var = this.c;
        switch (b) {
            case 0:
                ((bi7) obj).e = f;
                View view = ew1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((bi7) obj).g = f;
                View view2 = ew1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((bi7) obj).f = f;
                View view3 = ew1Var.c.U.fragmentView;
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
                return Float.valueOf(((bi7) obj).e);
            case 1:
                return Float.valueOf(((bi7) obj).g);
            default:
                return Float.valueOf(((bi7) obj).f);
        }
    }
}
