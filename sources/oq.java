// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class oq extends qb6 implements qq {
    public CharSequence T;
    public lq U;
    public final Rect V;
    public int W;
    public final /* synthetic */ rq X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq(rq rqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = rqVar;
        this.V = new Rect();
        this.F = rqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new mq(this, (byte) 0);
    }

    @Override // qq
    public final CharSequence d() {
        return this.T;
    }

    @Override // qq
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // qq
    public final void l(int i) {
        this.W = i;
    }

    @Override // qq
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        zp zpVar = this.P;
        boolean isShowing = zpVar.isShowing();
        s();
        zpVar.setInputMethodMode(2);
        h();
        wt3 wt3Var = this.c;
        byte b = 1;
        wt3Var.setChoiceMode(1);
        iq.d(wt3Var, i);
        iq.c(wt3Var, i2);
        rq rqVar = this.X;
        int selectedItemPosition = rqVar.getSelectedItemPosition();
        wt3 wt3Var2 = this.c;
        byte b2 = 0;
        if (zpVar.isShowing() && wt3Var2 != null) {
            wt3Var2.setListSelectionHidden(false);
            wt3Var2.setSelection(selectedItemPosition);
            if (wt3Var2.getChoiceMode() != 0) {
                wt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = rqVar.getViewTreeObserver()) == null) {
            return;
        }
        gq gqVar = new gq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(gqVar);
        zpVar.setOnDismissListener(new nq(this, gqVar, b2));
    }

    @Override // qb6, qq
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (lq) listAdapter;
    }

    public final void s() {
        int i;
        zp zpVar = this.P;
        Drawable background = zpVar.getBackground();
        rq rqVar = this.X;
        Rect rect = rqVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = hpc.a(rqVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = rqVar.getPaddingLeft();
        int paddingRight = rqVar.getPaddingRight();
        int width = rqVar.getWidth();
        int i2 = rqVar.h;
        if (i2 == -2) {
            int a = rqVar.a(this.U, zpVar.getBackground());
            int i3 = (rqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = hpc.a(rqVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
