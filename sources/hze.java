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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hze extends l8f {
    public final cl2 q3;
    public final sn r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public hze(Activity activity, int i, eze ezeVar, xye xyeVar, xye xyeVar2, ule uleVar) {
        super(activity, i, 0, false, ezeVar, xyeVar, xyeVar2, uleVar);
        this.q3 = new cl2((byte) 17);
        this.r3 = new sn(320L, this, i63.h);
        this.u3 = new Paint(1);
    }

    @Override // l8f, ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        if (e > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ex7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof qze) {
                qze qzeVar = (qze) childAt;
                if (qzeVar.I) {
                    if (height > qzeVar.getY()) {
                        height = qzeVar.getY();
                        RecyclerView.U(qzeVar);
                    }
                    if (f < qzeVar.getY() + qzeVar.getHeight()) {
                        f = qzeVar.getY() + qzeVar.getHeight();
                        RecyclerView.U(qzeVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = yle.m9;
            ule uleVar = this.r2;
            int u0 = yle.u0(i2, uleVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = nm.P;
            rectF.set((getWidth() - nm.M(56.0f)) / 2.0f, height, (nm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = yle.u0(yle.V8, uleVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + nm.M(4.0f)), (int) (rectF.top + nm.M(2.66f)), (int) (rectF.left + nm.M(13.66f)), (int) (rectF.top + nm.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f) {
            canvas2.save();
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), nm.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
