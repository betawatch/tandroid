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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dx9 extends FrameLayout implements e8c, l6c {
    public final h8c a;
    public final x79 b;
    public final AnimatedArrowDrawable c;
    public final px9 d;
    public final Paint e;
    public nn0 f;
    public kz9 h;
    public boolean n;

    public dx9(Context context, h8c h8cVar) {
        super(context);
        this.e = new Paint();
        this.a = h8cVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(l8c.u0(l8c.ml, h8cVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new lp(this, (byte) 9));
        x79 x79Var = new x79((byte) 2, context, this);
        this.b = x79Var;
        x79Var.setOnClickListener(new h29(this, (byte) 14));
        addView(x79Var, mgf.e(53, -1, 51));
        px9 px9Var = new px9(context, h8cVar);
        this.d = px9Var;
        px9Var.setAllowNewlines(false);
        px9Var.setTextSize(1, yxa.S0);
        px9Var.setHint(xo6.M0(2131753971, null));
        px9Var.setPadding(0, cn.M(14.0f), 0, cn.M(12.66f));
        px9Var.setListener(new ax9(this));
        px9Var.setDelegate(new jk9((Object) this, (byte) 6));
        addView(px9Var, mgf.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ml));
        hashSet.add(Integer.valueOf(l8c.ol));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kz9 kz9Var = this.h;
        m6c textSelectionHelper = kz9Var != null ? kz9Var.a.getTextSelectionHelper() : null;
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

    @Override // l6c
    public final void g(ArrayList arrayList) {
        px9 px9Var = this.d;
        Layout layout = px9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bx9(this, layout, px9Var.getPaddingLeft() + px9Var.getLeft(), px9Var.getPaddingTop() + px9Var.getTop()));
    }

    public px9 getEditText() {
        return this.d;
    }

    public nn0 getRow() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nn0 nn0Var = this.f;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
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

    @Override // e8c
    public final void updateColors() {
        this.d.updateColors();
        int i = l8c.ml;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i, h8cVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(l8c.u0(l8c.ol, h8cVar));
    }
}
