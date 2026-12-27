// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ul5 extends FrameLayout {
    public int a;
    public un5 b;
    public nm5 c;
    public wg2 d;
    public boolean e;
    public final boolean f;

    public ul5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public wg2 getParticipant() {
        return this.d;
    }

    public nm5 getRenderer() {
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
            float f = nl5.t5 ? 3.0f : 2.0f;
            float M = (an.q.x - (an.M(14.0f) << 1)) + (nl5.t5 ? -an.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((nl5.u5 ? M / 2.0f : M / f) + an.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(nm5 nm5Var) {
        this.c = nm5Var;
    }
}
