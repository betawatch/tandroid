// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class i8e extends View {
    public final qi9 a;
    public final hp b;
    public final Paint c;
    public final Paint d;
    public final o71 e;
    public boolean f;
    public final go h;

    public i8e(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new o71(this);
        c93 c93Var = c93.h;
        this.h = new go(this, 0L, 240L, c93Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.O(2.66f));
        paint.setShadowLayer(an.O(3.0f), 0.0f, an.M(1.66f), 805306368);
        paint2.setColor(855638016);
        qi9 qi9Var = new qi9(R.raw.group_pip_delete_icon, an.M(48.0f), an.M(48.0f), true, null);
        this.a = qi9Var;
        qi9Var.N(this);
        qi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        qi9Var.h = true;
        qi9Var.L(0);
        qi9Var.F(true);
        qi9Var.start();
        hp hpVar = new hp(true, true, false);
        this.b = hpVar;
        hpVar.n(0.3f, 250L, c93Var);
        hpVar.N = an.q.x;
        hpVar.w(an.M(14.0f));
        hpVar.u(-1);
        hpVar.s(an.O(1.33f), an.M(1.0f), TLObject.FLAG_30);
        hpVar.t(oo6.M0(2131743394, null), true, true);
        hpVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(oo6.M0((z || z2) ? 2131743393 : 2131743394, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        qi9 qi9Var = this.a;
        if (z3) {
            if (qi9Var.e0 > 34) {
                qi9Var.J(0, false, false);
            }
            qi9Var.L(33);
            qi9Var.start();
        } else {
            qi9Var.L(z2 ? 66 : 0);
            qi9Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = an.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * an.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = an.M(48.0f) / 2.0f;
        qi9 qi9Var = this.a;
        qi9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        qi9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        hp hpVar = this.b;
        hpVar.setBounds(0, (int) (height + M + an.M(7.0f)), width2, height2);
        hpVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, an.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
