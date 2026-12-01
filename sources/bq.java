// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bq extends wa6 implements dq {
    public CharSequence T;
    public yp U;
    public final Rect V;
    public int W;
    public final /* synthetic */ eq X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(eq eqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = eqVar;
        this.V = new Rect();
        this.F = eqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new zp(this, (byte) 0);
    }

    @Override // dq
    public final CharSequence d() {
        return this.T;
    }

    @Override // dq
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // dq
    public final void l(int i) {
        this.W = i;
    }

    @Override // dq
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        mp mpVar = this.P;
        boolean isShowing = mpVar.isShowing();
        s();
        mpVar.setInputMethodMode(2);
        h();
        dt3 dt3Var = this.c;
        byte b = 1;
        dt3Var.setChoiceMode(1);
        vp.d(dt3Var, i);
        vp.c(dt3Var, i2);
        eq eqVar = this.X;
        int selectedItemPosition = eqVar.getSelectedItemPosition();
        dt3 dt3Var2 = this.c;
        byte b2 = 0;
        if (mpVar.isShowing() && dt3Var2 != null) {
            dt3Var2.setListSelectionHidden(false);
            dt3Var2.setSelection(selectedItemPosition);
            if (dt3Var2.getChoiceMode() != 0) {
                dt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = eqVar.getViewTreeObserver()) == null) {
            return;
        }
        tp tpVar = new tp(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(tpVar);
        mpVar.setOnDismissListener(new aq(this, tpVar, b2));
    }

    @Override // wa6, dq
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (yp) listAdapter;
    }

    public final void s() {
        int i;
        mp mpVar = this.P;
        Drawable background = mpVar.getBackground();
        eq eqVar = this.X;
        Rect rect = eqVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = ioc.a(eqVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = eqVar.getPaddingLeft();
        int paddingRight = eqVar.getPaddingRight();
        int width = eqVar.getWidth();
        int i2 = eqVar.h;
        if (i2 == -2) {
            int a = eqVar.a(this.U, mpVar.getBackground());
            int i3 = (eqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = ioc.a(eqVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
