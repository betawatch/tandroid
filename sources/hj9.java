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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hj9 extends FrameLayout implements qrb, xpb {
    public final trb a;
    public final eu8 b;
    public final AnimatedArrowDrawable c;
    public final tj9 d;
    public final Paint e;
    public mk0 f;
    public nl9 h;
    public boolean n;

    public hj9(Context context, trb trbVar) {
        super(context);
        this.e = new Paint();
        this.a = trbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xrb.v0(xrb.ul, trbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new jn(this, (byte) 9));
        byte b = 1;
        eu8 eu8Var = new eu8(b, context, this);
        this.b = eu8Var;
        eu8Var.setOnClickListener(new cr8(this, (byte) 9));
        addView(eu8Var, rwe.e(53, -1, 51));
        tj9 tj9Var = new tj9(context, trbVar);
        this.d = tj9Var;
        tj9Var.setAllowNewlines(false);
        tj9Var.setTextSize(1, qia.S0);
        tj9Var.setHint(xd6.M0(2131754003, null));
        tj9Var.setPadding(0, hl.M(14.0f), 0, hl.M(12.66f));
        tj9Var.setListener(new ej9(this));
        tj9Var.setDelegate(new pi9(this, b));
        addView(tj9Var, rwe.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.ul));
        hashSet.add(Integer.valueOf(xrb.wl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nl9 nl9Var = this.h;
        ypb textSelectionHelper = nl9Var != null ? nl9Var.a.getTextSelectionHelper() : null;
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

    public tj9 getEditText() {
        return this.d;
    }

    public mk0 getRow() {
        return this.f;
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        tj9 tj9Var = this.d;
        Layout layout = tj9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fj9(this, layout, tj9Var.getPaddingLeft() + tj9Var.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop()));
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

    @Override // qrb
    public final void updateColors() {
        this.d.updateColors();
        int i = xrb.ul;
        trb trbVar = this.a;
        int v0 = xrb.v0(i, trbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(xrb.v0(xrb.wl, trbVar));
    }
}
