// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e81 extends q91 {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e81(oi3 oi3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = oi3Var;
    }

    public final void f(boolean z) {
        gva gvaVar;
        gva gvaVar2;
        t81 t81Var = (t81) this.M;
        if (!z) {
            gvaVar = ((e) t81Var).simpleActionBar;
            gvaVar.M();
            return;
        }
        fo0 fo0Var = t81Var.W;
        if (fo0Var != null) {
            fo0Var.a(true, true);
        }
        gvaVar2 = ((e) t81Var).simpleActionBar;
        gvaVar2.h0();
    }

    @Override // q91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((oi3) this.M).p1 - a.getCurrentActionBarHeight()) - nm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e81(t81 t81Var, Context context, t81 t81Var2, d65 d65Var, fua fuaVar) {
        super(context, t81Var2, d65Var, fuaVar);
        this.M = t81Var;
    }
}
