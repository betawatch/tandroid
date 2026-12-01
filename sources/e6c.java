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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e6c extends tec {
    public final vn3 n3;
    public final lm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public e6c(Activity activity, int i, b6c b6cVar, w5c w5cVar, w5c w5cVar2, ysb ysbVar) {
        super(activity, i, 0, false, b6cVar, w5cVar, w5cVar2, ysbVar);
        this.n3 = new vn3((byte) 8);
        this.o3 = new lm(320L, this, q53.h);
        this.r3 = new Paint(1);
    }

    @Override // tec, tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.o3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), nr7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof n6c) {
                n6c n6cVar = (n6c) childAt;
                if (n6cVar.F) {
                    if (height > n6cVar.getY()) {
                        height = n6cVar.getY();
                        RecyclerView.S(n6cVar);
                    }
                    if (f < n6cVar.getY() + n6cVar.getHeight()) {
                        f = n6cVar.getY() + n6cVar.getHeight();
                        RecyclerView.S(n6cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = ctb.s9;
            ysb ysbVar = this.o2;
            int v0 = ctb.v0(i2, ysbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = gl.P;
            rectF.set((getWidth() - gl.M(56.0f)) / 2.0f, height, (gl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int v02 = ctb.v0(ctb.b9, ysbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + gl.M(4.0f)), (int) (rectF.top + gl.M(2.66f)), (int) (rectF.left + gl.M(13.66f)), (int) (rectF.top + gl.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f) {
            canvas2.save();
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), gl.M(12.0f));
            this.n3.s(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
