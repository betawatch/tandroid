// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ae5 extends FrameLayout {
    public int a;
    public bg5 b;
    public te5 c;
    public re2 d;
    public boolean e;
    public final boolean f;

    public ae5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public re2 getParticipant() {
        return this.d;
    }

    public te5 getRenderer() {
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
            float f = td5.q5 ? 3.0f : 2.0f;
            float M = (ul.q.x - (ul.M(14.0f) << 1)) + (td5.q5 ? -ul.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((td5.r5 ? M / 2.0f : M / f) + ul.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(te5 te5Var) {
        this.c = te5Var;
    }
}
