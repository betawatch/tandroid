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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mo9 extends FrameLayout implements xxb, gwb {
    public final ayb a;
    public final qz8 b;
    public final AnimatedArrowDrawable c;
    public final zo9 d;
    public final Paint e;
    public wl0 f;
    public tq9 h;
    public boolean n;

    public mo9(Context context, ayb aybVar) {
        super(context);
        this.e = new Paint();
        this.a = aybVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(eyb.u0(eyb.ml, aybVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        qz8 qz8Var = new qz8((byte) 2, context, this);
        this.b = qz8Var;
        qz8Var.setOnClickListener(new qu8(this, (byte) 12));
        addView(qz8Var, j3f.e(53, -1, 51));
        zo9 zo9Var = new zo9(context, aybVar);
        this.d = zo9Var;
        zo9Var.setAllowNewlines(false);
        zo9Var.setTextSize(1, hoa.S0);
        zo9Var.setHint(ii6.M0(2131754003, null));
        zo9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        zo9Var.setListener(new jo9(this));
        zo9Var.setDelegate(new un9(this, (byte) 1));
        addView(zo9Var, j3f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ml));
        hashSet.add(Integer.valueOf(eyb.ol));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tq9 tq9Var = this.h;
        hwb textSelectionHelper = tq9Var != null ? tq9Var.a.getTextSelectionHelper() : null;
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

    public zo9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        zo9 zo9Var = this.d;
        Layout layout = zo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ko9(this, layout, zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop()));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wl0 wl0Var = this.f;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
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

    @Override // xxb
    public final void updateColors() {
        this.d.updateColors();
        int i = eyb.ml;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i, aybVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(eyb.u0(eyb.ol, aybVar));
    }
}
