// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kw extends View implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public int d;
    public int e;
    public TL_iv.pageBlockParagraph f;

    public kw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override // mx
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.i(this.a, 18.0f, kxVar.m() + kxVar.s);
    }

    @Override // mx
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, kxVar.n() + kxVar.s);
    }

    @Override // mx
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vs8.a(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        kx kxVar = this.c;
        kp5 kp5Var = this.a;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(kp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, kp5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, kxVar));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment a;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockParagraph pageblockparagraph = this.f;
        if (pageblockparagraph != null) {
            int i4 = pageblockparagraph.level;
            kp5 kp5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                kp5Var.getClass();
                this.e = nm.M(8.0f);
                kp5Var.getClass();
                this.d = nm.M(18.0f);
            } else {
                this.e = 0;
                kp5Var.getClass();
                this.d = nm.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof TL_iv.textMath) {
                a = Layout.Alignment.ALIGN_CENTER;
            } else {
                my myVar = this.b;
                a = (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : t8b.a();
            }
            Layout.Alignment alignment = a;
            TL_iv.RichText richText = this.f.text;
            kp5 kp5Var2 = this.a;
            kx n = l.n(kp5Var2, this, null, richText, vs8.i(kp5Var2, 18.0f, size) - this.d, this.e, this.f, alignment, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = this.f.level > 0 ? vs8.D(kp5Var, 8.0f, height) : vs8.D(kp5Var, 16.0f, height);
                kx kxVar = this.c;
                kxVar.s = this.d;
                kxVar.w = this.e;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockParagraph pageblockparagraph) {
        this.f = pageblockparagraph;
        requestLayout();
    }
}
