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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dw extends View implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public int d;
    public int e;
    public TL_iv.pageBlockFooter f;

    public dw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
    }

    @Override // mx
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return nu8.i(this.a, 18.0f, kxVar.m() + kxVar.s);
    }

    @Override // mx
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return nu8.D(this.a, 18.0f, kxVar.n() + kxVar.s);
    }

    @Override // mx
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return nu8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return nu8.a(this);
    }

    @Override // xje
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
        mp5 mp5Var = this.a;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(mp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, mp5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754860, l.g(this.a, this.b, kxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        dw dwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockFooter pageblockfooter = this.f;
        if (pageblockfooter != null) {
            int i4 = pageblockfooter.level;
            mp5 mp5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                mp5Var.getClass();
                this.e = nm.M(8.0f);
                mp5Var.getClass();
                this.d = nm.M(18.0f);
            } else {
                this.e = 0;
                mp5Var.getClass();
                this.d = nm.M((this.f.level * 14) + 18);
            }
            TL_iv.RichText richText = this.f.text;
            mp5 mp5Var2 = this.a;
            int i5 = nu8.i(mp5Var2, 36.0f, size) - this.d;
            TL_iv.pageBlockFooter pageblockfooter2 = this.f;
            my myVar = this.b;
            dwVar = this;
            kx n = l.n(mp5Var2, dwVar, null, richText, i5, 0, pageblockfooter2, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), 0, this.b);
            dwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = dwVar.f.level > 0 ? nu8.D(mp5Var, 8.0f, height) : nu8.D(mp5Var, 16.0f, height);
                kx kxVar = dwVar.c;
                kxVar.s = dwVar.d;
                kxVar.w = dwVar.e;
            }
        } else {
            dwVar = this;
            i3 = 1;
        }
        dwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockFooter pageblockfooter) {
        this.f = pageblockfooter;
        requestLayout();
    }
}
