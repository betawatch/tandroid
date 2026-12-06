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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ov extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public ov(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override // vw
    public int getBoundLeft() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        return er8.h(this.a, 18.0f, twVar.m() + twVar.s);
    }

    @Override // vw
    public int getBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        return er8.C(this.a, 18.0f, twVar.n() + twVar.s);
    }

    @Override // vw
    public int getLastLineBoundRight() {
        tw twVar = this.c;
        if (twVar == null) {
            return -1;
        }
        return er8.C(this.a, 18.0f, twVar.o() + twVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return er8.a(this);
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.e, this.f);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, twVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ov ovVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.e = ul.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = ul.M(16.0f);
                i3 = ul.M(8.0f);
            } else {
                this.f = ul.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            gn5 gn5Var2 = this.a;
            int h = er8.h(gn5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            vx vxVar = this.b;
            ovVar = this;
            tw n = o.n(gn5Var2, ovVar, null, richText, h, i4, pageblockkicker2, (vxVar == null || !vxVar.H) ? Layout.Alignment.ALIGN_NORMAL : d8b.a(), 0, this.b);
            ovVar.c = n;
            if (n != null) {
                gn5Var.getClass();
                i3 += ovVar.c.d.getHeight() + ul.M(16.0f);
                tw twVar = ovVar.c;
                twVar.s = ovVar.e;
                twVar.w = ovVar.f;
            }
        } else {
            ovVar = this;
            i3 = 1;
        }
        ovVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}
