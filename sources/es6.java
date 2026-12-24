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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class es6 extends TextView implements e8c {
    public final l4a a;
    public final do6 b;
    public int c;
    public final /* synthetic */ ev6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es6(ev6 ev6Var, Context context) {
        super(context);
        this.d = ev6Var;
        int i = l8c.C6;
        l4a d0 = l8c.d0(l8c.q1(0.1f, l8c.v0(null, i, false)), 7, -1);
        this.a = d0;
        do6 do6Var = new do6();
        this.b = do6Var;
        m9c m9cVar = n9c.a;
        this.c = l8c.q1(0.1f, l8c.v0(null, i, false));
        d0.setCallback(this);
        do6Var.D = true;
        do6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.we));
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
        lj6 lj6Var = new lj6(true);
        float M = cn.M(3.0f);
        float M2 = cn.M(6.0f);
        lj6Var.q = M;
        lj6Var.r = M2;
        int length = text.length();
        lj6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, lj6Var);
        RectF rectF = cn.P;
        rectF.set(lj6Var.s, lj6Var.u, lj6Var.t, lj6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        do6 do6Var = this.b;
        do6Var.m(lj6Var);
        do6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(l8c.we);
        do6Var.h(l8c.q1(0.85f, themedColor), l8c.q1(2.0f, themedColor), l8c.q1(3.5f, themedColor), l8c.q1(6.0f, themedColor));
        do6Var.l();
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
        do6 do6Var = this.b;
        if (a || do6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            do6Var.draw(canvas);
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
        l4a l4aVar = this.a;
        if (b && motionEvent.getAction() == 0) {
            l4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            l4aVar.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            l4aVar.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int q1 = l8c.q1(0.1f, l8c.v0(null, l8c.C6, false));
            l4a l4aVar = this.a;
            if (l4aVar != null && q1 != this.c) {
                l8c.G1(l4aVar, q1, true);
            }
            this.c = q1;
            do6 do6Var = this.b;
            if (do6Var != null) {
                int themedColor = this.d.getThemedColor(l8c.we);
                do6Var.h(l8c.q1(0.85f, themedColor), l8c.q1(2.0f, themedColor), l8c.q1(3.5f, themedColor), l8c.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
