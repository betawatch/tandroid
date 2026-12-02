// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gt1 extends urb {
    public final /* synthetic */ ov1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(ov1 ov1Var, atb atbVar, Activity activity) {
        super(activity, atbVar);
        this.L = ov1Var;
    }

    public final void d() {
        int i = -(gl.M(16.0f) + getMeasuredHeight());
        ov1 ov1Var = this.L;
        setTranslationY((ov1Var.a0.getTop() - ov1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // urb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // urb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
