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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class pg6 extends TextView implements xue {
    public final km9 a;
    public final ec6 b;
    public int c;
    public final /* synthetic */ pj6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg6(pj6 pj6Var, Context context) {
        super(context);
        this.d = pj6Var;
        int i = eve.C6;
        km9 d0 = eve.d0(eve.q1(0.1f, eve.v0(null, i, false)), 7, -1);
        this.a = d0;
        ec6 ec6Var = new ec6();
        this.b = ec6Var;
        ewe eweVar = fwe.a;
        this.c = eve.q1(0.1f, eve.v0(null, i, false));
        d0.setCallback(this);
        ec6Var.D = true;
        ec6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.we));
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
        n76 n76Var = new n76(true);
        float M = pm.M(3.0f);
        float M2 = pm.M(6.0f);
        n76Var.q = M;
        n76Var.r = M2;
        int length = text.length();
        n76Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, n76Var);
        RectF rectF = pm.P;
        rectF.set(n76Var.s, n76Var.u, n76Var.t, n76Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ec6 ec6Var = this.b;
        ec6Var.l(n76Var);
        ec6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(eve.we);
        ec6Var.g(eve.q1(0.85f, themedColor), eve.q1(2.0f, themedColor), eve.q1(3.5f, themedColor), eve.q1(6.0f, themedColor));
        ec6Var.k();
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
        ec6 ec6Var = this.b;
        if (a || ec6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            ec6Var.draw(canvas);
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
        km9 km9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            km9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            km9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            km9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // xue
    public final void updateColors() {
        try {
            int q1 = eve.q1(0.1f, eve.v0(null, eve.C6, false));
            km9 km9Var = this.a;
            if (km9Var != null && q1 != this.c) {
                eve.G1(km9Var, q1, true);
            }
            this.c = q1;
            ec6 ec6Var = this.b;
            if (ec6Var != null) {
                int themedColor = this.d.getThemedColor(eve.we);
                ec6Var.g(eve.q1(0.85f, themedColor), eve.q1(2.0f, themedColor), eve.q1(3.5f, themedColor), eve.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
