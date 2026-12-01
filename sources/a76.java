// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a76 implements ed, jb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ a76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        p76 p76Var = this.b;
        p76Var.j1.getOnItemClickListener().c(i, view);
        if (p76Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                p76Var.dismiss();
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                p76Var.U0();
                break;
        }
    }
}
