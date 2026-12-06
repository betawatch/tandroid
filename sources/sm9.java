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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class sm9 extends FrameLayout implements kvb, stb {
    public final nvb a;
    public final ox8 b;
    public final AnimatedArrowDrawable c;
    public final en9 d;
    public final Paint e;
    public ql0 f;
    public xo9 h;
    public boolean n;

    public sm9(Context context, nvb nvbVar) {
        super(context);
        this.e = new Paint();
        this.a = nvbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(svb.w0(svb.sl, nvbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new bo(this, (byte) 9));
        ox8 ox8Var = new ox8((byte) 2, context, this);
        this.b = ox8Var;
        ox8Var.setOnClickListener(new gu8(this, (byte) 10));
        addView(ox8Var, n0f.e(53, -1, 51));
        en9 en9Var = new en9(context, nvbVar);
        this.d = en9Var;
        en9Var.setAllowNewlines(false);
        en9Var.setTextSize(1, fma.R0);
        en9Var.setHint(fg6.M0(2131754003, null));
        en9Var.setPadding(0, ul.M(14.0f), 0, ul.M(12.66f));
        en9Var.setListener(new pm9(this));
        en9Var.setDelegate(new am9(this, (byte) 1));
        addView(en9Var, n0f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.sl));
        hashSet.add(Integer.valueOf(svb.ul));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xo9 xo9Var = this.h;
        ttb textSelectionHelper = xo9Var != null ? xo9Var.a.getTextSelectionHelper() : null;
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

    public en9 getEditText() {
        return this.d;
    }

    public ql0 getRow() {
        return this.f;
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        en9 en9Var = this.d;
        Layout layout = en9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new qm9(this, layout, en9Var.getPaddingLeft() + en9Var.getLeft(), en9Var.getPaddingTop() + en9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ql0 ql0Var = this.f;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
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

    @Override // kvb
    public final void updateColors() {
        this.d.updateColors();
        int i = svb.sl;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(svb.w0(svb.ul, nvbVar));
    }
}
