// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ht8 extends un9 {
    public final Drawable i3;
    public final Paint j3;
    public final RectF k3;

    public ht8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-cn.M(10.0f));
        gt8 gt8Var = new gt8(this);
        setItemAnimator(gt8Var);
        gt8Var.C = false;
        gt8Var.m = false;
        setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(6.0f));
        paint.setColor(2130706432);
        this.i3 = context.getResources().getDrawable(R.drawable.photo_tooltip2).mutate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = getMeasuredWidth() - cn.M(87.0f);
            Drawable drawable = this.i3;
            drawable.setBounds(measuredWidth, 0, drawable.getIntrinsicWidth() + measuredWidth, cn.M(6.0f));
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
            float M = i2 - cn.M(6.0f);
            float M2 = cn.M(6.0f);
            float M3 = cn.M(6.0f) + i;
            float M4 = cn.M(103.0f);
            RectF rectF = this.k3;
            rectF.set(M, M2, M3, M4);
            canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), this.j3);
        }
    }
}
