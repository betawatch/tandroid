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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class kfc extends View {
    public final ab9 a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final e61 e;
    public boolean f;
    public final gn h;

    public kfc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new e61(this);
        f73 f73Var = f73.h;
        this.h = new gn(this, 0L, 240L, f73Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(2.66f));
        paint.setShadowLayer(bm.O(3.0f), 0.0f, bm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        ab9 ab9Var = new ab9(R.raw.group_pip_delete_icon, bm.M(48.0f), bm.M(48.0f), true, null);
        this.a = ab9Var;
        ab9Var.N(this);
        ab9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        ab9Var.h = true;
        ab9Var.L(0);
        ab9Var.F(true);
        ab9Var.start();
        io ioVar = new io(true, true, false);
        this.b = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.N = bm.q.x;
        ioVar.w(bm.M(14.0f));
        ioVar.u(-1);
        ioVar.s(bm.O(1.33f), bm.M(1.0f), TLObject.FLAG_30);
        ioVar.t(fi6.M0(2131743503, null), true, true);
        ioVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(fi6.M0((z || z2) ? 2131743502 : 2131743503, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        ab9 ab9Var = this.a;
        if (z3) {
            if (ab9Var.b0 > 34) {
                ab9Var.J(0, false, false);
            }
            ab9Var.L(33);
            ab9Var.start();
        } else {
            ab9Var.L(z2 ? 66 : 0);
            ab9Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * bm.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = bm.M(48.0f) / 2.0f;
        ab9 ab9Var = this.a;
        ab9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        ab9Var.draw(canvas);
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
