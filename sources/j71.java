// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j71 extends u81 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j71(bh3 bh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = bh3Var;
    }

    public final void f(boolean z) {
        ara araVar;
        ara araVar2;
        x71 x71Var = (x71) this.J;
        if (!z) {
            araVar = ((e) x71Var).simpleActionBar;
            araVar.M();
            return;
        }
        cn0 cn0Var = x71Var.T;
        if (cn0Var != null) {
            cn0Var.a(true, true);
        }
        araVar2 = ((e) x71Var).simpleActionBar;
        araVar2.g0();
    }

    @Override // u81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((bh3) this.J).m1 - a.getCurrentActionBarHeight()) - ol.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j71(x71 x71Var, Context context, x71 x71Var2, d25 d25Var, mqa mqaVar) {
        super(context, x71Var2, d25Var, mqaVar);
        this.J = x71Var;
    }
}
