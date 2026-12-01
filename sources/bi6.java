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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class bi6 extends TextView implements vsb {
    public final rf0 a;
    public final be6 b;
    public int c;
    public final /* synthetic */ yk6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi6(yk6 yk6Var, Context context) {
        super(context);
        this.d = yk6Var;
        int i = ctb.I6;
        rf0 f0 = ctb.f0(ctb.p1(0.1f, ctb.w0(null, i, false)), 7, -1);
        this.a = f0;
        be6 be6Var = new be6();
        this.b = be6Var;
        ztb ztbVar = aub.a;
        this.c = ctb.p1(0.1f, ctb.w0(null, i, false));
        f0.setCallback(this);
        be6Var.D = true;
        be6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.Ce));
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
        j96 j96Var = new j96(true);
        float M = gl.M(3.0f);
        float M2 = gl.M(6.0f);
        j96Var.q = M;
        j96Var.r = M2;
        int length = text.length();
        j96Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, j96Var);
        RectF rectF = gl.P;
        rectF.set(j96Var.s, j96Var.u, j96Var.t, j96Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        be6 be6Var = this.b;
        be6Var.l(j96Var);
        be6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(ctb.Ce);
        be6Var.g(ctb.p1(0.85f, themedColor), ctb.p1(2.0f, themedColor), ctb.p1(3.5f, themedColor), ctb.p1(6.0f, themedColor));
        be6Var.k();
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
        be6 be6Var = this.b;
        if (a || be6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            be6Var.draw(canvas);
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
        rf0 rf0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            rf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rf0Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            rf0Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int p1 = ctb.p1(0.1f, ctb.w0(null, ctb.I6, false));
            rf0 rf0Var = this.a;
            if (rf0Var != null && p1 != this.c) {
                ctb.F1(rf0Var, p1, true);
            }
            this.c = p1;
            be6 be6Var = this.b;
            if (be6Var != null) {
                int themedColor = this.d.getThemedColor(ctb.Ce);
                be6Var.g(ctb.p1(0.85f, themedColor), ctb.p1(2.0f, themedColor), ctb.p1(3.5f, themedColor), ctb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
