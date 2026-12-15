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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nw extends View implements iwb, ax {
    public final jp5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public nw(Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.a = jp5Var;
        this.b = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return ft8.h(this.a, 18.0f, ywVar.m() + ywVar.s);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return ft8.D(this.a, 18.0f, ywVar.n() + ywVar.s);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return ft8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return ft8.a(this);
    }

    @Override // iwb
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
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        this.d = bm.M(18.0f);
        jp5Var.getClass();
        this.e = bm.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            jp5 jp5Var2 = this.a;
            int h = ft8.h(jp5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            ay ayVar = this.b;
            nwVar = this;
            yw n = o.n(jp5Var2, nwVar, null, richText, h, 0, pageblocksubheader2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : nab.a(), 0, this.b);
            nwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + nwVar.e;
                int i4 = nwVar.e;
                i3 = height + i4;
                yw ywVar = nwVar.c;
                ywVar.s = nwVar.d;
                ywVar.w = i4;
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
