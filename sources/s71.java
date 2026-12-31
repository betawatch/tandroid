// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s71 extends e91 {
    public final /* synthetic */ byte L = 0;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s71(xg3 xg3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = xg3Var;
    }

    public final void f(boolean z) {
        poa poaVar;
        poa poaVar2;
        h81 h81Var = (h81) this.M;
        if (!z) {
            poaVar = ((e) h81Var).simpleActionBar;
            poaVar.L();
            return;
        }
        zn0 zn0Var = h81Var.W;
        if (zn0Var != null) {
            zn0Var.a(true, true);
        }
        poaVar2 = ((e) h81Var).simpleActionBar;
        poaVar2.g0();
    }

    @Override // e91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((xg3) this.M).p1 - a.getCurrentActionBarHeight()) - pm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s71(h81 h81Var, Context context, h81 h81Var2, j35 j35Var, ona onaVar) {
        super(context, h81Var2, j35Var, onaVar);
        this.M = h81Var;
    }
}
