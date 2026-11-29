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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class k8c extends View {
    public final q49 a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final v51 e;
    public boolean f;
    public final mn h;

    public k8c(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new v51(this);
        r53 r53Var = r53.h;
        this.h = new mn(this, 0L, 240L, r53Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.N(2.66f));
        paint.setShadowLayer(hm.N(3.0f), 0.0f, hm.L(1.66f), 805306368);
        paint2.setColor(855638016);
        q49 q49Var = new q49(R.raw.group_pip_delete_icon, hm.L(48.0f), hm.L(48.0f), true, null);
        this.a = q49Var;
        q49Var.M(this);
        q49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        q49Var.h = true;
        q49Var.K(0);
        q49Var.E(true);
        q49Var.start();
        io ioVar = new io(true, true, false);
        this.b = ioVar;
        ioVar.n(0.3f, 250L, r53Var);
        ioVar.N = hm.q.x;
        ioVar.w(hm.L(14.0f));
        ioVar.u(-1);
        ioVar.s(hm.N(1.33f), hm.L(1.0f), TLObject.FLAG_30);
        ioVar.t(nd6.M0(2131743568, null), true, true);
        ioVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(nd6.M0((z || z2) ? 2131743567 : 2131743568, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        q49 q49Var = this.a;
        if (z3) {
            if (q49Var.b0 > 34) {
                q49Var.I(0, false, false);
            }
            q49Var.K(33);
            q49Var.start();
        } else {
            q49Var.K(z2 ? 66 : 0);
            q49Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float L = hm.L(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * hm.L(3.0f)) + L;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float L2 = hm.L(48.0f) / 2.0f;
        q49 q49Var = this.a;
        q49Var.setBounds((int) (width - L2), (int) (height - L2), (int) (width + L2), (int) (L2 + height));
        q49Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        io ioVar = this.b;
        ioVar.setBounds(0, (int) (height + L + hm.L(7.0f)), width2, height2);
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, hm.L(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
