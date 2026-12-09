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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n9c extends gic {
    public final xo3 o3;
    public final gn p3;
    public Drawable q3;
    public int r3;
    public final Paint s3;

    public n9c(Activity activity, int i, k9c k9cVar, f9c f9cVar, f9c f9cVar2, iwb iwbVar) {
        super(activity, i, 0, false, k9cVar, f9cVar, f9cVar2, iwbVar);
        this.o3 = new xo3((byte) 8);
        this.p3 = new gn(320L, this, t63.h);
        this.s3 = new Paint(1);
    }

    @Override // gic, hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.p3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), dv7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w9c) {
                w9c w9cVar = (w9c) childAt;
                if (w9cVar.F) {
                    if (height > w9cVar.getY()) {
                        height = w9cVar.getY();
                        RecyclerView.S(w9cVar);
                    }
                    if (f < w9cVar.getY() + w9cVar.getHeight()) {
                        f = w9cVar.getY() + w9cVar.getHeight();
                        RecyclerView.S(w9cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = nwb.s9;
            iwb iwbVar = this.o2;
            int w0 = nwb.w0(i2, iwbVar);
            Paint paint = this.s3;
            paint.setColor(w0);
            RectF rectF = bm.P;
            rectF.set((getWidth() - bm.M(56.0f)) / 2.0f, height, (bm.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            if (this.q3 == null) {
                this.q3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int w02 = nwb.w0(nwb.b9, iwbVar);
            if (this.r3 != w02) {
                Drawable drawable = this.q3;
                this.r3 = w02;
                drawable.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            this.q3.setBounds((int) (rectF.left + bm.M(4.0f)), (int) (rectF.top + bm.M(2.66f)), (int) (rectF.left + bm.M(13.66f)), (int) (rectF.top + bm.M(12.32f)));
            this.q3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f) {
            canvas2.save();
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), bm.M(12.0f));
            this.o3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
