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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hv extends View implements ltb, qw {
    public final an5 a;
    public final qx b;
    public ow c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public hv(Activity activity, an5 an5Var, qx qxVar) {
        super(activity);
        this.a = an5Var;
        this.b = qxVar;
    }

    @Override // qw
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return xq8.h(this.a, 18.0f, owVar.m() + owVar.s);
    }

    @Override // qw
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return xq8.C(this.a, 18.0f, owVar.n() + owVar.s);
    }

    @Override // qw
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return xq8.C(this.a, 18.0f, owVar.o() + owVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return xq8.a(this);
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        ow owVar = this.c;
        an5 an5Var = this.a;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(an5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, an5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, owVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        hv hvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            an5 an5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                an5Var.getClass();
                this.e = pl.M(8.0f);
                an5Var.getClass();
                this.d = pl.M(18.0f);
            } else {
                this.e = 0;
                an5Var.getClass();
                this.d = pl.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            an5 an5Var2 = this.a;
            int h = xq8.h(an5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            qx qxVar = this.b;
            hvVar = this;
            ow n = o.n(an5Var2, hvVar, null, richText, h, 0, pageblockfooter2, (qxVar == null || !qxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u7b.a(), 0, this.b);
            hvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = hvVar.f.level > 0 ? xq8.C(an5Var, 8.0f, height) : xq8.C(an5Var, 16.0f, height);
                ow owVar = hvVar.c;
                owVar.s = hvVar.d;
                owVar.w = hvVar.e;
            }
        } else {
            hvVar = this;
            i3 = 1;
        }
        hvVar.setMeasuredDimension(size, i3);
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
