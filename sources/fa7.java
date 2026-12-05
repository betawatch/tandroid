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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fa7 extends View implements evb {
    public final un a;
    public final hvb b;
    public final ba7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public fa7(Context context, int i, String str, int i2, String str2, hvb hvbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = hvbVar;
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 2, -1);
        fwb M = jwb.M(i3);
        setBackground(f0);
        jwb.j(this, f0, null, M, hvbVar);
        un unVar = new un(true, true, true);
        this.a = unVar;
        unVar.n(0.35f, 300L, j63.h);
        unVar.w(pl.M(16.0f));
        unVar.u(lvb.v0(lvb.E8, hvbVar));
        unVar.setCallback(this);
        unVar.q(!ag6.a0);
        if (ag6.a0) {
            unVar.b = 5;
        }
        float M2 = pl.M(77.0f);
        TextPaint textPaint = unVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        unVar.N = max;
        ba7 ba7Var = new ba7((byte) 0);
        u89 u89Var = new u89(i, pl.M(24.0f), pl.M(24.0f));
        ba7Var.c = u89Var;
        u89Var.N(this);
        u89Var.F(true);
        u89Var.h = true;
        u89Var.G(0);
        u89 u89Var2 = new u89(i2, pl.M(24.0f), pl.M(24.0f));
        ba7Var.d = u89Var2;
        u89Var2.N(this);
        u89Var2.F(true);
        u89Var2.h = true;
        u89Var2.G(0);
        ba7Var.e = u89Var;
        this.c = ba7Var;
        jwb.x(this, ba7Var, lvb.F8, hvbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !ag6.a0;
            un unVar = this.a;
            unVar.t(str, z3, true);
            ba7 ba7Var = this.c;
            u89 u89Var = (u89) ba7Var.d;
            u89 u89Var2 = (u89) ba7Var.c;
            ba7Var.b = z;
            if (z2) {
                ba7Var.e = z ? u89Var2 : u89Var;
                u89Var2.I(0);
                u89Var.I(0);
                ((u89) ba7Var.e).start();
            } else {
                if (z) {
                    u89Var = u89Var2;
                }
                ba7Var.e = u89Var;
                u89Var.I(u89Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(unVar.i);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.E8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ag6.a0;
        un unVar = this.a;
        ba7 ba7Var = this.c;
        if (z) {
            ba7Var.setBounds(getMeasuredWidth() - pl.M(41.0f), xq8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - pl.M(17.0f), (pl.M(24.0f) + getMeasuredHeight()) / 2);
            unVar.setBounds(0, 0, getMeasuredWidth() - pl.M(59.0f), getMeasuredHeight());
        } else {
            ba7Var.setBounds(pl.M(17.0f), xq8.D(24.0f, getMeasuredHeight(), 2), pl.M(41.0f), (pl.M(24.0f) + getMeasuredHeight()) / 2);
            unVar.setBounds(pl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        unVar.draw(canvas);
        ba7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // evb
    public final void updateColors() {
        try {
            un unVar = this.a;
            if (unVar != null) {
                unVar.u(lvb.v0(lvb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
