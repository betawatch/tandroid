// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hoc extends View {
    public final Paint a;
    public final zn b;
    public boolean c;

    public hoc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        zn znVar = new zn(false, true, true);
        this.b = znVar;
        znVar.n(0.2f, 200L, n63.h);
        znVar.w(ul.M(13.0f));
        znVar.u(-1);
        znVar.x(ul.o());
        znVar.setCallback(this);
        znVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, znVar.i)) {
            return;
        }
        znVar.a();
        znVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                er8.t(animate().translationY(ul.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), n63.h, 220L);
                return;
            }
            setTranslationY(ul.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        zn znVar = this.b;
        float c = znVar.c();
        RectF rectF = ul.P;
        rectF.set(((getWidth() - c) / 2.0f) - ul.M(6.0f), ul.M(2.0f), ((getWidth() + c) / 2.0f) + ul.M(6.0f), ul.M(23.0f));
        canvas.drawRoundRect(rectF, ul.M(5.0f), ul.M(5.0f), this.a);
        znVar.setBounds((int) rectF.left, ((int) rectF.top) - ul.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
