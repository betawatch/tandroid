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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nw extends View implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public nw(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.i(this.a, 18.0f, ywVar.m() + ywVar.s);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.a, 18.0f, ywVar.n() + ywVar.s);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vu8.a(this);
    }

    @Override // pyb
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
        nw nwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        up5 up5Var = this.a;
        up5Var.getClass();
        this.d = bm.M(18.0f);
        up5Var.getClass();
        this.e = bm.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            up5 up5Var2 = this.a;
            int i4 = vu8.i(up5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            ay ayVar = this.b;
            nwVar = this;
            yw n = o.n(up5Var2, nwVar, null, richText, i4, 0, pageblocksubheader2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a(), 0, this.b);
            nwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + nwVar.e;
                int i5 = nwVar.e;
                i3 = height + i5;
                yw ywVar = nwVar.c;
                ywVar.s = nwVar.d;
                ywVar.w = i5;
            } else {
                i3 = 0;
            }
        } else {
            nwVar = this;
            i3 = 1;
        }
        nwVar.setMeasuredDimension(size, i3);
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
