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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final nvb c;
    public final hsb d;
    public final hsb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public sp0(int i, nvb nvbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = nvbVar;
        hsb hsbVar = new hsb(fg6.M0(2131753054, null), 14.0f, ul.o());
        this.d = hsbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        hsb hsbVar2 = new hsb("", 13.0f, null);
        this.e = hsbVar2;
        hsbVar2.l(4);
        hsbVar2.a();
        this.f = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = f10.e(context, R.drawable.arrow_more);
        this.g = e;
        e.setAlpha(yt7.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        nvb nvbVar = this.c;
        if (svb.i1(nvbVar)) {
            int w0 = svb.w0(svb.Fa, nvbVar);
            i = svb.w0(svb.Ga, nvbVar);
            i2 = w0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.k;
        Drawable drawable = this.g;
        Drawable drawable2 = this.f;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.k = i;
            int i4 = this.k;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.k, mode));
        }
        Paint V0 = svb.V0("paintChatActionBackground", nvbVar);
        float M = ul.M(16.0f);
        float M2 = ul.M(16.0f);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, V0);
        if (nvbVar != null ? nvbVar.h() : svb.d1()) {
            canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), svb.V0("paintChatActionBackgroundDarken", nvbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + ul.M(17.0f));
        canvas.drawCircle(rectF.centerX(), ul.M(35.0f), ul.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - ul.M(20.0f));
        int M3 = ul.M(15.0f);
        drawable2.setBounds(centerX, M3, ul.M(40.0f) + centerX, ul.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, ul.M(70.0f));
        canvas.translate(0.0f, ul.M(14.0f));
        float centerX2 = rectF.centerX();
        hsb hsbVar = this.d;
        this.d.c(centerX2 - (hsbVar.j() / 2.0f), hsbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, hsbVar.h());
        canvas.translate(0.0f, ul.M(4.0f));
        float centerX3 = rectF.centerX();
        hsb hsbVar2 = this.e;
        this.e.c(centerX3 - (hsbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, hsbVar2.h());
        canvas.translate(0.0f, ul.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - ul.M(10.0f)), 0, (int) (rectF.centerX() + ul.M(10.0f)), ul.M(20.0f));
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
