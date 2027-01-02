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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class rcf extends View {
    public final n39 a;
    public final wo b;
    public final Paint c;
    public final Paint d;
    public final u51 e;
    public boolean f;
    public final un h;

    public rcf(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new u51(this);
        q33 q33Var = q33.h;
        this.h = new un(this, 0L, 240L, q33Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.O(2.66f));
        paint.setShadowLayer(pm.O(3.0f), 0.0f, pm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        n39 n39Var = new n39(R.raw.group_pip_delete_icon, pm.M(48.0f), pm.M(48.0f), true, null);
        this.a = n39Var;
        n39Var.N(this);
        n39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        n39Var.h = true;
        n39Var.L(0);
        n39Var.F(true);
        n39Var.start();
        wo woVar = new wo(true, true, false);
        this.b = woVar;
        woVar.n(0.3f, 250L, q33Var);
        woVar.N = pm.q.x;
        woVar.w(pm.M(14.0f));
        woVar.u(-1);
        woVar.s(pm.O(1.33f), pm.M(1.0f), TLObject.FLAG_30);
        woVar.t(md6.M0(2131743296, null), true, true);
        woVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(md6.M0((z || z2) ? 2131743295 : 2131743296, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        n39 n39Var = this.a;
        if (z3) {
            if (n39Var.e0 > 34) {
                n39Var.J(0, false, false);
            }
            n39Var.L(33);
            n39Var.start();
        } else {
            n39Var.L(z2 ? 66 : 0);
            n39Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = pm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * pm.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = pm.M(48.0f) / 2.0f;
        n39 n39Var = this.a;
        n39Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        n39Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        wo woVar = this.b;
        woVar.setBounds(0, (int) (height + M + pm.M(7.0f)), width2, height2);
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, pm.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
