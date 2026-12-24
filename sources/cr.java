// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cr extends xe6 implements er {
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
    public final CharSequence d() {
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
        f();
        wu3 wu3Var = this.c;
        byte b = 1;
        wu3Var.setChoiceMode(1);
        wq.d(wu3Var, i);
        wq.c(wu3Var, i2);
        fr frVar = this.X;
        int selectedItemPosition = frVar.getSelectedItemPosition();
        wu3 wu3Var2 = this.c;
        byte b2 = 0;
        if (nqVar.isShowing() && wu3Var2 != null) {
            wu3Var2.setListSelectionHidden(false);
            wu3Var2.setSelection(selectedItemPosition);
            if (wu3Var2.getChoiceMode() != 0) {
                wu3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = frVar.getViewTreeObserver()) == null) {
            return;
        }
        uq uqVar = new uq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(uqVar);
        nqVar.setOnDismissListener(new br(this, uqVar, b2));
    }

    @Override // xe6, er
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
            i = ywc.a(frVar) ? rect.right : -rect.left;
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
        this.f = ywc.a(frVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
