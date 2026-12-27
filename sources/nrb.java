// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nrb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final mq6 b;

    public nrb(Context context, mq6 mq6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = mq6Var;
        addView(mq6Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        mq6 mq6Var = this.b;
        mq6Var.measure(i, i2);
        int measuredWidth = (mq6Var.getMeasuredWidth() - mq6Var.getPaddingLeft()) - mq6Var.getPaddingRight();
        int measuredHeight = (mq6Var.getMeasuredHeight() - mq6Var.getPaddingTop()) - mq6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        mq6Var.setPivotX(mq6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        mq6Var.setPivotY(mq6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        mq6Var.setTranslationX((f5 / 2.0f) - (f2 + mq6Var.getPaddingLeft()));
        mq6Var.setTranslationY((f6 / 2.0f) - (f4 + mq6Var.getPaddingTop()));
        mq6Var.setScaleX(min);
        mq6Var.setScaleY(min);
    }
}
