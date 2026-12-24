// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o91 extends ab1 {
    public final /* synthetic */ byte L = 0;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o91(rl3 rl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = rl3Var;
    }

    public final void f(boolean z) {
        v4b v4bVar;
        v4b v4bVar2;
        da1 da1Var = (da1) this.M;
        if (!z) {
            v4bVar = ((e) da1Var).simpleActionBar;
            v4bVar.L();
            return;
        }
        fp0 fp0Var = da1Var.W;
        if (fp0Var != null) {
            fp0Var.a(true, true);
        }
        v4bVar2 = ((e) da1Var).simpleActionBar;
        v4bVar2.f0();
    }

    @Override // ab1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((rl3) this.M).p1 - a.getCurrentActionBarHeight()) - cn.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o91(da1 da1Var, Context context, da1 da1Var2, ka5 ka5Var, s3b s3bVar) {
        super(context, da1Var2, ka5Var, s3bVar);
        this.M = da1Var;
    }
}
