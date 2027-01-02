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
public final class cw extends View implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public int d;
    public int e;
    public ljc f;

    public cw(Activity activity, ik5 ik5Var, hy hyVar) {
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
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754860, l.g(this.a, this.b, gxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        ljc ljcVar = this.f;
        if (ljcVar != null) {
            int i4 = ljcVar.level;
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
            qrc qrcVar = this.f.text;
            ik5 ik5Var2 = this.a;
            int i5 = qm8.i(ik5Var2, 36.0f, size) - this.d;
            ljc ljcVar2 = this.f;
            hy hyVar = this.b;
            cwVar = this;
            gx n = l.n(ik5Var2, cwVar, null, qrcVar, i5, 0, ljcVar2, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
            cwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = cwVar.f.level > 0 ? qm8.D(ik5Var, 8.0f, height) : qm8.D(ik5Var, 16.0f, height);
                gx gxVar = cwVar.c;
                gxVar.s = cwVar.d;
                gxVar.w = cwVar.e;
            }
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(ljc ljcVar) {
        this.f = ljcVar;
        requestLayout();
    }
}
