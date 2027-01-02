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
public final class qw extends View implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public final int d;
    public int e;
    public fkc f;

    public qw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.d = pm.M(18.0f);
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
        if (this.f == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d, this.e);
        l.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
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
        accessibilityNodeInfo.setText(l.f(2131754852, l.g(this.a, this.b, gxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qw qwVar;
        int size = View.MeasureSpec.getSize(i);
        fkc fkcVar = this.f;
        if (fkcVar != null) {
            qwVar = this;
            gx n = l.n(this.a, qwVar, null, fkcVar.title, size - pm.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            qwVar.c = n;
            if (n != null) {
                qwVar.e = ((pm.M(32.0f) - qwVar.c.d.getHeight()) / 2) + pm.M(6.0f);
            }
        } else {
            qwVar = this;
        }
        if (qwVar.c == null) {
            qwVar.setMeasuredDimension(size, 1);
            return;
        }
        qwVar.setMeasuredDimension(size, pm.M(38.0f));
        gx gxVar = qwVar.c;
        gxVar.s = qwVar.d;
        gxVar.w = qwVar.e;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(fkc fkcVar) {
        this.f = fkcVar;
        requestLayout();
    }
}
