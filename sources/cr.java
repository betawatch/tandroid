// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cr extends q96 implements er {
    public CharSequence T;
    public zq U;
    public final Rect V;
    public int W;
    public final /* synthetic */ fr X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(fr frVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = frVar;
        this.V = new Rect();
        this.F = frVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new ar(this, (byte) 0);
    }

    @Override // er
    public final CharSequence e() {
        return this.T;
    }

    @Override // er
    public final void h(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // er
    public final void k(int i) {
        this.W = i;
    }

    @Override // er
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        nq nqVar = this.P;
        boolean isShowing = nqVar.isShowing();
        q();
        nqVar.setInputMethodMode(2);
        g();
        dt3 dt3Var = this.c;
        byte b = 1;
        dt3Var.setChoiceMode(1);
        wq.d(dt3Var, i);
        wq.c(dt3Var, i2);
        fr frVar = this.X;
        int selectedItemPosition = frVar.getSelectedItemPosition();
        dt3 dt3Var2 = this.c;
        byte b2 = 0;
        if (nqVar.isShowing() && dt3Var2 != null) {
            dt3Var2.setListSelectionHidden(false);
            dt3Var2.setSelection(selectedItemPosition);
            if (dt3Var2.getChoiceMode() != 0) {
                dt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = frVar.getViewTreeObserver()) == null) {
            return;
        }
        uq uqVar = new uq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(uqVar);
        nqVar.setOnDismissListener(new br(this, uqVar, b2));
    }

    @Override // q96, er
    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.U = (zq) listAdapter;
    }

    public final void q() {
        int i;
        nq nqVar = this.P;
        Drawable background = nqVar.getBackground();
        fr frVar = this.X;
        Rect rect = frVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = hmc.a(frVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = frVar.getPaddingLeft();
        int paddingRight = frVar.getPaddingRight();
        int width = frVar.getWidth();
        int i2 = frVar.h;
        if (i2 == -2) {
            int a = frVar.a(this.U, nqVar.getBackground());
            int i3 = (frVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            p(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            p((width - paddingLeft) - paddingRight);
        } else {
            p(i2);
        }
        this.f = hmc.a(frVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
