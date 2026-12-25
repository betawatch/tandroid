// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nv1 extends t5c {
    public final /* synthetic */ wx1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(wx1 wx1Var, z6c z6cVar, Activity activity) {
        super(activity, z6cVar);
        this.O = wx1Var;
    }

    public final void d() {
        int i = -(cn.M(16.0f) + getMeasuredHeight());
        wx1 wx1Var = this.O;
        setTranslationY((wx1Var.e0.getTop() - wx1Var.q1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // t5c, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // t5c, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
