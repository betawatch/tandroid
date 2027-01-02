// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bc5 extends FrameLayout {
    public int a;
    public sd5 b;
    public uc5 c;
    public kc2 d;
    public boolean e;
    public final boolean f;

    public bc5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public kc2 getParticipant() {
        return this.d;
    }

    public uc5 getRenderer() {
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
            float f = vb5.t5 ? 3.0f : 2.0f;
            float M = (pm.q.x - (pm.M(14.0f) << 1)) + (vb5.t5 ? -pm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((vb5.u5 ? M / 2.0f : M / f) + pm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(uc5 uc5Var) {
        this.c = uc5Var;
    }
}
