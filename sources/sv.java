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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sv extends View implements gwb, ax {
    public final hp5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.PageBlock f;

    public sv(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.a = hp5Var;
        this.b = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return dt8.h(this.a, 18.0f, ywVar.m() + this.d);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return dt8.D(this.a, 18.0f, ywVar.n() + this.d);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return dt8.D(this.a, 18.0f, ywVar.o() + this.d);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return dt8.a(this);
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, ywVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sv svVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        hp5 hp5Var = this.a;
        hp5Var.getClass();
        this.d = bm.M(18.0f);
        hp5Var.getClass();
        this.e = bm.M(8.0f);
        TL_iv.PageBlock pageBlock = this.f;
        if (pageBlock != null) {
            TL_iv.RichText richText = pageBlock.text;
            hp5 hp5Var2 = this.a;
            int h = dt8.h(hp5Var2, 36.0f, size);
            TL_iv.PageBlock pageBlock2 = this.f;
            ay ayVar = this.b;
            svVar = this;
            yw n = o.n(hp5Var2, svVar, null, richText, h, 0, pageBlock2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : lab.a(), 0, this.b);
            svVar.c = n;
            if (n != null) {
                hp5Var.getClass();
                i3 = svVar.c.d.getHeight() + bm.M(16.0f);
                yw ywVar = svVar.c;
                ywVar.s = svVar.d;
                ywVar.w = svVar.e;
            } else {
                i3 = 0;
            }
        } else {
            svVar = this;
            i3 = 1;
        }
        svVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.f = pageBlock;
        requestLayout();
    }
}
