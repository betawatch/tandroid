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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jbc extends yjc {
    public final lp3 o3;
    public final gn p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public jbc(Activity activity, int i, gbc gbcVar, abc abcVar, abc abcVar2, ayb aybVar) {
        super(activity, i, 0, false, gbcVar, abcVar, abcVar2, aybVar);
        this.o3 = new lp3((byte) 8);
        this.p3 = new gn(320L, this, f73.h);
        this.s3 = new Paint(1);
    }

    @Override // yjc, eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.p3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof sbc) {
                sbc sbcVar = (sbc) childAt;
                if (sbcVar.F) {
                    if (height > sbcVar.getY()) {
                        height = sbcVar.getY();
                        RecyclerView.T(sbcVar);
                    }
                    if (f < sbcVar.getY() + sbcVar.getHeight()) {
                        f = sbcVar.getY() + sbcVar.getHeight();
                        RecyclerView.T(sbcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = eyb.m9;
            ayb aybVar = this.o2;
            int u0 = eyb.u0(i2, aybVar);
            Paint paint = this.s3;
            paint.setColor(u0);
            RectF rectF = bm.P;
            rectF.set((getWidth() - bm.M(56.0f)) / 2.0f, height, (bm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = eyb.u0(eyb.V8, aybVar);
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
