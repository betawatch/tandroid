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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ui6 extends TextView implements tue {
    public final rq9 a;
    public final ge6 b;
    public int c;
    public final /* synthetic */ tl6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui6(tl6 tl6Var, Context context) {
        super(context);
        this.d = tl6Var;
        int i = ave.C6;
        rq9 d0 = ave.d0(ave.q1(0.1f, ave.v0(null, i, false)), 7, -1);
        this.a = d0;
        ge6 ge6Var = new ge6();
        this.b = ge6Var;
        awe aweVar = bwe.a;
        this.c = ave.q1(0.1f, ave.v0(null, i, false));
        d0.setCallback(this);
        ge6Var.D = true;
        ge6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.we));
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
        q96 q96Var = new q96(true);
        float M = pm.M(3.0f);
        float M2 = pm.M(6.0f);
        q96Var.q = M;
        q96Var.r = M2;
        int length = text.length();
        q96Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, q96Var);
        RectF rectF = pm.P;
        rectF.set(q96Var.s, q96Var.u, q96Var.t, q96Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ge6 ge6Var = this.b;
        ge6Var.l(q96Var);
        ge6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(ave.we);
        ge6Var.g(ave.q1(0.85f, themedColor), ave.q1(2.0f, themedColor), ave.q1(3.5f, themedColor), ave.q1(6.0f, themedColor));
        ge6Var.k();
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
        ge6 ge6Var = this.b;
        if (a || ge6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            ge6Var.draw(canvas);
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
        rq9 rq9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            rq9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rq9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            rq9Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // tue
    public final void updateColors() {
        try {
            int q1 = ave.q1(0.1f, ave.v0(null, ave.C6, false));
            rq9 rq9Var = this.a;
            if (rq9Var != null && q1 != this.c) {
                ave.G1(rq9Var, q1, true);
            }
            this.c = q1;
            ge6 ge6Var = this.b;
            if (ge6Var != null) {
                int themedColor = this.d.getThemedColor(ave.we);
                ge6Var.g(ave.q1(0.85f, themedColor), ave.q1(2.0f, themedColor), ave.q1(3.5f, themedColor), ave.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
