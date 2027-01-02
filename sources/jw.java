// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jw extends View implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public int d;
    public int e;
    public akc f;

    public jw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
    }

    @Override // ix
    public int getBoundLeft() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        return qm8.i(this.a, 18.0f, gxVar.m() + gxVar.s);
    }

    @Override // ix
    public int getBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, gxVar.n() + gxVar.s);
    }

    @Override // ix
    public int getLastLineBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, gxVar.o() + gxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qm8.a(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        gx gxVar = this.c;
        ik5 ik5Var = this.a;
        if (gxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(ik5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, ik5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, gxVar));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment a;
        int size = View.MeasureSpec.getSize(i);
        akc akcVar = this.f;
        if (akcVar != null) {
            int i4 = akcVar.level;
            ik5 ik5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                ik5Var.getClass();
                this.e = pm.M(8.0f);
                ik5Var.getClass();
                this.d = pm.M(18.0f);
            } else {
                this.e = 0;
                ik5Var.getClass();
                this.d = pm.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof lsc) {
                a = Layout.Alignment.ALIGN_CENTER;
            } else {
                hy hyVar = this.b;
                a = (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a();
            }
            Layout.Alignment alignment = a;
            qrc qrcVar = this.f.text;
            ik5 ik5Var2 = this.a;
            gx n = l.n(ik5Var2, this, null, qrcVar, qm8.i(ik5Var2, 18.0f, size) - this.d, this.e, this.f, alignment, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = this.f.level > 0 ? qm8.D(ik5Var, 8.0f, height) : qm8.D(ik5Var, 16.0f, height);
                gx gxVar = this.c;
                gxVar.s = this.d;
                gxVar.w = this.e;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(akc akcVar) {
        this.f = akcVar;
        requestLayout();
    }
}
