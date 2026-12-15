// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class cg5 extends FrameLayout {
    public int a;
    public di5 b;
    public wg5 c;
    public af2 d;
    public boolean e;
    public final boolean f;

    public cg5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public af2 getParticipant() {
        return this.d;
    }

    public wg5 getRenderer() {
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
            float f = vf5.q5 ? 3.0f : 2.0f;
            float M = (bm.q.x - (bm.M(14.0f) << 1)) + (vf5.q5 ? -bm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((vf5.r5 ? M / 2.0f : M / f) + bm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(wg5 wg5Var) {
        this.c = wg5Var;
    }
}
