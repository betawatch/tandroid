// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class lmc extends View {
    public final Paint a;
    public final un b;
    public boolean c;

    public lmc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        un unVar = new un(false, true, true);
        this.b = unVar;
        unVar.n(0.2f, 200L, k63.h);
        unVar.w(pl.M(13.0f));
        unVar.u(-1);
        unVar.x(pl.o());
        unVar.setCallback(this);
        unVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, unVar.i)) {
            return;
        }
        unVar.a();
        unVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                op8.t(animate().translationY(pl.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), k63.h, 220L);
                return;
            }
            setTranslationY(pl.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        un unVar = this.b;
        float c = unVar.c();
        RectF rectF = pl.P;
        rectF.set(((getWidth() - c) / 2.0f) - pl.M(6.0f), pl.M(2.0f), ((getWidth() + c) / 2.0f) + pl.M(6.0f), pl.M(23.0f));
        canvas.drawRoundRect(rectF, pl.M(5.0f), pl.M(5.0f), this.a);
        unVar.setBounds((int) rectF.left, ((int) rectF.top) - pl.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
