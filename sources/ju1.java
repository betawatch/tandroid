// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ju1 extends eo {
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

    @Override // eo
    public final void b(Object obj, float f) {
        byte b = this.b;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                ((p87) obj).e = f;
                View view = iu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((p87) obj).g = f;
                View view2 = iu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((p87) obj).f = f;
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
                return Float.valueOf(((p87) obj).e);
            case 1:
                return Float.valueOf(((p87) obj).g);
            default:
                return Float.valueOf(((p87) obj).f);
        }
    }
}
