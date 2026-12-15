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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class nl6 extends TextView implements vxb {
    public final wv9 a;
    public final nh6 b;
    public int c;
    public final /* synthetic */ ko6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl6(ko6 ko6Var, Context context) {
        super(context);
        this.d = ko6Var;
        int i = cyb.C6;
        wv9 c0 = cyb.c0(cyb.p1(0.1f, cyb.v0(null, i, false)), 7, -1);
        this.a = c0;
        nh6 nh6Var = new nh6();
        this.b = nh6Var;
        dzb dzbVar = ezb.a;
        this.c = cyb.p1(0.1f, cyb.v0(null, i, false));
        c0.setCallback(this);
        nh6Var.D = true;
        nh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.we));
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
        vc6 vc6Var = new vc6(true);
        float M = bm.M(3.0f);
        float M2 = bm.M(6.0f);
        vc6Var.q = M;
        vc6Var.r = M2;
        int length = text.length();
        vc6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, vc6Var);
        RectF rectF = bm.P;
        rectF.set(vc6Var.s, vc6Var.u, vc6Var.t, vc6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        nh6 nh6Var = this.b;
        nh6Var.m(vc6Var);
        nh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(cyb.we);
        nh6Var.h(cyb.p1(0.85f, themedColor), cyb.p1(2.0f, themedColor), cyb.p1(3.5f, themedColor), cyb.p1(6.0f, themedColor));
        nh6Var.l();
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
        nh6 nh6Var = this.b;
        if (a || nh6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            nh6Var.draw(canvas);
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
        wv9 wv9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            wv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            wv9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            wv9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // vxb
    public final void updateColors() {
        try {
            int p1 = cyb.p1(0.1f, cyb.v0(null, cyb.C6, false));
            wv9 wv9Var = this.a;
            if (wv9Var != null && p1 != this.c) {
                cyb.F1(wv9Var, p1, true);
            }
            this.c = p1;
            nh6 nh6Var = this.b;
            if (nh6Var != null) {
                int themedColor = this.d.getThemedColor(cyb.we);
                nh6Var.h(cyb.p1(0.85f, themedColor), cyb.p1(2.0f, themedColor), cyb.p1(3.5f, themedColor), cyb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
