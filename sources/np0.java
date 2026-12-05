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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class np0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final hvb c;
    public final asb d;
    public final asb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public np0(int i, hvb hvbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = hvbVar;
        asb asbVar = new asb(ag6.M0(2131753053, null), 14.0f, pl.o());
        this.d = asbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        asbVar.a();
        asb asbVar2 = new asb("", 13.0f, null);
        this.e = asbVar2;
        asbVar2.l(4);
        asbVar2.a();
        this.f = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = a10.e(context, R.drawable.arrow_more);
        this.g = e;
        e.setAlpha(rt7.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        hvb hvbVar = this.c;
        if (lvb.g1(hvbVar)) {
            int v0 = lvb.v0(lvb.Fa, hvbVar);
            i = lvb.v0(lvb.Ga, hvbVar);
            i2 = v0;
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
        Paint U0 = lvb.U0("paintChatActionBackground", hvbVar);
        float M = pl.M(16.0f);
        float M2 = pl.M(16.0f);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, U0);
        if (hvbVar != null ? hvbVar.h() : lvb.b1()) {
            canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), lvb.U0("paintChatActionBackgroundDarken", hvbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + pl.M(17.0f));
        canvas.drawCircle(rectF.centerX(), pl.M(35.0f), pl.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - pl.M(20.0f));
        int M3 = pl.M(15.0f);
        drawable2.setBounds(centerX, M3, pl.M(40.0f) + centerX, pl.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, pl.M(70.0f));
        canvas.translate(0.0f, pl.M(14.0f));
        float centerX2 = rectF.centerX();
        asb asbVar = this.d;
        this.d.c(centerX2 - (asbVar.j() / 2.0f), asbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, asbVar.h());
        canvas.translate(0.0f, pl.M(4.0f));
        float centerX3 = rectF.centerX();
        asb asbVar2 = this.e;
        this.e.c(centerX3 - (asbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, asbVar2.h());
        canvas.translate(0.0f, pl.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - pl.M(10.0f)), 0, (int) (rectF.centerX() + pl.M(10.0f)), pl.M(20.0f));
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
