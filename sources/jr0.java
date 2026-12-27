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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jr0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final bqd c;
    public final hqa d;
    public final vmd e;
    public final vmd f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public jr0(Context context, int i, bqd bqdVar, hqa hqaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = bqdVar;
        this.d = hqaVar;
        vmd vmdVar = new vmd(oo6.M0(2131753023, null), 14.0f, an.o());
        this.e = vmdVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vmdVar.a();
        vmd vmdVar2 = new vmd("", 13.0f, null);
        this.f = vmdVar2;
        vmdVar2.l(4);
        vmdVar2.a();
        this.g = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = w50.e(context, R.drawable.arrow_more);
        this.h = e;
        e.setAlpha(q28.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        bqd bqdVar = this.c;
        if (fqd.h1(bqdVar)) {
            int u0 = fqd.u0(fqd.za, bqdVar);
            i = fqd.u0(fqd.Aa, bqdVar);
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
        float M = an.M(16.0f);
        float M2 = an.M(16.0f);
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + an.M(17.0f));
        canvas.drawCircle(rectF.centerX(), an.M(35.0f), an.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - an.M(20.0f));
        int M3 = an.M(15.0f);
        drawable2.setBounds(centerX, M3, an.M(40.0f) + centerX, an.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, an.M(70.0f));
        canvas.translate(0.0f, an.M(14.0f));
        float centerX2 = rectF.centerX();
        vmd vmdVar = this.e;
        this.e.c(centerX2 - (vmdVar.j() / 2.0f), vmdVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, vmdVar.h());
        canvas.translate(0.0f, an.M(4.0f));
        float centerX3 = rectF.centerX();
        vmd vmdVar2 = this.f;
        this.f.c(centerX3 - (vmdVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, vmdVar2.h());
        canvas.translate(0.0f, an.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - an.M(10.0f)), 0, (int) (rectF.centerX() + an.M(10.0f)), an.M(20.0f));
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
