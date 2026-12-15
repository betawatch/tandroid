// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lv extends View implements Drawable.Callback, gwb {
    public final hp5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public TL_iv.pageBlockDetails h;

    public lv(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.a = hp5Var;
        this.b = ayVar;
        this.f = new AnimatedArrowDrawable(eyb.v0(null, eyb.s6, false), true);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // gwb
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
        if (this.h == null) {
            return;
        }
        canvas.save();
        hp5 hp5Var = this.a;
        hp5Var.getClass();
        canvas.translate(bm.M(18.0f), ((getMeasuredHeight() - bm.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(hp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        float measuredHeight = getMeasuredHeight() - 1;
        canvas.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, o.t1);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        yw ywVar = this.c;
        if (ywVar != null && (g = o.g(this.a, this.b, ywVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) ii6.M0(2131754864, null)).append((CharSequence) ", ");
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        spannableStringBuilder.append((CharSequence) ii6.M0((pageblockdetails == null || !pageblockdetails.open) ? 2131754865 : 2131754861, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        lv lvVar;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(39.0f);
        this.d = bm.M(50.0f);
        this.e = bm.M(11.0f) + 1;
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null) {
            TL_iv.RichText richText = pageblockdetails.title;
            hp5 hp5Var = this.a;
            int h = dt8.h(hp5Var, 54.0f, size);
            TL_iv.pageBlockDetails pageblockdetails2 = this.h;
            ay ayVar = this.b;
            lvVar = this;
            yw n = o.n(hp5Var, lvVar, null, richText, h, 0, pageblockdetails2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : lab.a(), 0, this.b);
            lvVar.c = n;
            if (n != null) {
                M = Math.max(M, lvVar.c.d.getHeight() + bm.M(21.0f));
                int M2 = ((bm.M(21.0f) + lvVar.c.d.getHeight()) - lvVar.c.d.getHeight()) / 2;
                lvVar.e = M2;
                yw ywVar = lvVar.c;
                ywVar.s = lvVar.d;
                ywVar.w = M2;
            }
        } else {
            lvVar = this;
        }
        lvVar.setMeasuredDimension(size, M + 1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockDetails pageblockdetails) {
        this.h = pageblockdetails;
        float f = pageblockdetails.open ? 0.0f : 1.0f;
        AnimatedArrowDrawable animatedArrowDrawable = this.f;
        animatedArrowDrawable.setAnimationProgress(f);
        animatedArrowDrawable.setCallback(this);
        requestLayout();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
