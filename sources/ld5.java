// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class ld5 extends FrameLayout {
    public int a;
    public nf5 b;
    public fe5 c;
    public me2 d;
    public boolean e;
    public final boolean f;

    public ld5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public me2 getParticipant() {
        return this.d;
    }

    public fe5 getRenderer() {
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
            float f = ed5.q5 ? 3.0f : 2.0f;
            float M = (ol.q.x - (ol.M(14.0f) << 1)) + (ed5.q5 ? -ol.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((ed5.r5 ? M / 2.0f : M / f) + ol.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(fe5 fe5Var) {
        this.c = fe5Var;
    }
}
