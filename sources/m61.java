// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m61 extends x71 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m61(pf3 pf3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = pf3Var;
    }

    public final void f(boolean z) {
        cpa cpaVar;
        cpa cpaVar2;
        a71 a71Var = (a71) this.J;
        if (!z) {
            cpaVar = ((e) a71Var).simpleActionBar;
            cpaVar.x();
            return;
        }
        fm0 fm0Var = a71Var.T;
        if (fm0Var != null) {
            fm0Var.a(true, true);
        }
        cpaVar2 = ((e) a71Var).simpleActionBar;
        cpaVar2.L();
    }

    @Override // x71, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((pf3) this.J).q1 - a.getCurrentActionBarHeight()) - hl.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m61(a71 a71Var, Context context, a71 a71Var2, n05 n05Var, poa poaVar) {
        super(context, a71Var2, n05Var, poaVar);
        this.J = a71Var;
    }
}
