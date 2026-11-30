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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ai9 extends FrameLayout implements hqb, pob {
    public final kqb a;
    public final vs8 b;
    public final AnimatedArrowDrawable c;
    public final mi9 d;
    public final Paint e;
    public mk0 f;
    public gk9 h;
    public boolean n;

    public ai9(Context context, kqb kqbVar) {
        super(context);
        this.e = new Paint();
        this.a = kqbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(pqb.v0(pqb.ul, kqbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new in(this, (byte) 9));
        vs8 vs8Var = new vs8((byte) 1, context, this);
        this.b = vs8Var;
        vs8Var.setOnClickListener(new up8(this, (byte) 9));
        addView(vs8Var, que.e(53, -1, 51));
        mi9 mi9Var = new mi9(context, kqbVar);
        this.d = mi9Var;
        mi9Var.setAllowNewlines(false);
        mi9Var.setTextSize(1, kha.S0);
        mi9Var.setHint(sc6.M0(2131754003, null));
        mi9Var.setPadding(0, gl.M(14.0f), 0, gl.M(12.66f));
        mi9Var.setListener(new xh9(this));
        mi9Var.setDelegate(new ud9(this, (byte) 2));
        addView(mi9Var, que.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.ul));
        hashSet.add(Integer.valueOf(pqb.wl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gk9 gk9Var = this.h;
        qob textSelectionHelper = gk9Var != null ? gk9Var.a.getTextSelectionHelper() : null;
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

    public mi9 getEditText() {
        return this.d;
    }

    public mk0 getRow() {
        return this.f;
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        mi9 mi9Var = this.d;
        Layout layout = mi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new yh9(this, layout, mi9Var.getPaddingLeft() + mi9Var.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mk0 mk0Var = this.f;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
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

    @Override // hqb
    public final void updateColors() {
        this.d.updateColors();
        int i = pqb.ul;
        kqb kqbVar = this.a;
        int v0 = pqb.v0(i, kqbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(pqb.v0(pqb.wl, kqbVar));
    }
}
