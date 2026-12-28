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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cwe extends t4f {
    public final bl2 q3;
    public final sn r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public cwe(Activity activity, int i, zve zveVar, tve tveVar, tve tveVar2, wie wieVar) {
        super(activity, i, 0, false, zveVar, tveVar, tveVar2, wieVar);
        this.q3 = new bl2((byte) 17);
        this.r3 = new sn(320L, this, h63.h);
        this.u3 = new Paint(1);
    }

    @Override // t4f, kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        if (e > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof mwe) {
                mwe mweVar = (mwe) childAt;
                if (mweVar.I) {
                    if (height > mweVar.getY()) {
                        height = mweVar.getY();
                        RecyclerView.U(mweVar);
                    }
                    if (f < mweVar.getY() + mweVar.getHeight()) {
                        f = mweVar.getY() + mweVar.getHeight();
                        RecyclerView.U(mweVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = aje.m9;
            wie wieVar = this.r2;
            int u0 = aje.u0(i2, wieVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = nm.P;
            rectF.set((getWidth() - nm.M(56.0f)) / 2.0f, height, (nm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = aje.u0(aje.V8, wieVar);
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
