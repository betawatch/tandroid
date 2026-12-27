// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sx extends View implements god, ay {
    public yx a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final xu5 e;
    public final bz f;

    public sx(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.e = xu5Var;
        this.f = bzVar;
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.a;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        return g09.i(this.e, 18.0f, yxVar.m() + yxVar.s);
    }

    @Override // ay
    public int getBoundRight() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.e, 18.0f, yxVar.n() + yxVar.s);
    }

    @Override // ay
    public int getLastLineBoundRight() {
        yx yxVar = this.a;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.e, 18.0f, yxVar.o() + yxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.a;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.a;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null || this.a == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.c, this.d);
        o.s(this.e, canvas, this, 0);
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
        yx yxVar = this.a;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, yxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sx sxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        xu5 xu5Var = this.e;
        xu5Var.getClass();
        this.c = an.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                xu5Var.getClass();
                i3 = an.M(8.0f);
                xu5Var.getClass();
                this.d = an.M(16.0f);
            } else {
                xu5Var.getClass();
                this.d = an.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            xu5 xu5Var2 = this.e;
            int i4 = g09.i(xu5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            bz bzVar = this.f;
            sxVar = this;
            yx n = o.n(xu5Var2, sxVar, null, richText, i4, 0, pageblocktitle2, (bzVar == null || !bzVar.K) ? Layout.Alignment.ALIGN_NORMAL : yib.a(), 0, this.f);
            sxVar.a = n;
            if (n != null) {
                xu5Var.getClass();
                i3 += sxVar.a.d.getHeight() + an.M(16.0f);
                yx yxVar = sxVar.a;
                yxVar.s = sxVar.c;
                yxVar.w = sxVar.d;
            }
        } else {
            sxVar = this;
            i3 = 1;
        }
        sxVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}
