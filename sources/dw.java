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
public final class dw extends View implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public int d;
    public int e;
    public oic f;

    public dw(Activity activity, ik5 ik5Var, hy hyVar) {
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
        return qm8.i(this.a, 18.0f, gxVar.m() + this.d);
    }

    @Override // ix
    public int getBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, gxVar.n() + this.d);
    }

    @Override // ix
    public int getLastLineBoundRight() {
        gx gxVar = this.c;
        if (gxVar == null) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, gxVar.o() + this.d);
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
        accessibilityNodeInfo.setEnabled(true);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754858, l.g(this.a, this.b, gxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dw dwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        ik5 ik5Var = this.a;
        ik5Var.getClass();
        this.d = pm.M(18.0f);
        ik5Var.getClass();
        this.e = pm.M(8.0f);
        oic oicVar = this.f;
        if (oicVar != null) {
            qrc qrcVar = oicVar.text;
            ik5 ik5Var2 = this.a;
            int i4 = qm8.i(ik5Var2, 36.0f, size);
            oic oicVar2 = this.f;
            hy hyVar = this.b;
            dwVar = this;
            gx n = l.n(ik5Var2, dwVar, null, qrcVar, i4, 0, oicVar2, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
            dwVar.c = n;
            if (n != null) {
                ik5Var.getClass();
                i3 = dwVar.c.d.getHeight() + pm.M(16.0f);
                gx gxVar = dwVar.c;
                gxVar.s = dwVar.d;
                gxVar.w = dwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            dwVar = this;
            i3 = 1;
        }
        dwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(oic oicVar) {
        this.f = oicVar;
        requestLayout();
    }
}
