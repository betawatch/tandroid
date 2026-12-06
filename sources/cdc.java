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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cdc extends View {
    public final d99 a;
    public final zn b;
    public final Paint c;
    public final Paint d;
    public final z51 e;
    public boolean f;
    public final zm h;

    public cdc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new z51(this);
        n63 n63Var = n63.h;
        this.h = new zm(this, 0L, 240L, n63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.O(2.66f));
        paint.setShadowLayer(ul.O(3.0f), 0.0f, ul.M(1.66f), 805306368);
        paint2.setColor(855638016);
        d99 d99Var = new d99(R.raw.group_pip_delete_icon, ul.M(48.0f), ul.M(48.0f), true, null);
        this.a = d99Var;
        d99Var.N(this);
        d99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        d99Var.h = true;
        d99Var.L(0);
        d99Var.F(true);
        d99Var.start();
        zn znVar = new zn(true, true, false);
        this.b = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.N = ul.q.x;
        znVar.w(ul.M(14.0f));
        znVar.u(-1);
        znVar.s(ul.O(1.33f), ul.M(1.0f), TLObject.FLAG_30);
        znVar.t(fg6.M0(2131743542, null), true, true);
        znVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(fg6.M0((z || z2) ? 2131743541 : 2131743542, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        d99 d99Var = this.a;
        if (z3) {
            if (d99Var.b0 > 34) {
                d99Var.J(0, false, false);
            }
            d99Var.L(33);
            d99Var.start();
        } else {
            d99Var.L(z2 ? 66 : 0);
            d99Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = ul.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * ul.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = ul.M(48.0f) / 2.0f;
        d99 d99Var = this.a;
        d99Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        d99Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        zn znVar = this.b;
        znVar.setBounds(0, (int) (height + M + ul.M(7.0f)), width2, height2);
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, ul.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
