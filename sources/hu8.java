// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hu8 extends uo9 {
    public final Drawable i3;
    public final Paint j3;
    public final RectF k3;

    public hu8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        this.k3 = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setTranslationY(-cn.M(10.0f));
        gu8 gu8Var = new gu8(this);
        setItemAnimator(gu8Var);
        gu8Var.C = false;
        gu8Var.m = false;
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
