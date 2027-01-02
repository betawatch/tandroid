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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t7f extends ogf {
    public final qg2 q3;
    public final un r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public t7f(Activity activity, int i, q7f q7fVar, j7f j7fVar, j7f j7fVar2, ave aveVar) {
        super(activity, i, 0, false, q7fVar, j7fVar, j7fVar2, aveVar);
        this.q3 = new qg2((byte) 21);
        this.r3 = new un(320L, this, q33.h);
        this.u3 = new Paint(1);
    }

    @Override // ogf, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        if (e > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof b8f) {
                b8f b8fVar = (b8f) childAt;
                if (b8fVar.I) {
                    if (height > b8fVar.getY()) {
                        height = b8fVar.getY();
                        RecyclerView.U(b8fVar);
                    }
                    if (f < b8fVar.getY() + b8fVar.getHeight()) {
                        f = b8fVar.getY() + b8fVar.getHeight();
                        RecyclerView.U(b8fVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = eve.m9;
            ave aveVar = this.r2;
            int u0 = eve.u0(i2, aveVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = pm.P;
            rectF.set((getWidth() - pm.M(56.0f)) / 2.0f, height, (pm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = eve.u0(eve.V8, aveVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + pm.M(4.0f)), (int) (rectF.top + pm.M(2.66f)), (int) (rectF.left + pm.M(13.66f)), (int) (rectF.top + pm.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f) {
            canvas2.save();
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), pm.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
