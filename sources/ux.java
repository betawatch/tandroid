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
public final class ux extends View implements l6c, dy {
    public ay a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final iv5 e;
    public final dz f;

    public ux(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.e = iv5Var;
        this.f = dzVar;
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.a;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        return j19.i(this.e, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        return j19.D(this.e, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        return j19.D(this.e, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return j19.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.a;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.a;
        if (ayVar != null) {
            ayVar.h(this);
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
        ay ayVar = this.a;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, ayVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ux uxVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        iv5 iv5Var = this.e;
        iv5Var.getClass();
        this.c = cn.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                iv5Var.getClass();
                i3 = cn.M(8.0f);
                iv5Var.getClass();
                this.d = cn.M(16.0f);
            } else {
                iv5Var.getClass();
                this.d = cn.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            iv5 iv5Var2 = this.e;
            int i4 = j19.i(iv5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dz dzVar = this.f;
            uxVar = this;
            ay n = o.n(iv5Var2, uxVar, null, richText, i4, 0, pageblocktitle2, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : ekb.a(), 0, this.f);
            uxVar.a = n;
            if (n != null) {
                iv5Var.getClass();
                i3 += uxVar.a.d.getHeight() + cn.M(16.0f);
                ay ayVar = uxVar.a;
                ayVar.s = uxVar.c;
                ayVar.w = uxVar.d;
            }
        } else {
            uxVar = this;
            i3 = 1;
        }
        uxVar.setMeasuredDimension(size, i3);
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
