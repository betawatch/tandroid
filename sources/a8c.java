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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a8c extends View {
    public final j49 a;
    public final gn b;
    public final Paint c;
    public final Paint d;
    public final w41 e;
    public boolean f;
    public final lm h;

    public a8c(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new w41(this);
        t43 t43Var = t43.h;
        this.h = new lm(this, 0L, 240L, t43Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(2.66f));
        paint.setShadowLayer(gl.O(3.0f), 0.0f, gl.M(1.66f), 805306368);
        paint2.setColor(855638016);
        j49 j49Var = new j49(R.raw.group_pip_delete_icon, gl.M(48.0f), gl.M(48.0f), true, null);
        this.a = j49Var;
        j49Var.M(this);
        j49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        j49Var.h = true;
        j49Var.K(0);
        j49Var.E(true);
        j49Var.start();
        gn gnVar = new gn(true, true, false);
        this.b = gnVar;
        gnVar.n(0.3f, 250L, t43Var);
        gnVar.N = gl.q.x;
        gnVar.w(gl.M(14.0f));
        gnVar.u(-1);
        gnVar.s(gl.O(1.33f), gl.M(1.0f), TLObject.FLAG_30);
        gnVar.t(sc6.M0(2131743592, null), true, true);
        gnVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(sc6.M0((z || z2) ? 2131743591 : 2131743592, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        j49 j49Var = this.a;
        if (z3) {
            if (j49Var.b0 > 34) {
                j49Var.I(0, false, false);
            }
            j49Var.K(33);
            j49Var.start();
        } else {
            j49Var.K(z2 ? 66 : 0);
            j49Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = gl.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * gl.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = gl.M(48.0f) / 2.0f;
        j49 j49Var = this.a;
        j49Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        j49Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        gn gnVar = this.b;
        gnVar.setBounds(0, (int) (height + M + gl.M(7.0f)), width2, height2);
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, gl.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
