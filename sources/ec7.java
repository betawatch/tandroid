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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ec7 extends View implements zxb {
    public final io a;
    public final cyb b;
    public final ac7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public ec7(Context context, int i, String str, int i2, String str2, cyb cybVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = cybVar;
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 2, -1);
        ezb M = izb.M(i3);
        setBackground(c0);
        izb.j(this, c0, null, M, cybVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.w(bm.M(16.0f));
        ioVar.u(gyb.u0(gyb.y8, cybVar));
        ioVar.setCallback(this);
        ioVar.q(!ki6.a0);
        if (ki6.a0) {
            ioVar.b = 5;
        }
        float M2 = bm.M(77.0f);
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        ioVar.N = max;
        ac7 ac7Var = new ac7((byte) 0);
        gb9 gb9Var = new gb9(i, bm.M(24.0f), bm.M(24.0f));
        ac7Var.c = gb9Var;
        gb9Var.N(this);
        gb9Var.F(true);
        gb9Var.h = true;
        gb9Var.G(0);
        gb9 gb9Var2 = new gb9(i2, bm.M(24.0f), bm.M(24.0f));
        ac7Var.d = gb9Var2;
        gb9Var2.N(this);
        gb9Var2.F(true);
        gb9Var2.h = true;
        gb9Var2.G(0);
        ac7Var.e = gb9Var;
        this.c = ac7Var;
        izb.x(this, ac7Var, gyb.z8, cybVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !ki6.a0;
            io ioVar = this.a;
            ioVar.t(str, z3, true);
            ac7 ac7Var = this.c;
            gb9 gb9Var = (gb9) ac7Var.d;
            gb9 gb9Var2 = (gb9) ac7Var.c;
            ac7Var.b = z;
            if (z2) {
                ac7Var.e = z ? gb9Var2 : gb9Var;
                gb9Var2.I(0);
                gb9Var.I(0);
                ((gb9) ac7Var.e).start();
            } else {
                if (z) {
                    gb9Var = gb9Var2;
                }
                ac7Var.e = gb9Var;
                gb9Var.I(gb9Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(ioVar.i);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ki6.a0;
        io ioVar = this.a;
        ac7 ac7Var = this.c;
        if (z) {
            ac7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), ft8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            ac7Var.setBounds(bm.M(17.0f), ft8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        ac7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            io ioVar = this.a;
            if (ioVar != null) {
                ioVar.u(gyb.u0(gyb.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
