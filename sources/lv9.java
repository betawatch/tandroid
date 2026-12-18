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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class lv9 extends FrameLayout implements c6c, j4c {
    public final f6c a;
    public final l69 b;
    public final AnimatedArrowDrawable c;
    public final yv9 d;
    public final Paint e;
    public mm0 f;
    public sx9 h;
    public boolean n;

    public lv9(Context context, f6c f6cVar) {
        super(context);
        this.e = new Paint();
        this.a = f6cVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(j6c.u0(j6c.ml, f6cVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new lo(this, (byte) 9));
        l69 l69Var = new l69((byte) 2, context, this);
        this.b = l69Var;
        l69Var.setOnClickListener(new b19(this, (byte) 13));
        addView(l69Var, zdf.e(53, -1, 51));
        yv9 yv9Var = new yv9(context, f6cVar);
        this.d = yv9Var;
        yv9Var.setAllowNewlines(false);
        yv9Var.setTextSize(1, hwa.S0);
        yv9Var.setHint(on6.M0(2131754003, null));
        yv9Var.setPadding(0, cm.M(14.0f), 0, cm.M(12.66f));
        yv9Var.setListener(new iv9(this));
        yv9Var.setDelegate(new dp9((Object) this, (byte) 3));
        addView(yv9Var, zdf.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ml));
        hashSet.add(Integer.valueOf(j6c.ol));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sx9 sx9Var = this.h;
        k4c textSelectionHelper = sx9Var != null ? sx9Var.a.getTextSelectionHelper() : null;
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

    public yv9 getEditText() {
        return this.d;
    }

    public mm0 getRow() {
        return this.f;
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        yv9 yv9Var = this.d;
        Layout layout = yv9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new jv9(this, layout, yv9Var.getPaddingLeft() + yv9Var.getLeft(), yv9Var.getPaddingTop() + yv9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mm0 mm0Var = this.f;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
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

    @Override // c6c
    public final void updateColors() {
        this.d.updateColors();
        int i = j6c.ml;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(j6c.u0(j6c.ol, f6cVar));
    }
}
