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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iw extends View implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public iw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.d = cm.M(18.0f);
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override // cx
    public int getBoundLeft() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        return wz8.h(this.a, 18.0f, axVar.m() + axVar.s);
    }

    @Override // cx
    public int getBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        return wz8.D(this.a, 18.0f, axVar.n() + axVar.s);
    }

    @Override // cx
    public int getLastLineBoundRight() {
        ax axVar = this.c;
        if (axVar == null) {
            return -1;
        }
        return wz8.D(this.a, 18.0f, axVar.o() + axVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return wz8.a(this);
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d, this.e);
        o.s(this.a, canvas, this, 0);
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
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, axVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        iw iwVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            iwVar = this;
            ax n = o.n(this.a, iwVar, null, pageblockrelatedarticles.title, size - cm.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            iwVar.c = n;
            if (n != null) {
                iwVar.e = ((cm.M(32.0f) - iwVar.c.d.getHeight()) / 2) + cm.M(6.0f);
            }
        } else {
            iwVar = this;
        }
        if (iwVar.c == null) {
            iwVar.setMeasuredDimension(size, 1);
            return;
        }
        iwVar.setMeasuredDimension(size, cm.M(38.0f));
        ax axVar = iwVar.c;
        axVar.s = iwVar.d;
        axVar.w = iwVar.e;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockRelatedArticles pageblockrelatedarticles) {
        this.f = pageblockrelatedarticles;
        requestLayout();
    }
}
