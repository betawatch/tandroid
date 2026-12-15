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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class abc extends pjc {
    public final jp3 o3;
    public final gn p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public abc(Activity activity, int i, xac xacVar, rac racVar, rac racVar2, rxb rxbVar) {
        super(activity, i, 0, false, xacVar, racVar, racVar2, rxbVar);
        this.o3 = new jp3((byte) 8);
        this.p3 = new gn(320L, this, f73.h);
        this.s3 = new Paint(1);
    }

    @Override // pjc, ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.p3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jbc) {
                jbc jbcVar = (jbc) childAt;
                if (jbcVar.F) {
                    if (height > jbcVar.getY()) {
                        height = jbcVar.getY();
                        RecyclerView.T(jbcVar);
                    }
                    if (f < jbcVar.getY() + jbcVar.getHeight()) {
                        f = jbcVar.getY() + jbcVar.getHeight();
                        RecyclerView.T(jbcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = vxb.m9;
            rxb rxbVar = this.o2;
            int u0 = vxb.u0(i2, rxbVar);
            Paint paint = this.s3;
            paint.setColor(u0);
            RectF rectF = bm.P;
            rectF.set((getWidth() - bm.M(56.0f)) / 2.0f, height, (bm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = vxb.u0(vxb.V8, rxbVar);
            if (this.r3 != u02) {
                Drawable drawable = this.q3;
                this.r3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.q3.setBounds((int) (rectF.left + bm.M(4.0f)), (int) (rectF.top + bm.M(2.66f)), (int) (rectF.left + bm.M(13.66f)), (int) (rectF.top + bm.M(12.32f)));
            this.q3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f) {
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), bm.M(12.0f));
            this.o3.q(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
