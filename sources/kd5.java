// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class kd5 extends FrameLayout {
    public int a;
    public mf5 b;
    public ee5 c;
    public me2 d;
    public boolean e;
    public final boolean f;

    public kd5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public me2 getParticipant() {
        return this.d;
    }

    public ee5 getRenderer() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f) {
            ((View) getParent()).getMeasuredWidth();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.F(), TLObject.FLAG_30));
        } else {
            float f = dd5.q5 ? 3.0f : 2.0f;
            float M = (ol.q.x - (ol.M(14.0f) << 1)) + (dd5.q5 ? -ol.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((dd5.r5 ? M / 2.0f : M / f) + ol.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ee5 ee5Var) {
        this.c = ee5Var;
    }
}
