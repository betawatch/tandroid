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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ux extends View implements e5c, dy {
    public ay a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final ev5 e;
    public final dz f;

    public ux(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.e = ev5Var;
        this.f = dzVar;
    }

    @Override // e5c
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
        return k09.i(this.e, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.e, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.a;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.e, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return k09.a(this);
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
        ev5 ev5Var = this.e;
        ev5Var.getClass();
        this.c = cn.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                ev5Var.getClass();
                i3 = cn.M(8.0f);
                ev5Var.getClass();
                this.d = cn.M(16.0f);
            } else {
                ev5Var.getClass();
                this.d = cn.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            ev5 ev5Var2 = this.e;
            int i4 = k09.i(ev5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dz dzVar = this.f;
            uxVar = this;
            ay n = o.n(ev5Var2, uxVar, null, richText, i4, 0, pageblocktitle2, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.f);
            uxVar.a = n;
            if (n != null) {
                ev5Var.getClass();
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
