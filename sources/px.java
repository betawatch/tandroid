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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class px extends View implements l6c, dy {
    public final iv5 a;
    public final dz b;
    public ay c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public px(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return j19.i(this.a, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return j19.D(this.a, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return j19.D(this.a, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return j19.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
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
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, ayVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        px pxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        this.d = cn.M(18.0f);
        iv5Var.getClass();
        this.e = cn.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            iv5 iv5Var2 = this.a;
            int i4 = j19.i(iv5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            dz dzVar = this.b;
            pxVar = this;
            ay n = o.n(iv5Var2, pxVar, null, richText, i4, 0, pageblocksubheader2, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : ekb.a(), 0, this.b);
            pxVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + pxVar.e;
                int i5 = pxVar.e;
                i3 = height + i5;
                ay ayVar = pxVar.c;
                ayVar.s = pxVar.d;
                ayVar.w = i5;
            } else {
                i3 = 0;
            }
        } else {
            pxVar = this;
            i3 = 1;
        }
        pxVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockSubheader pageblocksubheader) {
        this.f = pageblocksubheader;
        requestLayout();
    }
}
