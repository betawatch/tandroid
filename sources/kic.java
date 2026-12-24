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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class kic extends View {
    public final cd9 a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final b61 e;
    public boolean f;
    public final gn h;

    public kic(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new b61(this);
        a73 a73Var = a73.h;
        this.h = new gn(this, 0L, 240L, a73Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(2.66f));
        paint.setShadowLayer(bm.O(3.0f), 0.0f, bm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        cd9 cd9Var = new cd9(R.raw.group_pip_delete_icon, bm.M(48.0f), bm.M(48.0f), true, null);
        this.a = cd9Var;
        cd9Var.N(this);
        cd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        cd9Var.h = true;
        cd9Var.L(0);
        cd9Var.F(true);
        cd9Var.start();
        io ioVar = new io(true, true, false);
        this.b = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.N = bm.q.x;
        ioVar.w(bm.M(14.0f));
        ioVar.u(-1);
        ioVar.s(bm.O(1.33f), bm.M(1.0f), TLObject.FLAG_30);
        ioVar.t(wi6.M0(2131743422, null), true, true);
        ioVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(wi6.M0((z || z2) ? 2131743421 : 2131743422, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        cd9 cd9Var = this.a;
        if (z3) {
            if (cd9Var.b0 > 34) {
                cd9Var.J(0, false, false);
            }
            cd9Var.L(33);
            cd9Var.start();
        } else {
            cd9Var.L(z2 ? 66 : 0);
            cd9Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * bm.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = bm.M(48.0f) / 2.0f;
        cd9 cd9Var = this.a;
        cd9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        cd9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        io ioVar = this.b;
        ioVar.setBounds(0, (int) (height + M + bm.M(7.0f)), width2, height2);
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, bm.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
