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
public final class ax extends View implements ete, ix {
    public gx a;
    public mkc b;
    public int c;
    public int d;
    public final ik5 e;
    public final hy f;

    public ax(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.e = ik5Var;
        this.f = hyVar;
    }

    @Override // ix
    public int getBoundLeft() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        return qm8.i(this.e, 18.0f, gxVar.m() + gxVar.s);
    }

    @Override // ix
    public int getBoundRight() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.e, 18.0f, gxVar.n() + gxVar.s);
    }

    @Override // ix
    public int getLastLineBoundRight() {
        gx gxVar = this.a;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.e, 18.0f, gxVar.o() + gxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qm8.a(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.a;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.a;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.a;
        if (gxVar != null) {
            gxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null || this.a == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.c, this.d);
        l.s(this.e, canvas, this, 0);
        this.a.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        gx gxVar = this.a;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754848, l.g(this.e, this.f, gxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ax axVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        ik5 ik5Var = this.e;
        ik5Var.getClass();
        this.c = pm.M(18.0f);
        mkc mkcVar = this.b;
        if (mkcVar != null) {
            if (mkcVar.first) {
                ik5Var.getClass();
                i3 = pm.M(8.0f);
                ik5Var.getClass();
                this.d = pm.M(16.0f);
            } else {
                ik5Var.getClass();
                this.d = pm.M(8.0f);
                i3 = 0;
            }
            qrc qrcVar = this.b.text;
            ik5 ik5Var2 = this.e;
            int i4 = qm8.i(ik5Var2, 36.0f, size);
            mkc mkcVar2 = this.b;
            hy hyVar = this.f;
            axVar = this;
            gx n = l.n(ik5Var2, axVar, null, qrcVar, i4, 0, mkcVar2, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.f);
            axVar.a = n;
            if (n != null) {
                ik5Var.getClass();
                i3 += axVar.a.d.getHeight() + pm.M(16.0f);
                gx gxVar = axVar.a;
                gxVar.s = axVar.c;
                gxVar.w = axVar.d;
            }
        } else {
            axVar = this;
            i3 = 1;
        }
        axVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(mkc mkcVar) {
        this.b = mkcVar;
        requestLayout();
    }
}
