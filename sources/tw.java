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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tw extends View implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public tw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.i(this.a, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return k09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        ay ayVar = this.c;
        ev5 ev5Var = this.a;
        if (ayVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(ev5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, ev5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, ayVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tw twVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            ev5 ev5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                ev5Var.getClass();
                this.e = cn.M(8.0f);
                ev5Var.getClass();
                this.d = cn.M(18.0f);
            } else {
                this.e = 0;
                ev5Var.getClass();
                this.d = cn.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            ev5 ev5Var2 = this.a;
            int i5 = k09.i(ev5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            dz dzVar = this.b;
            twVar = this;
            ay n = o.n(ev5Var2, twVar, null, richText, i5, 0, pageblockfooter2, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.b);
            twVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = twVar.f.level > 0 ? k09.D(ev5Var, 8.0f, height) : k09.D(ev5Var, 16.0f, height);
                ay ayVar = twVar.c;
                ayVar.s = twVar.d;
                ayVar.w = twVar.e;
            }
        } else {
            twVar = this;
            i3 = 1;
        }
        twVar.setMeasuredDimension(size, i3);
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
