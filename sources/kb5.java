// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class kb5 extends FrameLayout {
    public int a;
    public md5 b;
    public ec5 c;
    public ce2 d;
    public boolean e;
    public final boolean f;

    public kb5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public ce2 getParticipant() {
        return this.d;
    }

    public ec5 getRenderer() {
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
            float f = db5.u5 ? 3.0f : 2.0f;
            float L = (hm.q.x - (hm.L(14.0f) << 1)) + (db5.u5 ? -hm.L(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((db5.v5 ? L / 2.0f : L / f) + hm.L(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ec5 ec5Var) {
        this.c = ec5Var;
    }
}
