// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class oa8 extends View {
    public final int a;
    public final RectF b;
    public final hp c;
    public final ma8 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public oa8(Context context, int i) {
        super(context);
        this.b = new RectF();
        c93 c93Var = c93.f;
        hp hpVar = new hp(false, false, false);
        this.c = hpVar;
        this.e = new ArrayList();
        this.f = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        hpVar.setCallback(this);
        hpVar.r(false, true);
        hpVar.w(an.M(40.0f));
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.s(an.M(12.0f), an.M(3.5f), 0);
        hpVar.N = an.q.x;
        hpVar.u(-1);
        hpVar.b = 17;
        this.d = new ma8(this, (byte) 0);
    }

    public final void a(float f, ma8 ma8Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new jg6(this, (byte) 11));
        this.r.addListener(new ct4(this, f, ma8Var, (byte) 2));
        this.r.setInterpolator(c93.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        an.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new ma8(this, (byte) 1));
    }

    public final void c(pa8 pa8Var) {
        this.b.set(pa8Var.getX() - getX(), pa8Var.getY() - getY(), (pa8Var.getX() - getX()) + pa8Var.getWidth(), (pa8Var.getY() - getY()) + pa8Var.getHeight());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        oa8 oa8Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = an.V1(1.0f, 1.8f, oa8Var.n);
        float f4 = 90.0f;
        int M = (int) (an.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = oa8Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = oa8Var.b;
            if (i2 >= size) {
                break;
            }
            qi9 qi9Var = (qi9) arrayList.get(i2);
            if (qi9Var.e0 >= qi9Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                qi9Var.setBounds((int) (((an.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) rw2.i(an.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                qi9Var.setAlpha((int) (oa8Var.n * 255.0f));
                qi9Var.draw(canvas2);
            }
            i2++;
        }
        float centerX = rectF.centerX();
        float M2 = rectF.top - an.M(1.0f);
        canvas2.save();
        canvas2.translate(centerX, M2);
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = oa8Var.h;
            if (i3 >= arrayList2.size()) {
                canvas2.restore();
                return;
            }
            na8 na8Var = (na8) arrayList2.get(i3);
            float f6 = na8Var.c;
            float f7 = na8Var.b;
            ImageReceiver imageReceiver = na8Var.f;
            float f8 = na8Var.i.f(z, f3);
            float e = na8Var.j.e(na8Var.h);
            float f9 = f4;
            float M3 = an.M(23.0f) + na8Var.g.c;
            float M4 = an.M(18.0f);
            float f10 = f;
            float f11 = f2;
            float f12 = f3;
            float V12 = an.V1(0.0f, an.V1(f3, 0.0f, e), Utilities.l(Math.min(an.B1(f8, f3, 0.85f), an.B1(f8, 0.0f, 0.12f))));
            Paint paint = na8Var.e;
            int i4 = (int) (V12 * f10);
            paint.setAlpha(i4);
            qi9 qi9Var2 = na8Var.d;
            if (qi9Var2 != null) {
                qi9Var2.setAlpha(i4);
            }
            imageReceiver.setAlpha(V12);
            canvas2.save();
            double d = f8;
            float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
            float f13 = (f7 * f11) - f12;
            canvas2.translate(an.M(4.0f) * f13, 0.0f);
            float f14 = 1.5f * ((f6 * f11) - f12);
            canvas2.rotate(f14);
            int i5 = i3;
            canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-an.M(200.0f)));
            canvas2.translate(an.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
            canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
            float V13 = an.V1(0.4f, f12, V12);
            canvas2.scale(V13, V13);
            canvas2.translate((-M3) / f11, (-M4) / f11);
            float f15 = M4 / f11;
            canvas2.drawRoundRect(0.0f, 0.0f, M3, M4, f15, f15, paint);
            imageReceiver.g(canvas2);
            Canvas canvas3 = canvas2;
            na8Var.g.c(an.M(18.0f), f15, V12, -1, canvas3);
            canvas2 = canvas3;
            canvas2.restore();
            if (qi9Var2 != null) {
                canvas2.save();
                canvas2.translate(an.M(4.0f) * f13, 0.0f);
                canvas2.rotate(f14);
                canvas2.translate(0.0f, (-an.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                canvas2.translate(sin * an.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                int M5 = an.M(f9);
                int i6 = (-M5) / 2;
                int i7 = M5 / 2;
                qi9Var2.setBounds(i6, an.M(8.0f) + i6, i7, an.M(8.0f) + i7);
                qi9Var2.draw(canvas2);
                canvas2.restore();
            }
            if (f8 >= 1.0f || e >= 1.0f) {
                ((na8) arrayList2.get(i5)).f.J();
                arrayList2.remove(i5);
                i = i5 - 1;
            } else {
                i = i5;
            }
            i3 = i + 1;
            oa8Var = this;
            f4 = f9;
            f = f10;
            f2 = f11;
            f3 = 1.0f;
            z = false;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.c || super.verifyDrawable(drawable);
    }
}
