// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k71 extends v81 {
    public final /* synthetic */ byte I = 1;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(ch3 ch3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = ch3Var;
    }

    public final void f(boolean z) {
        bra braVar;
        bra braVar2;
        y71 y71Var = (y71) this.J;
        if (!z) {
            braVar = ((e) y71Var).simpleActionBar;
            braVar.L();
            return;
        }
        dn0 dn0Var = y71Var.T;
        if (dn0Var != null) {
            dn0Var.a(true, true);
        }
        braVar2 = ((e) y71Var).simpleActionBar;
        braVar2.f0();
    }

    @Override // v81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ch3) this.J).m1 - a.getCurrentActionBarHeight()) - pl.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(y71 y71Var, Context context, y71 y71Var2, f25 f25Var, nqa nqaVar) {
        super(context, y71Var2, f25Var, nqaVar);
        this.J = y71Var;
    }
}
