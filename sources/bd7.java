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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bd7 extends View implements rle {
    public final uo a;
    public final ule b;
    public final xc7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public bd7(Context context, int i, String str, int i2, String str2, ule uleVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = uleVar;
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 2, -1);
        wme M = ane.M(i3);
        setBackground(d0);
        ane.j(this, d0, null, M, uleVar);
        uo uoVar = new uo(true, true, true);
        this.a = uoVar;
        uoVar.n(0.35f, 300L, i63.h);
        uoVar.w(nm.M(16.0f));
        uoVar.u(yle.u0(yle.y8, uleVar));
        uoVar.setCallback(this);
        uoVar.q(!fj6.a0);
        if (fj6.a0) {
            uoVar.b = 5;
        }
        float M2 = nm.M(77.0f);
        TextPaint textPaint = uoVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        uoVar.N = max;
        xc7 xc7Var = new xc7((byte) 0);
        ic9 ic9Var = new ic9(i, nm.M(24.0f), nm.M(24.0f));
        xc7Var.c = ic9Var;
        ic9Var.N(this);
        ic9Var.F(true);
        ic9Var.h = true;
        ic9Var.G(0);
        ic9 ic9Var2 = new ic9(i2, nm.M(24.0f), nm.M(24.0f));
        xc7Var.d = ic9Var2;
        ic9Var2.N(this);
        ic9Var2.F(true);
        ic9Var2.h = true;
        ic9Var2.G(0);
        xc7Var.e = ic9Var;
        this.c = xc7Var;
        ane.x(this, xc7Var, yle.z8, uleVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !fj6.a0;
            uo uoVar = this.a;
            uoVar.t(str, z3, true);
            xc7 xc7Var = this.c;
            ic9 ic9Var = (ic9) xc7Var.d;
            ic9 ic9Var2 = (ic9) xc7Var.c;
            xc7Var.b = z;
            if (z2) {
                xc7Var.e = z ? ic9Var2 : ic9Var;
                ic9Var2.I(0);
                ic9Var.I(0);
                ((ic9) xc7Var.e).start();
            } else {
                if (z) {
                    ic9Var = ic9Var2;
                }
                xc7Var.e = ic9Var;
                ic9Var.I(ic9Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(uoVar.i);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = fj6.a0;
        uo uoVar = this.a;
        xc7 xc7Var = this.c;
        if (z) {
            xc7Var.setBounds(getMeasuredWidth() - nm.M(41.0f), nu8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - nm.M(17.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(0, 0, getMeasuredWidth() - nm.M(59.0f), getMeasuredHeight());
        } else {
            xc7Var.setBounds(nm.M(17.0f), nu8.E(24.0f, getMeasuredHeight(), 2), nm.M(41.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(nm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        uoVar.draw(canvas);
        xc7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // rle
    public final void updateColors() {
        try {
            uo uoVar = this.a;
            if (uoVar != null) {
                uoVar.u(yle.u0(yle.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
