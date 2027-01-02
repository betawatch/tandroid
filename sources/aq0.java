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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aq0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final ave c;
    public final d8a d;
    public final tre e;
    public final tre f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public aq0(Context context, int i, ave aveVar, d8a d8aVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = aveVar;
        this.d = d8aVar;
        tre treVar = new tre(md6.M0(2131753023, null), 14.0f, pm.o());
        this.e = treVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        treVar.a();
        tre treVar2 = new tre("", 13.0f, null);
        this.f = treVar2;
        treVar2.l(4);
        treVar2.a();
        this.g = context.getResources().getDrawable(R.drawable.filled_topic_new_24).mutate();
        Drawable e = b50.e(context, R.drawable.arrow_more);
        this.h = e;
        e.setAlpha(jq7.i2);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        ave aveVar = this.c;
        if (eve.h1(aveVar)) {
            int u0 = eve.u0(eve.za, aveVar);
            i = eve.u0(eve.Aa, aveVar);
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
        float M = pm.M(16.0f);
        float M2 = pm.M(16.0f);
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, M, M2, b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + pm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), pm.M(35.0f), pm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - pm.M(20.0f));
        int M3 = pm.M(15.0f);
        drawable2.setBounds(centerX, M3, pm.M(40.0f) + centerX, pm.M(40.0f) + M3);
        drawable2.draw(canvas);
        canvas.translate(0.0f, pm.M(70.0f));
        canvas.translate(0.0f, pm.M(14.0f));
        float centerX2 = rectF.centerX();
        tre treVar = this.e;
        this.e.c(centerX2 - (treVar.j() / 2.0f), treVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, treVar.h());
        canvas.translate(0.0f, pm.M(4.0f));
        float centerX3 = rectF.centerX();
        tre treVar2 = this.f;
        this.f.c(centerX3 - (treVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, treVar2.h());
        canvas.translate(0.0f, pm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - pm.M(10.0f)), 0, (int) (rectF.centerX() + pm.M(10.0f)), pm.M(20.0f));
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
