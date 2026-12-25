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
public final class ix extends View implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public ix(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.d = cn.M(18.0f);
        this.a = ev5Var;
        this.b = dzVar;
    }

    @Override // e5c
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
        return k09.i(this.a, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return k09.a(this);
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
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, ayVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ix ixVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            ixVar = this;
            ay n = o.n(this.a, ixVar, null, pageblockrelatedarticles.title, size - cn.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            ixVar.c = n;
            if (n != null) {
                ixVar.e = ((cn.M(32.0f) - ixVar.c.d.getHeight()) / 2) + cn.M(6.0f);
            }
        } else {
            ixVar = this;
        }
        if (ixVar.c == null) {
            ixVar.setMeasuredDimension(size, 1);
            return;
        }
        ixVar.setMeasuredDimension(size, cn.M(38.0f));
        ay ayVar = ixVar.c;
        ayVar.s = ixVar.d;
        ayVar.w = ixVar.e;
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
