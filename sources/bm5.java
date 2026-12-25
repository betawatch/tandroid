// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class bm5 extends FrameLayout {
    public int a;
    public bo5 b;
    public um5 c;
    public eh2 d;
    public boolean e;
    public final boolean f;

    public bm5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public eh2 getParticipant() {
        return this.d;
    }

    public um5 getRenderer() {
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
            float f = ul5.t5 ? 3.0f : 2.0f;
            float M = (cn.q.x - (cn.M(14.0f) << 1)) + (ul5.t5 ? -cn.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((ul5.u5 ? M / 2.0f : M / f) + cn.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(um5 um5Var) {
        this.c = um5Var;
    }
}
