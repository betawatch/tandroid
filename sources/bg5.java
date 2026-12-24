// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bg5 extends xi5 {
    public final /* synthetic */ eg5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg5(eg5 eg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = eg5Var;
    }

    @Override // xi5
    public final void d(xi5 xi5Var) {
        jg5 jg5Var = this.h0.N;
        jg5 jg5Var2 = jg5.o5;
        jg5Var.w1(xi5Var);
    }

    @Override // xi5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
