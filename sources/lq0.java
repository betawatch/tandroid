// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lq0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final wie c;
    public final dha d;
    public final qfe e;
    public final qfe f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public lq0(Context context, int i, wie wieVar, dha dhaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = wieVar;
        this.d = dhaVar;
        qfe qfeVar = new qfe(ki6.M0(2131753023, null), 14.0f, nm.o());
        this.e = qfeVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qfeVar.a();
        qfe qfeVar2 = new qfe("", 13.0f, null);
        this.f = qfeVar2;
        qfeVar2.l(4);
        qfeVar2.a();
        this.g = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = h50.e(context, R.drawable.arrow_more);
        this.h = e;
        e.setAlpha(yv7.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        wie wieVar = this.c;
        if (aje.h1(wieVar)) {
            int u0 = aje.u0(aje.za, wieVar);
            i = aje.u0(aje.Aa, wieVar);
            i2 = u0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.l;
        Drawable drawable = this.h;
        Drawable drawable2 = this.g;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.l = i;
            int i4 = this.l;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.l, mode));
        }
        float M = nm.M(16.0f);
        float M2 = nm.M(16.0f);
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + nm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), nm.M(35.0f), nm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - nm.M(20.0f));
        int M3 = nm.M(15.0f);
        drawable2.setBounds(centerX, M3, nm.M(40.0f) + centerX, nm.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, nm.M(70.0f));
        canvas.translate(0.0f, nm.M(14.0f));
        float centerX2 = rectF.centerX();
        qfe qfeVar = this.e;
        this.e.c(centerX2 - (qfeVar.j() / 2.0f), qfeVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, qfeVar.h());
        canvas.translate(0.0f, nm.M(4.0f));
        float centerX3 = rectF.centerX();
        qfe qfeVar2 = this.f;
        this.f.c(centerX3 - (qfeVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, qfeVar2.h());
        canvas.translate(0.0f, nm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - nm.M(10.0f)), 0, (int) (rectF.centerX() + nm.M(10.0f)), nm.M(20.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
