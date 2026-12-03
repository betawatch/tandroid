// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        bra braVar;
        bra braVar2;
        x71 x71Var = (x71) this.J;
        if (!z) {
            braVar = ((e) x71Var).simpleActionBar;
            braVar.M();
            return;
        }
        cn0 cn0Var = x71Var.T;
        if (cn0Var != null) {
            cn0Var.a(true, true);
        }
        braVar2 = ((e) x71Var).simpleActionBar;
        braVar2.g0();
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
    public j71(x71 x71Var, Context context, x71 x71Var2, e25 e25Var, nqa nqaVar) {
        super(context, x71Var2, e25Var, nqaVar);
        this.J = x71Var;
    }
}
