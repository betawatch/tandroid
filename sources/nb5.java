// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nb5 extends zd5 {
    public final /* synthetic */ qb5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb5(qb5 qb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = qb5Var;
    }

    @Override // zd5
    public final void d(zd5 zd5Var) {
        vb5 vb5Var = this.k0.Q;
        vb5 vb5Var2 = vb5.r5;
        vb5Var.w1(zd5Var);
    }

    @Override // zd5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
