// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tf8 extends u99 {
    public final Drawable f3;
    public final Paint g3;
    public final RectF h3;

    public tf8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.g3 = paint;
        this.h3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-hm.L(10.0f));
        sf8 sf8Var = new sf8(this);
        setItemAnimator(sf8Var);
        sf8Var.C = false;
        sf8Var.m = false;
        setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(6.0f));
        paint.setColor(2130706432);
        this.f3 = context.getResources().getDrawable(R.drawable.photo_tooltip2).mutate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - hm.L(87.0f);
            Drawable drawable = this.f3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, hm.L(6.0f));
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
            float L = i2 - hm.L(6.0f);
            float L2 = hm.L(6.0f);
            float L3 = hm.L(6.0f) + i;
            float L4 = hm.L(103.0f);
            RectF rectF = this.h3;
            rectF.set(L, L2, L3, L4);
            canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), this.g3);
        }
    }
}
