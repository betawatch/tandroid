// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u71 extends g91 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(nh3 nh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = nh3Var;
    }

    public final void f(boolean z) {
        xta xtaVar;
        xta xtaVar2;
        i81 i81Var = (i81) this.J;
        if (!z) {
            xtaVar = ((e) i81Var).simpleActionBar;
            xtaVar.L();
            return;
        }
        nn0 nn0Var = i81Var.T;
        if (nn0Var != null) {
            nn0Var.a(true, true);
        }
        xtaVar2 = ((e) i81Var).simpleActionBar;
        xtaVar2.g0();
    }

    @Override // g91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((nh3) this.J).m1 - a.getCurrentActionBarHeight()) - bm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(i81 i81Var, Context context, i81 i81Var2, y35 y35Var, cta ctaVar) {
        super(context, i81Var2, y35Var, ctaVar);
        this.J = i81Var;
    }
}
