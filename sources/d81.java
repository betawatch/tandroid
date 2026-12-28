// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d81 extends p91 {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(ni3 ni3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = ni3Var;
    }

    public final void f(boolean z) {
        mta mtaVar;
        mta mtaVar2;
        s81 s81Var = (s81) this.M;
        if (!z) {
            mtaVar = ((e) s81Var).simpleActionBar;
            mtaVar.M();
            return;
        }
        fo0 fo0Var = s81Var.W;
        if (fo0Var != null) {
            fo0Var.a(true, true);
        }
        mtaVar2 = ((e) s81Var).simpleActionBar;
        mtaVar2.h0();
    }

    @Override // p91, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ni3) this.M).p1 - a.getCurrentActionBarHeight()) - nm.m, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(s81 s81Var, Context context, s81 s81Var2, c65 c65Var, msa msaVar) {
        super(context, s81Var2, c65Var, msaVar);
        this.M = s81Var;
    }
}
