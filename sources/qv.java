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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qv extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public qv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override // zw
    public int getBoundLeft() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.h(this.a, 18.0f, xwVar.m() + xwVar.s);
    }

    @Override // zw
    public int getBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.a, 18.0f, xwVar.n() + xwVar.s);
    }

    @Override // zw
    public int getLastLineBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.a, 18.0f, xwVar.o() + xwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        xw xwVar = this.c;
        jo5 jo5Var = this.a;
        if (xwVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(jo5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, jo5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754860, o.g(this.a, this.b, xwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qv qvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            jo5 jo5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                jo5Var.getClass();
                this.e = am.M(8.0f);
                jo5Var.getClass();
                this.d = am.M(18.0f);
            } else {
                this.e = 0;
                jo5Var.getClass();
                this.d = am.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            jo5 jo5Var2 = this.a;
            int h = zr8.h(jo5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            zx zxVar = this.b;
            qvVar = this;
            xw n = o.n(jo5Var2, qvVar, null, richText, h, 0, pageblockfooter2, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
            qvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = qvVar.f.level > 0 ? zr8.C(jo5Var, 8.0f, height) : zr8.C(jo5Var, 16.0f, height);
                xw xwVar = qvVar.c;
                xwVar.s = qvVar.d;
                xwVar.w = qvVar.e;
            }
        } else {
            qvVar = this;
            i3 = 1;
        }
        qvVar.setMeasuredDimension(size, i3);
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
