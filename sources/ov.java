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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ov extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public int d;
    public int e;
    public TL_iv.pageBlockParagraph f;

    public ov(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override // qw
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.h(this.a, 18.0f, owVar.m() + owVar.s);
    }

    @Override // qw
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, owVar.n() + owVar.s);
    }

    @Override // qw
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, owVar.o() + owVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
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
        tm5 tm5Var = this.a;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(tm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, tm5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, owVar));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment a;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockParagraph pageblockparagraph = this.f;
        if (pageblockparagraph != null) {
            int i4 = pageblockparagraph.level;
            tm5 tm5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                tm5Var.getClass();
                this.e = pl.M(8.0f);
                tm5Var.getClass();
                this.d = pl.M(18.0f);
            } else {
                this.e = 0;
                tm5Var.getClass();
                this.d = pl.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof TL_iv.textMath) {
                a = Layout.Alignment.ALIGN_CENTER;
            } else {
                qx qxVar = this.b;
                a = (qxVar == null || !qxVar.H) ? Layout.Alignment.ALIGN_NORMAL : g6b.a();
            }
            Layout.Alignment alignment = a;
            TL_iv.RichText richText = this.f.text;
            tm5 tm5Var2 = this.a;
            ow n = o.n(tm5Var2, this, null, richText, op8.h(tm5Var2, 18.0f, size) - this.d, this.e, this.f, alignment, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = this.f.level > 0 ? op8.C(tm5Var, 8.0f, height) : op8.C(tm5Var, 16.0f, height);
                ow owVar = this.c;
                owVar.s = this.d;
                owVar.w = this.e;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockParagraph pageblockparagraph) {
        this.f = pageblockparagraph;
        requestLayout();
    }
}
