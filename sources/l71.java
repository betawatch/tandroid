// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l71 extends x81 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l71(mg3 mg3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = mg3Var;
    }

    public final void f(boolean z) {
        eoa eoaVar;
        eoa eoaVar2;
        z71 z71Var = (z71) this.J;
        if (!z) {
            eoaVar = ((e) z71Var).simpleActionBar;
            eoaVar.y();
            return;
        }
        fn0 fn0Var = z71Var.T;
        if (fn0Var != null) {
            fn0Var.a(true, true);
        }
        eoaVar2 = ((e) z71Var).simpleActionBar;
        eoaVar2.M();
    }

    @Override // x81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((mg3) this.J).q1 - a.getCurrentActionBarHeight()) - hm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l71(z71 z71Var, Context context, z71 z71Var2, o05 o05Var, rna rnaVar) {
        super(context, z71Var2, o05Var, rnaVar);
        this.J = z71Var;
    }
}
