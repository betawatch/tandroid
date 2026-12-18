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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ujc extends qsc {
    public final re3 r3;
    public final hn s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;

    public ujc(Activity activity, int i, rjc rjcVar, ljc ljcVar, ljc ljcVar2, f6c f6cVar) {
        super(activity, i, 0, false, rjcVar, ljcVar, ljcVar2, f6cVar);
        this.r3 = new re3((byte) 12);
        this.s3 = new hn(320L, this, i83.h);
        this.v3 = new Paint(1);
    }

    @Override // qsc, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.s3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dkc) {
                dkc dkcVar = (dkc) childAt;
                if (dkcVar.I) {
                    if (height > dkcVar.getY()) {
                        height = dkcVar.getY();
                        RecyclerView.U(dkcVar);
                    }
                    if (f < dkcVar.getY() + dkcVar.getHeight()) {
                        f = dkcVar.getY() + dkcVar.getHeight();
                        RecyclerView.U(dkcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = j6c.m9;
            f6c f6cVar = this.r2;
            int u0 = j6c.u0(i2, f6cVar);
            Paint paint = this.v3;
            paint.setColor(u0);
            RectF rectF = cm.P;
            rectF.set((getWidth() - cm.M(56.0f)) / 2.0f, height, (cm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = j6c.u0(j6c.V8, f6cVar);
            if (this.u3 != u02) {
                Drawable drawable = this.t3;
                this.u3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (rectF.left + cm.M(4.0f)), (int) (rectF.top + cm.M(2.66f)), (int) (rectF.left + cm.M(13.66f)), (int) (rectF.top + cm.M(12.32f)));
            this.t3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f) {
            canvas2.save();
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), cm.M(12.0f));
            this.r3.n(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
