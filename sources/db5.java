// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class db5 extends be5 {
    public final /* synthetic */ gb5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db5(gb5 gb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = gb5Var;
    }

    @Override // be5
    public final void d(be5 be5Var) {
        lb5 lb5Var = this.h0.N;
        lb5 lb5Var2 = lb5.s5;
        lb5Var.B1(be5Var);
    }

    @Override // be5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (hl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
