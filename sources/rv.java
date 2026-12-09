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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rv extends View implements oub, ax {
    public final ko5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public rv(Activity activity, ko5 ko5Var, ay ayVar) {
        super(activity);
        this.a = ko5Var;
        this.b = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return js8.h(this.a, 18.0f, ywVar.m() + ywVar.s);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return js8.C(this.a, 18.0f, ywVar.n() + ywVar.s);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return js8.C(this.a, 18.0f, ywVar.o() + ywVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return js8.a(this);
    }

    @Override // oub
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
        if (this.f == null) {
            return;
        }
        yw ywVar = this.c;
        ko5 ko5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(ko5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, ko5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, ywVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        rv rvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            ko5 ko5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                ko5Var.getClass();
                this.e = bm.M(8.0f);
                ko5Var.getClass();
                this.d = bm.M(18.0f);
            } else {
                this.e = 0;
                ko5Var.getClass();
                this.d = bm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            ko5 ko5Var2 = this.a;
            int h = js8.h(ko5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            ay ayVar = this.b;
            rvVar = this;
            yw n = o.n(ko5Var2, rvVar, null, richText, h, 0, pageblockfooter2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : z8b.a(), 0, this.b);
            rvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = rvVar.f.level > 0 ? js8.C(ko5Var, 8.0f, height) : js8.C(ko5Var, 16.0f, height);
                yw ywVar = rvVar.c;
                ywVar.s = rvVar.d;
                ywVar.w = rvVar.e;
            }
        } else {
            rvVar = this;
            i3 = 1;
        }
        rvVar.setMeasuredDimension(size, i3);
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
