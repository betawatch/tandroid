// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class li8 extends lc9 {
    public final Drawable f3;
    public final Paint g3;
    public final RectF h3;

    public li8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.g3 = paint;
        this.h3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-ol.M(10.0f));
        ki8 ki8Var = new ki8(this);
        setItemAnimator(ki8Var);
        ki8Var.C = false;
        ki8Var.m = false;
        setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(6.0f));
        paint.setColor(2130706432);
        this.f3 = context.getResources().getDrawable(R.drawable.photo_tooltip2).mutate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - ol.M(87.0f);
            Drawable drawable = this.f3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, ol.M(6.0f));
            drawable.draw(canvas);
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                i2 = (int) Math.min(i2, Math.floor(childAt.getX()));
                i = (int) Math.max(i, Math.ceil(childAt.getX() + childAt.getMeasuredWidth()));
            }
            if (i2 == Integer.MAX_VALUE || i == Integer.MIN_VALUE) {
                return;
            }
            float M = i2 - ol.M(6.0f);
            float M2 = ol.M(6.0f);
            float M3 = ol.M(6.0f) + i;
            float M4 = ol.M(103.0f);
            RectF rectF = this.h3;
            rectF.set(M, M2, M3, M4);
            canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), this.g3);
        }
    }
}
