// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h91 extends ta1 {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h91(jl3 jl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = jl3Var;
    }

    public final void f(boolean z) {
        o3b o3bVar;
        o3b o3bVar2;
        w91 w91Var = (w91) this.M;
        if (!z) {
            o3bVar = ((e) w91Var).simpleActionBar;
            o3bVar.L();
            return;
        }
        bp0 bp0Var = w91Var.W;
        if (bp0Var != null) {
            bp0Var.a(true, true);
        }
        o3bVar2 = ((e) w91Var).simpleActionBar;
        o3bVar2.h0();
    }

    @Override // ta1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((jl3) this.M).p1 - a.getCurrentActionBarHeight()) - an.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h91(w91 w91Var, Context context, w91 w91Var2, da5 da5Var, l2b l2bVar) {
        super(context, w91Var2, da5Var, l2bVar);
        this.M = w91Var;
    }
}
