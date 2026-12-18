// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mq5 extends wcb {
    public final /* synthetic */ pq5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq5(pq5 pq5Var, Context context) {
        super(context);
        this.r = pq5Var;
    }

    @Override // wcb, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override // wcb, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override // wcb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
    }
}
