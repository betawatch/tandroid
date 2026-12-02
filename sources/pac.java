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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class pac extends View {
    public final t69 a;
    public final gn b;
    public final Paint c;
    public final Paint d;
    public final h51 e;
    public boolean f;
    public final lm h;

    public pac(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new h51(this);
        q53 q53Var = q53.h;
        this.h = new lm(this, 0L, 240L, q53Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(2.66f));
        paint.setShadowLayer(gl.O(3.0f), 0.0f, gl.M(1.66f), 805306368);
        paint2.setColor(855638016);
        t69 t69Var = new t69(R.raw.group_pip_delete_icon, gl.M(48.0f), gl.M(48.0f), true, null);
        this.a = t69Var;
        t69Var.M(this);
        t69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        t69Var.h = true;
        t69Var.K(0);
        t69Var.E(true);
        t69Var.start();
        gn gnVar = new gn(true, true, false);
        this.b = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.N = gl.q.x;
        gnVar.w(gl.M(14.0f));
        gnVar.u(-1);
        gnVar.s(gl.O(1.33f), gl.M(1.0f), TLObject.FLAG_30);
        gnVar.t(ue6.M0(2131743587, null), true, true);
        gnVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(ue6.M0((z || z2) ? 2131743586 : 2131743587, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        t69 t69Var = this.a;
        if (z3) {
            if (t69Var.b0 > 34) {
                t69Var.I(0, false, false);
            }
            t69Var.K(33);
            t69Var.start();
        } else {
            t69Var.K(z2 ? 66 : 0);
            t69Var.start();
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
        t69 t69Var = this.a;
        t69Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        t69Var.draw(canvas);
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
