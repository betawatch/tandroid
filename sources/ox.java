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
public final class ox extends View implements god, ay {
    public final xu5 a;
    public final bz b;
    public yx c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public ox(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.a = xu5Var;
        this.b = bzVar;
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.i(this.a, 18.0f, yxVar.m() + yxVar.s);
    }

    @Override // ay
    public int getBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.a, 18.0f, yxVar.n() + yxVar.s);
    }

    @Override // ay
    public int getLastLineBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.a, 18.0f, yxVar.o() + yxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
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
        accessibilityNodeInfo.setEnabled(true);
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, yxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ox oxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        xu5 xu5Var = this.a;
        xu5Var.getClass();
        this.d = an.M(18.0f);
        xu5Var.getClass();
        this.e = an.M(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            xu5 xu5Var2 = this.a;
            int i4 = g09.i(xu5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            bz bzVar = this.b;
            oxVar = this;
            yx n = o.n(xu5Var2, oxVar, null, richText, i4, 0, pageblocksubtitle2, (bzVar == null || !bzVar.K) ? Layout.Alignment.ALIGN_NORMAL : yib.a(), 0, this.b);
            oxVar.c = n;
            if (n != null) {
                xu5Var.getClass();
                i3 = oxVar.c.d.getHeight() + an.M(16.0f);
                yx yxVar = oxVar.c;
                yxVar.s = oxVar.d;
                yxVar.w = oxVar.e;
            } else {
                i3 = 0;
            }
        } else {
            oxVar = this;
            i3 = 1;
        }
        oxVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockSubtitle pageblocksubtitle) {
        this.f = pageblocksubtitle;
        requestLayout();
    }
}
