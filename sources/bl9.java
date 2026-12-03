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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class bl9 extends FrameLayout implements ptb, yrb {
    public final stb a;
    public final yv8 b;
    public final AnimatedArrowDrawable c;
    public final nl9 d;
    public final Paint e;
    public jl0 f;
    public hn9 h;
    public boolean n;

    public bl9(Context context, stb stbVar) {
        super(context);
        this.e = new Paint();
        this.a = stbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xtb.v0(xtb.ul, stbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new vn(this, (byte) 9));
        byte b = 1;
        yv8 yv8Var = new yv8(b, context, this);
        this.b = yv8Var;
        yv8Var.setOnClickListener(new xs8(this, (byte) 9));
        addView(yv8Var, tye.e(53, -1, 51));
        nl9 nl9Var = new nl9(context, stbVar);
        this.d = nl9Var;
        nl9Var.setAllowNewlines(false);
        nl9Var.setTextSize(1, mka.R0);
        nl9Var.setHint(pf6.M0(2131754003, null));
        nl9Var.setPadding(0, ol.M(14.0f), 0, ol.M(12.66f));
        nl9Var.setListener(new yk9(this));
        nl9Var.setDelegate(new jk9(this, b));
        addView(nl9Var, tye.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.ul));
        hashSet.add(Integer.valueOf(xtb.wl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hn9 hn9Var = this.h;
        zrb textSelectionHelper = hn9Var != null ? hn9Var.a.getTextSelectionHelper() : null;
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

    public nl9 getEditText() {
        return this.d;
    }

    public jl0 getRow() {
        return this.f;
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nl9 nl9Var = this.d;
        Layout layout = nl9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new zk9(this, layout, nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop()));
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

    @Override // ptb
    public final void updateColors() {
        this.d.updateColors();
        int i = xtb.ul;
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(xtb.v0(xtb.wl, stbVar));
    }
}
