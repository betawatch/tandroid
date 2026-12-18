// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o81 extends aa1 {
    public final /* synthetic */ byte L = 0;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o81(nk3 nk3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = nk3Var;
    }

    public final void f(boolean z) {
        z2b z2bVar;
        z2b z2bVar2;
        c91 c91Var = (c91) this.M;
        if (!z) {
            z2bVar = ((e) c91Var).simpleActionBar;
            z2bVar.J();
            return;
        }
        fo0 fo0Var = c91Var.W;
        if (fo0Var != null) {
            fo0Var.a(true, true);
        }
        z2bVar2 = ((e) c91Var).simpleActionBar;
        z2bVar2.e0();
    }

    @Override // aa1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((nk3) this.M).p1 - a.getCurrentActionBarHeight()) - cm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o81(c91 c91Var, Context context, c91 c91Var2, b95 b95Var, e2b e2bVar) {
        super(context, c91Var2, b95Var, e2bVar);
        this.M = c91Var;
    }
}
