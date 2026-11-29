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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rw extends View implements bpb, dx {
    public final rk5 a;
    public final ey b;
    public bx c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubtitle f;

    public rw(Activity activity, rk5 rk5Var, ey eyVar) {
        super(activity);
        this.a = rk5Var;
        this.b = eyVar;
    }

    @Override // dx
    public int getBoundLeft() {
        bx bxVar = this.c;
        if (bxVar == null) {
            return -1;
        }
        return um8.h(this.a, 18.0f, bxVar.k() + bxVar.s);
    }

    @Override // dx
    public int getBoundRight() {
        bx bxVar = this.c;
        if (bxVar == null) {
            return -1;
        }
        return um8.C(this.a, 18.0f, bxVar.l() + bxVar.s);
    }

    @Override // dx
    public int getLastLineBoundRight() {
        bx bxVar = this.c;
        if (bxVar == null) {
            return -1;
        }
        return um8.C(this.a, 18.0f, bxVar.m() + bxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return um8.a(this);
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        bx bxVar = this.c;
        if (bxVar != null) {
            arrayList.add(bxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.i(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.f(this);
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
        bx bxVar = this.c;
        if (bxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, bxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        rw rwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        rk5 rk5Var = this.a;
        rk5Var.getClass();
        this.d = hm.L(18.0f);
        rk5Var.getClass();
        this.e = hm.L(8.0f);
        TL_iv.pageBlockSubtitle pageblocksubtitle = this.f;
        if (pageblocksubtitle != null) {
            TL_iv.RichText richText = pageblocksubtitle.text;
            rk5 rk5Var2 = this.a;
            int h = um8.h(rk5Var2, 36.0f, size);
            TL_iv.pageBlockSubtitle pageblocksubtitle2 = this.f;
            ey eyVar = this.b;
            rwVar = this;
            bx n = o.n(rk5Var2, rwVar, null, richText, h, 0, pageblocksubtitle2, (eyVar == null || !eyVar.H) ? Layout.Alignment.ALIGN_NORMAL : i3b.a(), 0, this.b);
            rwVar.c = n;
            if (n != null) {
                rk5Var.getClass();
                i3 = rwVar.c.d.getHeight() + hm.L(16.0f);
                bx bxVar = rwVar.c;
                bxVar.s = rwVar.d;
                bxVar.w = rwVar.e;
            } else {
                i3 = 0;
            }
        } else {
            rwVar = this;
            i3 = 1;
        }
        rwVar.setMeasuredDimension(size, i3);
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
