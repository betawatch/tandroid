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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hm9 extends FrameLayout implements evb, ltb {
    public final hvb a;
    public final fx8 b;
    public final AnimatedArrowDrawable c;
    public final tm9 d;
    public final Paint e;
    public kl0 f;
    public mo9 h;
    public boolean n;

    public hm9(Context context, hvb hvbVar) {
        super(context);
        this.e = new Paint();
        this.a = hvbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(lvb.v0(lvb.ul, hvbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new wn(this, (byte) 9));
        byte b = 1;
        fx8 fx8Var = new fx8(b, context, this);
        this.b = fx8Var;
        fx8Var.setOnClickListener(new au8(this, (byte) 10));
        addView(fx8Var, j0f.e(53, -1, 51));
        tm9 tm9Var = new tm9(context, hvbVar);
        this.d = tm9Var;
        tm9Var.setAllowNewlines(false);
        tm9Var.setTextSize(1, tla.R0);
        tm9Var.setHint(ag6.M0(2131754003, null));
        tm9Var.setPadding(0, pl.M(14.0f), 0, pl.M(12.66f));
        tm9Var.setListener(new em9(this));
        tm9Var.setDelegate(new pl9(this, b));
        addView(tm9Var, j0f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.ul));
        hashSet.add(Integer.valueOf(lvb.wl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mo9 mo9Var = this.h;
        mtb textSelectionHelper = mo9Var != null ? mo9Var.a.getTextSelectionHelper() : null;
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

    public tm9 getEditText() {
        return this.d;
    }

    public kl0 getRow() {
        return this.f;
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        tm9 tm9Var = this.d;
        Layout layout = tm9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fm9(this, layout, tm9Var.getPaddingLeft() + tm9Var.getLeft(), tm9Var.getPaddingTop() + tm9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kl0 kl0Var = this.f;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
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

    @Override // evb
    public final void updateColors() {
        this.d.updateColors();
        int i = lvb.ul;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(lvb.v0(lvb.wl, hvbVar));
    }
}
