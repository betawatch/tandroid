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
public final class fw extends View implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public fw(Activity activity, mp5 mp5Var, my myVar) {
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
        if (this.d == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.e, this.f);
        l.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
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
        accessibilityNodeInfo.setText(l.f(2131754856, l.g(this.a, this.b, kxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        fw fwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        mp5 mp5Var = this.a;
        mp5Var.getClass();
        this.e = nm.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = nm.M(16.0f);
                i3 = nm.M(8.0f);
            } else {
                this.f = nm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            mp5 mp5Var2 = this.a;
            int i4 = nu8.i(mp5Var2, 36.0f, size);
            int i5 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            my myVar = this.b;
            fwVar = this;
            kx n = l.n(mp5Var2, fwVar, null, richText, i4, i5, pageblockkicker2, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), 0, this.b);
            fwVar.c = n;
            if (n != null) {
                mp5Var.getClass();
                i3 += fwVar.c.d.getHeight() + nm.M(16.0f);
                kx kxVar = fwVar.c;
                kxVar.s = fwVar.e;
                kxVar.w = fwVar.f;
            }
        } else {
            fwVar = this;
            i3 = 1;
        }
        fwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}
