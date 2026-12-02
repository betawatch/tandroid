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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gv extends View implements yrb, pw {
    public final sm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public gv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
    }

    @Override // pw
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.h(this.a, 18.0f, nwVar.m() + nwVar.s);
    }

    @Override // pw
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, nwVar.n() + nwVar.s);
    }

    @Override // pw
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        nw nwVar = this.c;
        sm5 sm5Var = this.a;
        if (nwVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(sm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, sm5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, nwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        gv gvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            sm5 sm5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                sm5Var.getClass();
                this.e = ol.M(8.0f);
                sm5Var.getClass();
                this.d = ol.M(18.0f);
            } else {
                this.e = 0;
                sm5Var.getClass();
                this.d = ol.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            sm5 sm5Var2 = this.a;
            int h = op8.h(sm5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            px pxVar = this.b;
            gvVar = this;
            nw n = o.n(sm5Var2, gvVar, null, richText, h, 0, pageblockfooter2, (pxVar == null || !pxVar.H) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), 0, this.b);
            gvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = gvVar.f.level > 0 ? op8.C(sm5Var, 8.0f, height) : op8.C(sm5Var, 16.0f, height);
                nw nwVar = gvVar.c;
                nwVar.s = gvVar.d;
                nwVar.w = gvVar.e;
            }
        } else {
            gvVar = this;
            i3 = 1;
        }
        gvVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockFooter pageblockfooter) {
        this.f = pageblockfooter;
        requestLayout();
    }
}
