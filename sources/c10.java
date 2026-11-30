// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ gv5 c;

    public /* synthetic */ c10(i20 i20Var, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = gv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv5 gv5Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                gv5Var.v();
                i20Var.K0(1);
                break;
            case 1:
                gv5Var.v();
                i20Var.K0(2);
                break;
            case 2:
                gv5Var.v();
                i20Var.K0(4);
                break;
            case 3:
                gv5Var.v();
                i20Var.K0(7);
                break;
            default:
                i20Var.P0(true);
                ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
                gv5Var.v();
                break;
        }
    }
}
