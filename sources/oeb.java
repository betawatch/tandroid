// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class oeb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final mh6 b;

    public oeb(Context context, mh6 mh6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = mh6Var;
        addView(mh6Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        mh6 mh6Var = this.b;
        mh6Var.measure(i, i2);
        int measuredWidth = (mh6Var.getMeasuredWidth() - mh6Var.getPaddingLeft()) - mh6Var.getPaddingRight();
        int measuredHeight = (mh6Var.getMeasuredHeight() - mh6Var.getPaddingTop()) - mh6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        mh6Var.setPivotX(mh6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        mh6Var.setPivotY(mh6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        mh6Var.setTranslationX((f5 / 2.0f) - (f2 + mh6Var.getPaddingLeft()));
        mh6Var.setTranslationY((f6 / 2.0f) - (f4 + mh6Var.getPaddingTop()));
        mh6Var.setScaleX(min);
        mh6Var.setScaleY(min);
    }
}
