// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c5e extends cee {
    public final t63 q3;
    public final go r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public c5e(Activity activity, int i, z4e z4eVar, t4e t4eVar, t4e t4eVar2, krd krdVar) {
        super(activity, i, 0, false, z4eVar, t4eVar, t4eVar2, krdVar);
        this.q3 = new t63((byte) 13);
        this.r3 = new go(320L, this, d93.h);
        this.u3 = new Paint(1);
    }

    @Override // cee, oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        if (e > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), e38.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof l5e) {
                l5e l5eVar = (l5e) childAt;
                if (l5eVar.I) {
                    if (height > l5eVar.getY()) {
                        height = l5eVar.getY();
                        RecyclerView.U(l5eVar);
                    }
                    if (f < l5eVar.getY() + l5eVar.getHeight()) {
                        f = l5eVar.getY() + l5eVar.getHeight();
                        RecyclerView.U(l5eVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = ord.m9;
            krd krdVar = this.r2;
            int u0 = ord.u0(i2, krdVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = an.P;
            rectF.set((getWidth() - an.M(56.0f)) / 2.0f, height, (an.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = ord.u0(ord.V8, krdVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + an.M(4.0f)), (int) (rectF.top + an.M(2.66f)), (int) (rectF.left + an.M(13.66f)), (int) (rectF.top + an.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f) {
            canvas2.save();
            RectF rectF2 = an.P;
            rectF2.set(0.0f, 0.0f, getWidth(), an.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
