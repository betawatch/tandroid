// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u71 extends g91 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(wh3 wh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = wh3Var;
    }

    public final void f(boolean z) {
        dxa dxaVar;
        dxa dxaVar2;
        i81 i81Var = (i81) this.J;
        if (!z) {
            dxaVar = ((e) i81Var).simpleActionBar;
            dxaVar.K();
            return;
        }
        mn0 mn0Var = i81Var.T;
        if (mn0Var != null) {
            mn0Var.a(true, true);
        }
        dxaVar2 = ((e) i81Var).simpleActionBar;
        dxaVar2.e0();
    }

    @Override // g91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((wh3) this.J).m1 - a.getCurrentActionBarHeight()) - bm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(i81 i81Var, Context context, i81 i81Var2, x45 x45Var, bwa bwaVar) {
        super(context, i81Var2, x45Var, bwaVar);
        this.J = i81Var;
    }
}
