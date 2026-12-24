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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class dm6 extends TextView implements h0c {
    public final tx9 a;
    public final ci6 b;
    public int c;
    public final /* synthetic */ cp6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm6(cp6 cp6Var, Context context) {
        super(context);
        this.d = cp6Var;
        int i = p0c.C6;
        tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.v0(null, i, false)), 7, -1);
        this.a = d0;
        ci6 ci6Var = new ci6();
        this.b = ci6Var;
        q1c q1cVar = r1c.a;
        this.c = p0c.p1(0.1f, p0c.v0(null, i, false));
        d0.setCallback(this);
        ci6Var.D = true;
        ci6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.we));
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
        kd6 kd6Var = new kd6(true);
        float M = bm.M(3.0f);
        float M2 = bm.M(6.0f);
        kd6Var.q = M;
        kd6Var.r = M2;
        int length = text.length();
        kd6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, kd6Var);
        RectF rectF = bm.P;
        rectF.set(kd6Var.s, kd6Var.u, kd6Var.t, kd6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ci6 ci6Var = this.b;
        ci6Var.m(kd6Var);
        ci6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(p0c.we);
        ci6Var.h(p0c.p1(0.85f, themedColor), p0c.p1(2.0f, themedColor), p0c.p1(3.5f, themedColor), p0c.p1(6.0f, themedColor));
        ci6Var.l();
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
        ci6 ci6Var = this.b;
        if (a || ci6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            ci6Var.draw(canvas);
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
        tx9 tx9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            tx9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            tx9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            tx9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int p1 = p0c.p1(0.1f, p0c.v0(null, p0c.C6, false));
            tx9 tx9Var = this.a;
            if (tx9Var != null && p1 != this.c) {
                p0c.F1(tx9Var, p1, true);
            }
            this.c = p1;
            ci6 ci6Var = this.b;
            if (ci6Var != null) {
                int themedColor = this.d.getThemedColor(p0c.we);
                ci6Var.h(p0c.p1(0.85f, themedColor), p0c.p1(2.0f, themedColor), p0c.p1(3.5f, themedColor), p0c.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
