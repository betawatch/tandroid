// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class tg6 extends TextView implements tqb {
    public final hg0 a;
    public final uc6 b;
    public int c;
    public final /* synthetic */ rj6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg6(rj6 rj6Var, Context context) {
        super(context);
        this.d = rj6Var;
        int i = brb.I6;
        hg0 f0 = brb.f0(brb.p1(0.1f, brb.w0(null, i, false)), 7, -1);
        this.a = f0;
        uc6 uc6Var = new uc6();
        this.b = uc6Var;
        zrb zrbVar = asb.a;
        this.c = brb.p1(0.1f, brb.w0(null, i, false));
        f0.setCallback(this);
        uc6Var.D = true;
        uc6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.Ce));
    }

    public boolean b() {
        return true;
    }

    public final void c() {
        CharSequence text;
        Layout layout = getLayout();
        if (layout == null || (text = layout.getText()) == null) {
            return;
        }
        d86 d86Var = new d86(true);
        float L = hm.L(3.0f);
        float L2 = hm.L(6.0f);
        d86Var.q = L;
        d86Var.r = L2;
        int length = text.length();
        d86Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, d86Var);
        RectF rectF = hm.P;
        rectF.set(d86Var.s, d86Var.u, d86Var.t, d86Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        uc6 uc6Var = this.b;
        uc6Var.l(d86Var);
        uc6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(brb.Ce);
        uc6Var.g(brb.p1(0.85f, themedColor), brb.p1(2.0f, themedColor), brb.p1(3.5f, themedColor), brb.p1(6.0f, themedColor));
        uc6Var.k();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float paddingTop;
        canvas.save();
        if ((getGravity() & 16) == 0 || getLayout() == null) {
            paddingTop = getPaddingTop();
        } else {
            paddingTop = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2.0f) + getPaddingTop();
        }
        canvas.translate(getPaddingLeft(), paddingTop);
        this.a.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        boolean a = a();
        uc6 uc6Var = this.b;
        if (a || uc6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            uc6Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean b = b();
        hg0 hg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            hg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            hg0Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            hg0Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            int p1 = brb.p1(0.1f, brb.w0(null, brb.I6, false));
            hg0 hg0Var = this.a;
            if (hg0Var != null && p1 != this.c) {
                brb.F1(hg0Var, p1, true);
            }
            this.c = p1;
            uc6 uc6Var = this.b;
            if (uc6Var != null) {
                int themedColor = this.d.getThemedColor(brb.Ce);
                uc6Var.g(brb.p1(0.85f, themedColor), brb.p1(2.0f, themedColor), brb.p1(3.5f, themedColor), brb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
