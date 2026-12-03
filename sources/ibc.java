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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ibc extends View {
    public final l79 a;
    public final tn b;
    public final Paint c;
    public final Paint d;
    public final t51 e;
    public boolean f;
    public final tm h;

    public ibc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new t51(this);
        j63 j63Var = j63.h;
        this.h = new tm(this, 0L, 240L, j63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.O(2.66f));
        paint.setShadowLayer(ol.O(3.0f), 0.0f, ol.M(1.66f), 805306368);
        paint2.setColor(855638016);
        l79 l79Var = new l79(R.raw.group_pip_delete_icon, ol.M(48.0f), ol.M(48.0f), true, null);
        this.a = l79Var;
        l79Var.M(this);
        l79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        l79Var.h = true;
        l79Var.K(0);
        l79Var.E(true);
        l79Var.start();
        tn tnVar = new tn(true, true, false);
        this.b = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.N = ol.q.x;
        tnVar.w(ol.M(14.0f));
        tnVar.u(-1);
        tnVar.s(ol.O(1.33f), ol.M(1.0f), TLObject.FLAG_30);
        tnVar.t(pf6.M0(2131743586, null), true, true);
        tnVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(pf6.M0((z || z2) ? 2131743585 : 2131743586, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        l79 l79Var = this.a;
        if (z3) {
            if (l79Var.b0 > 34) {
                l79Var.I(0, false, false);
            }
            l79Var.K(33);
            l79Var.start();
        } else {
            l79Var.K(z2 ? 66 : 0);
            l79Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = ol.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * ol.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = ol.M(48.0f) / 2.0f;
        l79 l79Var = this.a;
        l79Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        l79Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        tn tnVar = this.b;
        tnVar.setBounds(0, (int) (height + M + ol.M(7.0f)), width2, height2);
        tnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, ol.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
