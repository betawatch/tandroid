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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j67 extends View implements xue {
    public final wo a;
    public final ave b;
    public final g67 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public j67(Context context, int i, String str, int i2, String str2, ave aveVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = aveVar;
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 2, -1);
        bwe M = fwe.M(i3);
        setBackground(d0);
        fwe.j(this, d0, null, M, aveVar);
        wo woVar = new wo(true, true, true);
        this.a = woVar;
        woVar.n(0.35f, 300L, q33.h);
        woVar.w(pm.M(16.0f));
        woVar.u(eve.u0(eve.y8, aveVar));
        woVar.setCallback(this);
        woVar.q(!md6.a0);
        if (md6.a0) {
            woVar.b = 5;
        }
        float M2 = pm.M(77.0f);
        TextPaint textPaint = woVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        woVar.N = max;
        g67 g67Var = new g67((byte) 0);
        n39 n39Var = new n39(i, pm.M(24.0f), pm.M(24.0f));
        g67Var.c = n39Var;
        n39Var.N(this);
        n39Var.F(true);
        n39Var.h = true;
        n39Var.G(0);
        n39 n39Var2 = new n39(i2, pm.M(24.0f), pm.M(24.0f));
        g67Var.d = n39Var2;
        n39Var2.N(this);
        n39Var2.F(true);
        n39Var2.h = true;
        n39Var2.G(0);
        g67Var.e = n39Var;
        this.c = g67Var;
        fwe.x(this, g67Var, eve.z8, aveVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !md6.a0;
            wo woVar = this.a;
            woVar.t(str, z3, true);
            g67 g67Var = this.c;
            n39 n39Var = (n39) g67Var.d;
            n39 n39Var2 = (n39) g67Var.c;
            g67Var.b = z;
            if (z2) {
                g67Var.e = z ? n39Var2 : n39Var;
                n39Var2.I(0);
                n39Var.I(0);
                ((n39) g67Var.e).start();
            } else {
                if (z) {
                    n39Var = n39Var2;
                }
                g67Var.e = n39Var;
                n39Var.I(n39Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(woVar.i);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = md6.a0;
        wo woVar = this.a;
        g67 g67Var = this.c;
        if (z) {
            g67Var.setBounds(getMeasuredWidth() - pm.M(41.0f), qm8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - pm.M(17.0f), (pm.M(24.0f) + getMeasuredHeight()) / 2);
            woVar.setBounds(0, 0, getMeasuredWidth() - pm.M(59.0f), getMeasuredHeight());
        } else {
            g67Var.setBounds(pm.M(17.0f), qm8.E(24.0f, getMeasuredHeight(), 2), pm.M(41.0f), (pm.M(24.0f) + getMeasuredHeight()) / 2);
            woVar.setBounds(pm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        woVar.draw(canvas);
        g67Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // xue
    public final void updateColors() {
        try {
            wo woVar = this.a;
            if (woVar != null) {
                woVar.u(eve.u0(eve.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
