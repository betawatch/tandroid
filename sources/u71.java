// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u71 extends g91 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(mh3 mh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = mh3Var;
    }

    public final void f(boolean z) {
        qta qtaVar;
        qta qtaVar2;
        i81 i81Var = (i81) this.J;
        if (!z) {
            qtaVar = ((e) i81Var).simpleActionBar;
            qtaVar.L();
            return;
        }
        on0 on0Var = i81Var.T;
        if (on0Var != null) {
            on0Var.a(true, true);
        }
        qtaVar2 = ((e) i81Var).simpleActionBar;
        qtaVar2.g0();
    }

    @Override // g91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((mh3) this.J).m1 - a.getCurrentActionBarHeight()) - am.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(i81 i81Var, Context context, i81 i81Var2, y35 y35Var, vsa vsaVar) {
        super(context, i81Var2, y35Var, vsaVar);
        this.J = i81Var;
    }
}
