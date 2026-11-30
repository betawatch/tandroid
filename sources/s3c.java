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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s3c extends hcc {
    public final zm3 n3;
    public final lm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public s3c(Activity activity, int i, p3c p3cVar, k3c k3cVar, k3c k3cVar2, kqb kqbVar) {
        super(activity, i, 0, false, p3cVar, k3cVar, k3cVar2, kqbVar);
        this.n3 = new zm3((byte) 7);
        this.o3 = new lm(320L, this, t43.h);
        this.r3 = new Paint(1);
    }

    @Override // hcc, l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.o3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ep7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof b4c) {
                b4c b4cVar = (b4c) childAt;
                if (b4cVar.F) {
                    if (height > b4cVar.getY()) {
                        height = b4cVar.getY();
                        RecyclerView.S(b4cVar);
                    }
                    if (f < b4cVar.getY() + b4cVar.getHeight()) {
                        f = b4cVar.getY() + b4cVar.getHeight();
                        RecyclerView.S(b4cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = pqb.s9;
            kqb kqbVar = this.o2;
            int v0 = pqb.v0(i2, kqbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = gl.P;
            rectF.set((getWidth() - gl.M(56.0f)) / 2.0f, height, (gl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int v02 = pqb.v0(pqb.b9, kqbVar);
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
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
