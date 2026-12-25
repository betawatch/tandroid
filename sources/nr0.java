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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nr0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final z6c c;
    public final oqa d;
    public final t3c e;
    public final t3c f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public nr0(Context context, int i, z6c z6cVar, oqa oqaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = z6cVar;
        this.d = oqaVar;
        t3c t3cVar = new t3c(uo6.M0(2131753023, null), 14.0f, cn.o());
        this.e = t3cVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t3cVar.a();
        t3c t3cVar2 = new t3c("", 13.0f, null);
        this.f = t3cVar2;
        t3cVar2.l(4);
        t3cVar2.a();
        this.g = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = y50.e(context, R.drawable.arrow_more);
        this.h = e;
        e.setAlpha(v28.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        z6c z6cVar = this.c;
        if (d7c.h1(z6cVar)) {
            int u0 = d7c.u0(d7c.za, z6cVar);
            i = d7c.u0(d7c.Aa, z6cVar);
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
        float M = cn.M(16.0f);
        float M2 = cn.M(16.0f);
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + cn.M(17.0f));
        canvas.drawCircle(rectF.centerX(), cn.M(35.0f), cn.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - cn.M(20.0f));
        int M3 = cn.M(15.0f);
        drawable2.setBounds(centerX, M3, cn.M(40.0f) + centerX, cn.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, cn.M(70.0f));
        canvas.translate(0.0f, cn.M(14.0f));
        float centerX2 = rectF.centerX();
        t3c t3cVar = this.e;
        this.e.c(centerX2 - (t3cVar.j() / 2.0f), t3cVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, t3cVar.h());
        canvas.translate(0.0f, cn.M(4.0f));
        float centerX3 = rectF.centerX();
        t3c t3cVar2 = this.f;
        this.f.c(centerX3 - (t3cVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, t3cVar2.h());
        canvas.translate(0.0f, cn.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - cn.M(10.0f)), 0, (int) (rectF.centerX() + cn.M(10.0f)), cn.M(20.0f));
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
