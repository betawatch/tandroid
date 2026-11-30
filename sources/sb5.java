// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class sb5 extends FrameLayout {
    public int a;
    public ud5 b;
    public mc5 c;
    public fd2 d;
    public boolean e;
    public final boolean f;

    public sb5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public fd2 getParticipant() {
        return this.d;
    }

    public mc5 getRenderer() {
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
            float f = lb5.u5 ? 3.0f : 2.0f;
            float M = (hl.q.x - (hl.M(14.0f) << 1)) + (lb5.u5 ? -hl.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((lb5.v5 ? M / 2.0f : M / f) + hl.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(mc5 mc5Var) {
        this.c = mc5Var;
    }
}
