// default package

import android.app.Activity;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
