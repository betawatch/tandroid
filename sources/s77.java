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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s77 extends View implements tqb {
    public final io a;
    public final wqb b;
    public final o77 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public s77(Context context, int i, String str, int i2, String str2, wqb wqbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = wqbVar;
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 2, -1);
        wrb M = asb.M(i3);
        setBackground(f0);
        asb.j(this, f0, null, M, wqbVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, r53.h);
        ioVar.w(hm.L(16.0f));
        ioVar.u(brb.v0(brb.E8, wqbVar));
        ioVar.setCallback(this);
        ioVar.q(!nd6.a0);
        if (nd6.a0) {
            ioVar.b = 5;
        }
        float L = hm.L(77.0f);
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + L);
        this.n = max;
        ioVar.N = max;
        o77 o77Var = new o77((byte) 0);
        q49 q49Var = new q49(i, hm.L(24.0f), hm.L(24.0f));
        o77Var.c = q49Var;
        q49Var.M(this);
        q49Var.E(true);
        q49Var.h = true;
        q49Var.F(0);
        q49 q49Var2 = new q49(i2, hm.L(24.0f), hm.L(24.0f));
        o77Var.d = q49Var2;
        q49Var2.M(this);
        q49Var2.E(true);
        q49Var2.h = true;
        q49Var2.F(0);
        o77Var.e = q49Var;
        this.c = o77Var;
        asb.x(this, o77Var, brb.F8, wqbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !nd6.a0;
            io ioVar = this.a;
            ioVar.t(str, z3, true);
            o77 o77Var = this.c;
            q49 q49Var = (q49) o77Var.d;
            q49 q49Var2 = (q49) o77Var.c;
            o77Var.b = z;
            if (z2) {
                o77Var.e = z ? q49Var2 : q49Var;
                q49Var2.H(0);
                q49Var.H(0);
                ((q49) o77Var.e).start();
            } else {
                if (z) {
                    q49Var = q49Var2;
                }
                o77Var.e = q49Var;
                q49Var.H(q49Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(ioVar.i);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.E8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = nd6.a0;
        io ioVar = this.a;
        o77 o77Var = this.c;
        if (z) {
            o77Var.setBounds(getMeasuredWidth() - hm.L(41.0f), um8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - hm.L(17.0f), (hm.L(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - hm.L(59.0f), getMeasuredHeight());
        } else {
            o77Var.setBounds(hm.L(17.0f), um8.D(24.0f, getMeasuredHeight(), 2), hm.L(41.0f), (hm.L(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(hm.L(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        o77Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            io ioVar = this.a;
            if (ioVar != null) {
                ioVar.u(brb.v0(brb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
