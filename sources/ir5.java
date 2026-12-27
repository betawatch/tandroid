// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ir5 extends odb {
    public final /* synthetic */ lr5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir5(lr5 lr5Var, Context context) {
        super(context);
        this.r = lr5Var;
    }

    @Override // odb, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // odb, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // odb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
    }
}
