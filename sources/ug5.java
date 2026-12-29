// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ug5 extends FrameLayout {
    public int a;
    public ni5 b;
    public nh5 c;
    public pe2 d;
    public boolean e;
    public final boolean f;

    public ug5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public pe2 getParticipant() {
        return this.d;
    }

    public nh5 getRenderer() {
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
            float f = og5.t5 ? 3.0f : 2.0f;
            float M = (nm.q.x - (nm.M(14.0f) << 1)) + (og5.t5 ? -nm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((og5.u5 ? M / 2.0f : M / f) + nm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(nh5 nh5Var) {
        this.c = nh5Var;
    }
}
