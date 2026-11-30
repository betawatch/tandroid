// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m61 extends x71 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m61(mf3 mf3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = mf3Var;
    }

    public final void f(boolean z) {
        vna vnaVar;
        vna vnaVar2;
        a71 a71Var = (a71) this.J;
        if (!z) {
            vnaVar = ((e) a71Var).simpleActionBar;
            vnaVar.y();
            return;
        }
        fm0 fm0Var = a71Var.T;
        if (fm0Var != null) {
            fm0Var.a(true, true);
        }
        vnaVar2 = ((e) a71Var).simpleActionBar;
        vnaVar2.L();
    }

    @Override // x71, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((mf3) this.J).q1 - a.getCurrentActionBarHeight()) - gl.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m61(a71 a71Var, Context context, a71 a71Var2, sz4 sz4Var, ina inaVar) {
        super(context, a71Var2, sz4Var, inaVar);
        this.J = a71Var;
    }
}
