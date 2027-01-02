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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class oy7 extends View {
    public final int a;
    public final RectF b;
    public final wo c;
    public final my7 d;
    public final ArrayList e;
    public final int[] f;
    public final ArrayList h;
    public float n;
    public ValueAnimator r;
    public boolean s;

    public oy7(Context context, int i) {
        super(context);
        this.b = new RectF();
        q33 q33Var = q33.f;
        wo woVar = new wo(false, false, false);
        this.c = woVar;
        this.e = new ArrayList();
        this.f = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.h = new ArrayList();
        this.s = true;
        this.a = i;
        woVar.setCallback(this);
        woVar.r(false, true);
        woVar.w(pm.M(40.0f));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.s(pm.M(12.0f), pm.M(3.5f), 0);
        woVar.N = pm.q.x;
        woVar.u(-1);
        woVar.b = 17;
        this.d = new my7(this, (byte) 0);
    }

    public final void a(float f, my7 my7Var) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            this.r = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new x46(this, (byte) 11));
        this.r.addListener(new al4(this, f, my7Var, (byte) 2));
        this.r.setInterpolator(q33.h);
        this.r.setDuration(320L);
        this.r.start();
    }

    public final void b() {
        this.s = true;
        pm.r(this.d);
        this.c.t("", true, true);
        invalidate();
        a(0.0f, new my7(this, (byte) 1));
    }

    public final void c(py7 py7Var) {
        this.b.set(py7Var.getX() - getX(), py7Var.getY() - getY(), (py7Var.getX() - getX()) + py7Var.getWidth(), (py7Var.getY() - getY()) + py7Var.getHeight());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        int i;
        oy7 oy7Var = this;
        Canvas canvas2 = canvas;
        float f3 = 1.0f;
        float V1 = pm.V1(1.0f, 1.8f, oy7Var.n);
        float f4 = 90.0f;
        int M = (int) (pm.M(90.0f) * V1);
        boolean z = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = oy7Var.e;
            int size = arrayList.size();
            f = 255.0f;
            f2 = 2.0f;
            rectF = oy7Var.b;
            if (i2 >= size) {
                break;
            }
            n39 n39Var = (n39) arrayList.get(i2);
            if (n39Var.e0 >= n39Var.e[0]) {
                arrayList.remove(i2);
                i2--;
            } else {
                float f5 = M / 2.0f;
                n39Var.setBounds((int) (((pm.M(15.0f) * V1) + rectF.left) - f5), (int) (rectF.centerY() - f5), (int) sr2.i(pm.M(15.0f), V1, rectF.left, f5), (int) (rectF.centerY() + f5));
                n39Var.setAlpha((int) (oy7Var.n * 255.0f));
                n39Var.draw(canvas2);
            }
            i2++;
        }
        float centerX = rectF.centerX();
        float M2 = rectF.top - pm.M(1.0f);
        canvas2.save();
        canvas2.translate(centerX, M2);
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = oy7Var.h;
            if (i3 >= arrayList2.size()) {
                canvas2.restore();
                return;
            }
            ny7 ny7Var = (ny7) arrayList2.get(i3);
            float f6 = ny7Var.c;
            float f7 = ny7Var.b;
            ImageReceiver imageReceiver = ny7Var.f;
            float f8 = ny7Var.i.f(z, f3);
            float e = ny7Var.j.e(ny7Var.h);
            float f9 = f4;
            float M3 = pm.M(23.0f) + ny7Var.g.c;
            float M4 = pm.M(18.0f);
            float f10 = f;
            float f11 = f2;
            float f12 = f3;
            float V12 = pm.V1(0.0f, pm.V1(f3, 0.0f, e), Utilities.l(Math.min(pm.B1(f8, f3, 0.85f), pm.B1(f8, 0.0f, 0.12f))));
            Paint paint = ny7Var.e;
            int i4 = (int) (V12 * f10);
            paint.setAlpha(i4);
            n39 n39Var2 = ny7Var.d;
            if (n39Var2 != null) {
                n39Var2.setAlpha(i4);
            }
            imageReceiver.setAlpha(V12);
            canvas2.save();
            double d = f8;
            float sin = (float) Math.sin(Math.pow(d, 0.44999998807907104d) * 3.141592653589793d * 3.0d);
            float f13 = (f7 * f11) - f12;
            canvas2.translate(pm.M(4.0f) * f13, 0.0f);
            float f14 = 1.5f * ((f6 * f11) - f12);
            canvas2.rotate(f14);
            int i5 = i3;
            canvas2.translate(0.0f, ((float) Math.pow(d, 0.800000011920929d)) * (-pm.M(200.0f)));
            canvas2.translate(pm.M(5.0f) * sin * ((float) Math.pow(d, 0.5d)), 0.0f);
            canvas2.rotate(((float) (Math.sin((Math.pow(d, 0.44999998807907104d) - 0.15000000596046448d) * 3.141592653589793d * 3.0d) * Utilities.l((float) Math.pow(d, 0.20000000298023224d)))) * (-6.0f));
            float V13 = pm.V1(0.4f, f12, V12);
            canvas2.scale(V13, V13);
            canvas2.translate((-M3) / f11, (-M4) / f11);
            float f15 = M4 / f11;
            canvas2.drawRoundRect(0.0f, 0.0f, M3, M4, f15, f15, paint);
            imageReceiver.g(canvas2);
            Canvas canvas3 = canvas2;
            ny7Var.g.c(pm.M(18.0f), f15, V12, -1, canvas3);
            canvas2 = canvas3;
            canvas2.restore();
            if (n39Var2 != null) {
                canvas2.save();
                canvas2.translate(pm.M(4.0f) * f13, 0.0f);
                canvas2.rotate(f14);
                canvas2.translate(0.0f, (-pm.M(200.0f)) * ((float) Math.pow(d, 0.800000011920929d)));
                canvas2.translate(sin * pm.M(5.0f) * ((float) Math.pow(d, 0.5d)), 0.0f);
                int M5 = pm.M(f9);
                int i6 = (-M5) / 2;
                int i7 = M5 / 2;
                n39Var2.setBounds(i6, pm.M(8.0f) + i6, i7, pm.M(8.0f) + i7);
                n39Var2.draw(canvas2);
                canvas2.restore();
            }
            if (f8 >= 1.0f || e >= 1.0f) {
                ((ny7) arrayList2.get(i5)).f.J();
                arrayList2.remove(i5);
                i = i5 - 1;
            } else {
                i = i5;
            }
            i3 = i + 1;
            oy7Var = this;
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
