// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m71 extends y81 {
    public final /* synthetic */ byte L = 0;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m71(vf3 vf3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = vf3Var;
    }

    public final void f(boolean z) {
        sja sjaVar;
        sja sjaVar2;
        b81 b81Var = (b81) this.M;
        if (!z) {
            sjaVar = ((e) b81Var).simpleActionBar;
            sjaVar.M();
            return;
        }
        wn0 wn0Var = b81Var.W;
        if (wn0Var != null) {
            wn0Var.a(true, true);
        }
        sjaVar2 = ((e) b81Var).simpleActionBar;
        sjaVar2.h0();
    }

    @Override // y81, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((vf3) this.M).p1 - a.getCurrentActionBarHeight()) - pm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m71(b81 b81Var, Context context, b81 b81Var2, n15 n15Var, ria riaVar) {
        super(context, b81Var2, n15Var, riaVar);
        this.M = b81Var;
    }
}
