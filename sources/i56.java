// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i56 implements te, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ i56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        u56 u56Var = this.b;
        u56Var.m1.getOnItemClickListener().f(i, view);
        if (u56Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                u56Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                u56Var.dismiss();
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                u56Var.V0();
                break;
        }
    }
}
