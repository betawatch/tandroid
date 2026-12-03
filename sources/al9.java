// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class al9 extends FrameLayout implements otb, xrb {
    public final rtb a;
    public final xv8 b;
    public final AnimatedArrowDrawable c;
    public final ml9 d;
    public final Paint e;
    public jl0 f;
    public gn9 h;
    public boolean n;

    public al9(Context context, rtb rtbVar) {
        super(context);
        this.e = new Paint();
        this.a = rtbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(wtb.v0(wtb.ul, rtbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new vn(this, (byte) 9));
        byte b = 1;
        xv8 xv8Var = new xv8(b, context, this);
        this.b = xv8Var;
        xv8Var.setOnClickListener(new ws8(this, (byte) 9));
        addView(xv8Var, sye.e(53, -1, 51));
        ml9 ml9Var = new ml9(context, rtbVar);
        this.d = ml9Var;
        ml9Var.setAllowNewlines(false);
        ml9Var.setTextSize(1, lka.R0);
        ml9Var.setHint(of6.M0(2131754003, null));
        ml9Var.setPadding(0, ol.M(14.0f), 0, ol.M(12.66f));
        ml9Var.setListener(new xk9(this));
        ml9Var.setDelegate(new ik9(this, b));
        addView(ml9Var, sye.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.ul));
        hashSet.add(Integer.valueOf(wtb.wl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gn9 gn9Var = this.h;
        yrb textSelectionHelper = gn9Var != null ? gn9Var.a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            if (this.d.getLayout() != null) {
                canvas.save();
                canvas.translate(r1.getPaddingLeft() + r1.getLeft(), r1.getPaddingTop() + r1.getTop());
                textSelectionHelper.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public ml9 getEditText() {
        return this.d;
    }

    public jl0 getRow() {
        return this.f;
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        ml9 ml9Var = this.d;
        Layout layout = ml9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new yk9(this, layout, ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jl0 jl0Var = this.f;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        canvas.drawRect(0.0f, r0 - 1, getMeasuredWidth(), getMeasuredHeight(), this.e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override // otb
    public final void updateColors() {
        this.d.updateColors();
        int i = wtb.ul;
        rtb rtbVar = this.a;
        int v0 = wtb.v0(i, rtbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(wtb.v0(wtb.wl, rtbVar));
    }
}
