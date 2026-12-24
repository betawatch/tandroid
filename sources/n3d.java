// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class n3d extends View {
    public final Paint a;
    public final jp b;
    public boolean c;

    public n3d(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        jp jpVar = new jp(false, true, true);
        this.b = jpVar;
        jpVar.n(0.2f, 200L, m93.h);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(this);
        jpVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, jpVar.i)) {
            return;
        }
        jpVar.a();
        jpVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                j19.u(animate().translationY(cn.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), m93.h, 220L);
                return;
            }
            setTranslationY(cn.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jp jpVar = this.b;
        float c = jpVar.c();
        RectF rectF = cn.P;
        rectF.set(((getWidth() - c) / 2.0f) - cn.M(6.0f), cn.M(2.0f), ((getWidth() + c) / 2.0f) + cn.M(6.0f), cn.M(23.0f));
        canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), this.a);
        jpVar.setBounds((int) rectF.left, ((int) rectF.top) - cn.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        jpVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
