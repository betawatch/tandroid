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
public final class iw extends View implements ltb, qw {
    public ow a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final an5 e;
    public final qx f;

    public iw(Activity activity, an5 an5Var, qx qxVar) {
        super(activity);
        this.e = an5Var;
        this.f = qxVar;
    }

    @Override // qw
    public int getBoundLeft() {
        ow owVar = this.a;
        if (owVar == null) {
            return -1;
        }
        return xq8.h(this.e, 18.0f, owVar.m() + owVar.s);
    }

    @Override // qw
    public int getBoundRight() {
        ow owVar = this.a;
        if (owVar == null) {
            return -1;
        }
        return xq8.C(this.e, 18.0f, owVar.n() + owVar.s);
    }

    @Override // qw
    public int getLastLineBoundRight() {
        ow owVar = this.a;
        if (owVar == null) {
            return -1;
        }
        return xq8.C(this.e, 18.0f, owVar.o() + owVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return xq8.a(this);
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        ow owVar = this.a;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.a;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.a;
        if (owVar != null) {
            owVar.h(this);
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
        ow owVar = this.a;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, owVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        iw iwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        an5 an5Var = this.e;
        an5Var.getClass();
        this.c = pl.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                an5Var.getClass();
                i3 = pl.M(8.0f);
                an5Var.getClass();
                this.d = pl.M(16.0f);
            } else {
                an5Var.getClass();
                this.d = pl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            an5 an5Var2 = this.e;
            int h = xq8.h(an5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            qx qxVar = this.f;
            iwVar = this;
            ow n = o.n(an5Var2, iwVar, null, richText, h, 0, pageblocktitle2, (qxVar == null || !qxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u7b.a(), 0, this.f);
            iwVar.a = n;
            if (n != null) {
                an5Var.getClass();
                i3 += iwVar.a.d.getHeight() + pl.M(16.0f);
                ow owVar = iwVar.a;
                owVar.s = iwVar.c;
                owVar.w = iwVar.d;
            }
        } else {
            iwVar = this;
            i3 = 1;
        }
        iwVar.setMeasuredDimension(size, i3);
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
