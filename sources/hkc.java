// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hkc extends View {
    public final Paint a;
    public final hn b;
    public boolean c;

    public hkc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        hn hnVar = new hn(false, true, true);
        this.b = hnVar;
        hnVar.n(0.2f, 200L, v43.h);
        hnVar.w(hl.M(13.0f));
        hnVar.u(-1);
        hnVar.x(hl.o());
        hnVar.setCallback(this);
        hnVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, hnVar.i)) {
            return;
        }
        hnVar.a();
        hnVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                tn8.t(animate().translationY(hl.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), v43.h, 220L);
                return;
            }
            setTranslationY(hl.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hn hnVar = this.b;
        float c = hnVar.c();
        RectF rectF = hl.P;
        rectF.set(((getWidth() - c) / 2.0f) - hl.M(6.0f), hl.M(2.0f), ((getWidth() + c) / 2.0f) + hl.M(6.0f), hl.M(23.0f));
        canvas.drawRoundRect(rectF, hl.M(5.0f), hl.M(5.0f), this.a);
        hnVar.setBounds((int) rectF.left, ((int) rectF.top) - hl.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        hnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
