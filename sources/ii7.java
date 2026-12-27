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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ii7 extends View implements ypd {
    public final hp a;
    public final bqd b;
    public final ei7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public ii7(Context context, int i, String str, int i2, String str2, bqd bqdVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = bqdVar;
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 2, -1);
        drd M = hrd.M(i3);
        setBackground(d0);
        hrd.j(this, d0, null, M, bqdVar);
        hp hpVar = new hp(true, true, true);
        this.a = hpVar;
        hpVar.n(0.35f, 300L, c93.h);
        hpVar.w(an.M(16.0f));
        hpVar.u(fqd.u0(fqd.y8, bqdVar));
        hpVar.setCallback(this);
        hpVar.q(!oo6.a0);
        if (oo6.a0) {
            hpVar.b = 5;
        }
        float M2 = an.M(77.0f);
        TextPaint textPaint = hpVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        hpVar.N = max;
        ei7 ei7Var = new ei7((byte) 0);
        qi9 qi9Var = new qi9(i, an.M(24.0f), an.M(24.0f));
        ei7Var.c = qi9Var;
        qi9Var.N(this);
        qi9Var.F(true);
        qi9Var.h = true;
        qi9Var.G(0);
        qi9 qi9Var2 = new qi9(i2, an.M(24.0f), an.M(24.0f));
        ei7Var.d = qi9Var2;
        qi9Var2.N(this);
        qi9Var2.F(true);
        qi9Var2.h = true;
        qi9Var2.G(0);
        ei7Var.e = qi9Var;
        this.c = ei7Var;
        hrd.x(this, ei7Var, fqd.z8, bqdVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !oo6.a0;
            hp hpVar = this.a;
            hpVar.t(str, z3, true);
            ei7 ei7Var = this.c;
            qi9 qi9Var = (qi9) ei7Var.d;
            qi9 qi9Var2 = (qi9) ei7Var.c;
            ei7Var.b = z;
            if (z2) {
                ei7Var.e = z ? qi9Var2 : qi9Var;
                qi9Var2.I(0);
                qi9Var.I(0);
                ((qi9) ei7Var.e).start();
            } else {
                if (z) {
                    qi9Var = qi9Var2;
                }
                ei7Var.e = qi9Var;
                qi9Var.I(qi9Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(hpVar.i);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = oo6.a0;
        hp hpVar = this.a;
        ei7 ei7Var = this.c;
        if (z) {
            ei7Var.setBounds(getMeasuredWidth() - an.M(41.0f), g09.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - an.M(17.0f), (an.M(24.0f) + getMeasuredHeight()) / 2);
            hpVar.setBounds(0, 0, getMeasuredWidth() - an.M(59.0f), getMeasuredHeight());
        } else {
            ei7Var.setBounds(an.M(17.0f), g09.E(24.0f, getMeasuredHeight(), 2), an.M(41.0f), (an.M(24.0f) + getMeasuredHeight()) / 2);
            hpVar.setBounds(an.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        hpVar.draw(canvas);
        ei7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            hp hpVar = this.a;
            if (hpVar != null) {
                hpVar.u(fqd.u0(fqd.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
