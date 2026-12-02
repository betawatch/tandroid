// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class qlc extends View {
    public final Paint a;
    public final gn b;
    public boolean c;

    public qlc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        paint.setColor(TLObject.FLAG_31);
        gn gnVar = new gn(false, true, true);
        this.b = gnVar;
        gnVar.n(0.2f, 200L, q53.h);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(this);
        gnVar.b = 1;
        StringBuilder sb = new StringBuilder(8);
        sb.append("00:00:00");
        if (TextUtils.equals(sb, gnVar.i)) {
            return;
        }
        gnVar.a();
        gnVar.t(sb, false, true);
    }

    public final void a(boolean z) {
        if (this.c || !z) {
            this.c = false;
            animate().cancel();
            if (z) {
                zo8.t(animate().translationY(gl.M(6.0f)).alpha(0.0f).scaleX(0.8f).scaleY(0.8f), q53.h, 220L);
                return;
            }
            setTranslationY(gl.M(6.0f));
            setScaleX(0.8f);
            setScaleY(0.8f);
            setAlpha(0.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gn gnVar = this.b;
        float c = gnVar.c();
        RectF rectF = gl.P;
        rectF.set(((getWidth() - c) / 2.0f) - gl.M(6.0f), gl.M(2.0f), ((getWidth() + c) / 2.0f) + gl.M(6.0f), gl.M(23.0f));
        canvas.drawRoundRect(rectF, gl.M(5.0f), gl.M(5.0f), this.a);
        gnVar.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(25.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || super.verifyDrawable(drawable);
    }
}
