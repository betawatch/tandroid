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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class lm6 extends TextView implements rle {
    public final qw9 a;
    public final uh6 b;
    public int c;
    public final /* synthetic */ kp6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm6(kp6 kp6Var, Context context) {
        super(context);
        this.d = kp6Var;
        int i = yle.C6;
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.v0(null, i, false)), 7, -1);
        this.a = d0;
        uh6 uh6Var = new uh6();
        this.b = uh6Var;
        zme zmeVar = ane.a;
        this.c = yle.q1(0.1f, yle.v0(null, i, false));
        d0.setCallback(this);
        uh6Var.D = true;
        uh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.we));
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
        ed6 ed6Var = new ed6(true);
        float M = nm.M(3.0f);
        float M2 = nm.M(6.0f);
        ed6Var.q = M;
        ed6Var.r = M2;
        int length = text.length();
        ed6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ed6Var);
        RectF rectF = nm.P;
        rectF.set(ed6Var.s, ed6Var.u, ed6Var.t, ed6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        uh6 uh6Var = this.b;
        uh6Var.l(ed6Var);
        uh6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(yle.we);
        uh6Var.g(yle.q1(0.85f, themedColor), yle.q1(2.0f, themedColor), yle.q1(3.5f, themedColor), yle.q1(6.0f, themedColor));
        uh6Var.k();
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
        uh6 uh6Var = this.b;
        if (a || uh6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            uh6Var.draw(canvas);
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
        qw9 qw9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            qw9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            qw9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            qw9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // rle
    public final void updateColors() {
        try {
            int q1 = yle.q1(0.1f, yle.v0(null, yle.C6, false));
            qw9 qw9Var = this.a;
            if (qw9Var != null && q1 != this.c) {
                yle.G1(qw9Var, q1, true);
            }
            this.c = q1;
            uh6 uh6Var = this.b;
            if (uh6Var != null) {
                int themedColor = this.d.getThemedColor(yle.we);
                uh6Var.g(yle.q1(0.85f, themedColor), yle.q1(2.0f, themedColor), yle.q1(3.5f, themedColor), yle.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
