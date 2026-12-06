// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class la7 extends View implements kvb {
    public final zn a;
    public final nvb b;
    public final ha7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public la7(Context context, int i, String str, int i2, String str2, nvb nvbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = nvbVar;
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 2, -1);
        mwb M = qwb.M(i3);
        setBackground(f0);
        qwb.j(this, f0, null, M, nvbVar);
        zn znVar = new zn(true, true, true);
        this.a = znVar;
        znVar.n(0.35f, 300L, n63.h);
        znVar.w(ul.M(16.0f));
        znVar.u(svb.w0(svb.E8, nvbVar));
        znVar.setCallback(this);
        znVar.q(!fg6.a0);
        if (fg6.a0) {
            znVar.b = 5;
        }
        float M2 = ul.M(77.0f);
        TextPaint textPaint = znVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        znVar.N = max;
        ha7 ha7Var = new ha7((byte) 0);
        d99 d99Var = new d99(i, ul.M(24.0f), ul.M(24.0f));
        ha7Var.c = d99Var;
        d99Var.N(this);
        d99Var.F(true);
        d99Var.h = true;
        d99Var.G(0);
        d99 d99Var2 = new d99(i2, ul.M(24.0f), ul.M(24.0f));
        ha7Var.d = d99Var2;
        d99Var2.N(this);
        d99Var2.F(true);
        d99Var2.h = true;
        d99Var2.G(0);
        ha7Var.e = d99Var;
        this.c = ha7Var;
        qwb.x(this, ha7Var, svb.F8, nvbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !fg6.a0;
            zn znVar = this.a;
            znVar.t(str, z3, true);
            ha7 ha7Var = this.c;
            d99 d99Var = (d99) ha7Var.d;
            d99 d99Var2 = (d99) ha7Var.c;
            ha7Var.b = z;
            if (z2) {
                ha7Var.e = z ? d99Var2 : d99Var;
                d99Var2.I(0);
                d99Var.I(0);
                ((d99) ha7Var.e).start();
            } else {
                if (z) {
                    d99Var = d99Var2;
                }
                ha7Var.e = d99Var;
                d99Var.I(d99Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(znVar.i);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.E8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = fg6.a0;
        zn znVar = this.a;
        ha7 ha7Var = this.c;
        if (z) {
            ha7Var.setBounds(getMeasuredWidth() - ul.M(41.0f), er8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - ul.M(17.0f), (ul.M(24.0f) + getMeasuredHeight()) / 2);
            znVar.setBounds(0, 0, getMeasuredWidth() - ul.M(59.0f), getMeasuredHeight());
        } else {
            ha7Var.setBounds(ul.M(17.0f), er8.E(24.0f, getMeasuredHeight(), 2), ul.M(41.0f), (ul.M(24.0f) + getMeasuredHeight()) / 2);
            znVar.setBounds(ul.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        znVar.draw(canvas);
        ha7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            zn znVar = this.a;
            if (znVar != null) {
                znVar.u(svb.w0(svb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
