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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class av extends View implements Drawable.Callback, xrb {
    public final rm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public TL_iv.pageBlockDetails h;

    public av(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
        this.f = new AnimatedArrowDrawable(wtb.w0(null, wtb.y6, false), true);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        canvas.translate(ol.M(18.0f), ((getMeasuredHeight() - ol.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(rm5Var, canvas, this, 0);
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
        nw nwVar = this.c;
        if (nwVar != null && (g = o.g(this.a, this.b, nwVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) of6.M0(2131754864, null)).append((CharSequence) ", ");
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        spannableStringBuilder.append((CharSequence) of6.M0((pageblockdetails == null || !pageblockdetails.open) ? 2131754865 : 2131754861, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        av avVar;
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(39.0f);
        this.d = ol.M(50.0f);
        this.e = ol.M(11.0f) + 1;
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null) {
            TL_iv.RichText richText = pageblockdetails.title;
            rm5 rm5Var = this.a;
            int h = np8.h(rm5Var, 54.0f, size);
            TL_iv.pageBlockDetails pageblockdetails2 = this.h;
            px pxVar = this.b;
            avVar = this;
            nw n = o.n(rm5Var, avVar, null, richText, h, 0, pageblockdetails2, (pxVar == null || !pxVar.H) ? Layout.Alignment.ALIGN_NORMAL : f6b.a(), 0, this.b);
            avVar.c = n;
            if (n != null) {
                M = Math.max(M, avVar.c.d.getHeight() + ol.M(21.0f));
                int M2 = ((ol.M(21.0f) + avVar.c.d.getHeight()) - avVar.c.d.getHeight()) / 2;
                avVar.e = M2;
                nw nwVar = avVar.c;
                nwVar.s = avVar.d;
                nwVar.w = M2;
            }
        } else {
            avVar = this;
        }
        avVar.setMeasuredDimension(size, M + 1);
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
