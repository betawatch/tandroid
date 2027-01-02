// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class dpf extends View {
    public final Paint a;
    public final wo b;
    public boolean c;

    public dpf(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        wo woVar = new wo(false, true, true);
        this.b = woVar;
        woVar.n(0.2f, 200L, q33.h);
        woVar.w(pm.M(13.0f));
        woVar.u(-1);
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, woVar.i)) {
            return;
        }
        woVar.a();
        woVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                qm8.u(animate().translationY(pm.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), q33.h, 220L);
                return;
            }
            setTranslationY(pm.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        wo woVar = this.b;
        float c = woVar.c();
        RectF rectF = pm.P;
        rectF.set(((getWidth() - c) / 2.0f) - pm.M(6.0f), pm.M(2.0f), ((getWidth() + c) / 2.0f) + pm.M(6.0f), pm.M(23.0f));
        canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), this.a);
        woVar.setBounds((int) rectF.left, ((int) rectF.top) - pm.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
