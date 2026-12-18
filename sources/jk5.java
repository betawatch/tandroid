// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jk5 extends fn5 {
    public final /* synthetic */ mk5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk5(mk5 mk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = mk5Var;
    }

    @Override // fn5
    public final void d(fn5 fn5Var) {
        rk5 rk5Var = this.k0.Q;
        rk5 rk5Var2 = rk5.r5;
        rk5Var.v1(fn5Var);
    }

    @Override // fn5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (cm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
