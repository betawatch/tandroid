// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m91 extends ya1 {
    public final /* synthetic */ byte L = 0;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(pl3 pl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = pl3Var;
    }

    public final void f(boolean z) {
        v3b v3bVar;
        v3b v3bVar2;
        ba1 ba1Var = (ba1) this.M;
        if (!z) {
            v3bVar = ((e) ba1Var).simpleActionBar;
            v3bVar.M();
            return;
        }
        ep0 ep0Var = ba1Var.W;
        if (ep0Var != null) {
            ep0Var.a(true, true);
        }
        v3bVar2 = ((e) ba1Var).simpleActionBar;
        v3bVar2.g0();
    }

    @Override // ya1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((pl3) this.M).p1 - a.getCurrentActionBarHeight()) - cn.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(ba1 ba1Var, Context context, ba1 ba1Var2, ia5 ia5Var, s2b s2bVar) {
        super(context, ba1Var2, ia5Var, s2bVar);
        this.M = ba1Var;
    }
}
