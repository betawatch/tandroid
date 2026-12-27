// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i91 extends ua1 {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(kl3 kl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = kl3Var;
    }

    public final void f(boolean z) {
        n4b n4bVar;
        n4b n4bVar2;
        x91 x91Var = (x91) this.M;
        if (!z) {
            n4bVar = ((e) x91Var).simpleActionBar;
            n4bVar.L();
            return;
        }
        bp0 bp0Var = x91Var.W;
        if (bp0Var != null) {
            bp0Var.a(true, true);
        }
        n4bVar2 = ((e) x91Var).simpleActionBar;
        n4bVar2.h0();
    }

    @Override // ua1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((kl3) this.M).p1 - a.getCurrentActionBarHeight()) - an.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(x91 x91Var, Context context, x91 x91Var2, ea5 ea5Var, k3b k3bVar) {
        super(context, x91Var2, ea5Var, k3bVar);
        this.M = x91Var;
    }
}
