// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class chf extends View {
    public final Paint a;
    public final uo b;
    public boolean c;

    public chf(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        uo uoVar = new uo(false, true, true);
        this.b = uoVar;
        uoVar.n(0.2f, 200L, i63.h);
        uoVar.w(nm.M(13.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.setCallback(this);
        uoVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, uoVar.i)) {
            return;
        }
        uoVar.a();
        uoVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                nu8.u(animate().translationY(nm.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), i63.h, 220L);
                return;
            }
            setTranslationY(nm.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        uo uoVar = this.b;
        float c = uoVar.c();
        RectF rectF = nm.P;
        rectF.set(((getWidth() - c) / 2.0f) - nm.M(6.0f), nm.M(2.0f), ((getWidth() + c) / 2.0f) + nm.M(6.0f), nm.M(23.0f));
        canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), this.a);
        uoVar.setBounds((int) rectF.left, ((int) rectF.top) - nm.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        uoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
