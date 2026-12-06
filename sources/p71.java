// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p71 extends a91 {
    public final /* synthetic */ byte I = 0;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p71(hh3 hh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = hh3Var;
    }

    public final void f(boolean z) {
        ata ataVar;
        ata ataVar2;
        d81 d81Var = (d81) this.J;
        if (!z) {
            ataVar = ((e) d81Var).simpleActionBar;
            ataVar.L();
            return;
        }
        in0 in0Var = d81Var.T;
        if (in0Var != null) {
            in0Var.a(true, true);
        }
        ataVar2 = ((e) d81Var).simpleActionBar;
        ataVar2.g0();
    }

    @Override // a91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((hh3) this.J).m1 - a.getCurrentActionBarHeight()) - ul.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p71(d81 d81Var, Context context, d81 d81Var2, t25 t25Var, gsa gsaVar) {
        super(context, d81Var2, t25Var, gsaVar);
        this.J = d81Var;
    }
}
