// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pq extends rb6 implements rq {
    public CharSequence T;
    public mq U;
    public final Rect V;
    public int W;
    public final /* synthetic */ sq X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq(sq sqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = sqVar;
        this.V = new Rect();
        this.F = sqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new nq(this, (byte) 0);
    }

    @Override // rq
    public final CharSequence d() {
        return this.T;
    }

    @Override // rq
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // rq
    public final void l(int i) {
        this.W = i;
    }

    @Override // rq
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        aq aqVar = this.P;
        boolean isShowing = aqVar.isShowing();
        s();
        aqVar.setInputMethodMode(2);
        h();
        xt3 xt3Var = this.c;
        byte b = 1;
        xt3Var.setChoiceMode(1);
        jq.d(xt3Var, i);
        jq.c(xt3Var, i2);
        sq sqVar = this.X;
        int selectedItemPosition = sqVar.getSelectedItemPosition();
        xt3 xt3Var2 = this.c;
        byte b2 = 0;
        if (aqVar.isShowing() && xt3Var2 != null) {
            xt3Var2.setListSelectionHidden(false);
            xt3Var2.setSelection(selectedItemPosition);
            if (xt3Var2.getChoiceMode() != 0) {
                xt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = sqVar.getViewTreeObserver()) == null) {
            return;
        }
        hq hqVar = new hq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(hqVar);
        aqVar.setOnDismissListener(new oq(this, hqVar, b2));
    }

    @Override // rb6, rq
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (mq) listAdapter;
    }

    public final void s() {
        int i;
        aq aqVar = this.P;
        Drawable background = aqVar.getBackground();
        sq sqVar = this.X;
        Rect rect = sqVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = hpc.a(sqVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = sqVar.getPaddingLeft();
        int paddingRight = sqVar.getPaddingRight();
        int width = sqVar.getWidth();
        int i2 = sqVar.h;
        if (i2 == -2) {
            int a = sqVar.a(this.U, aqVar.getBackground());
            int i3 = (sqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = hpc.a(sqVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
