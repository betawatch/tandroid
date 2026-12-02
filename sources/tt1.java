// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tt1 extends nsb {
    public final /* synthetic */ bw1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(bw1 bw1Var, stb stbVar, Activity activity) {
        super(activity, stbVar);
        this.L = bw1Var;
    }

    public final void d() {
        int i = -(ol.M(16.0f) + getMeasuredHeight());
        bw1 bw1Var = this.L;
        setTranslationY((bw1Var.a0.getTop() - bw1Var.m1.getMeasuredHeight()) - ((1.0f - getPrepareProgress()) * (r2 + i)));
    }

    @Override // nsb, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override // nsb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
