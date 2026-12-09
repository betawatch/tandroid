// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class il8 extends hf9 {
    public final Drawable g3;
    public final Paint h3;
    public final RectF i3;

    public il8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.h3 = paint;
        this.i3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-bm.M(10.0f));
        hl8 hl8Var = new hl8(this);
        setItemAnimator(hl8Var);
        hl8Var.C = false;
        hl8Var.m = false;
        setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(6.0f));
        paint.setColor(2130706432);
        this.g3 = context.getResources().getDrawable(R.drawable.photo_tooltip2).mutate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - bm.M(87.0f);
            Drawable drawable = this.g3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, bm.M(6.0f));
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
            float M = i2 - bm.M(6.0f);
            float M2 = bm.M(6.0f);
            float M3 = bm.M(6.0f) + i;
            float M4 = bm.M(103.0f);
            RectF rectF = this.i3;
            rectF.set(M, M2, M3, M4);
            canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), this.h3);
        }
    }
}
