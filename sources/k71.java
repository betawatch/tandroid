// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k71 extends v81 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(bh3 bh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = bh3Var;
    }

    public final void f(boolean z) {
        nsa nsaVar;
        nsa nsaVar2;
        y71 y71Var = (y71) this.J;
        if (!z) {
            nsaVar = ((e) y71Var).simpleActionBar;
            nsaVar.L();
            return;
        }
        dn0 dn0Var = y71Var.T;
        if (dn0Var != null) {
            dn0Var.a(true, true);
        }
        nsaVar2 = ((e) y71Var).simpleActionBar;
        nsaVar2.f0();
    }

    @Override // v81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((bh3) this.J).m1 - a.getCurrentActionBarHeight()) - pl.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(y71 y71Var, Context context, y71 y71Var2, n25 n25Var, tra traVar) {
        super(context, y71Var2, n25Var, traVar);
        this.J = y71Var;
    }
}
