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
public final class bw extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public bw(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.d = ul.M(18.0f);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, twVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bw bwVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            bwVar = this;
            tw n = o.n(this.a, bwVar, null, pageblockrelatedarticles.title, size - ul.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            bwVar.c = n;
            if (n != null) {
                bwVar.e = ((ul.M(32.0f) - bwVar.c.d.getHeight()) / 2) + ul.M(6.0f);
            }
        } else {
            bwVar = this;
        }
        if (bwVar.c == null) {
            bwVar.setMeasuredDimension(size, 1);
            return;
        }
        bwVar.setMeasuredDimension(size, ul.M(38.0f));
        tw twVar = bwVar.c;
        twVar.s = bwVar.d;
        twVar.w = bwVar.e;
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
