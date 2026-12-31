// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jd5 extends vf5 {
    public final /* synthetic */ md5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd5(md5 md5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = md5Var;
    }

    @Override // vf5
    public final void d(vf5 vf5Var) {
        rd5 rd5Var = this.k0.Q;
        rd5 rd5Var2 = rd5.r5;
        rd5Var.w1(vf5Var);
    }

    @Override // vf5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
