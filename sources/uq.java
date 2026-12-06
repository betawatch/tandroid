// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uq extends gc6 implements wq {
    public CharSequence T;
    public rq U;
    public final Rect V;
    public int W;
    public final /* synthetic */ xq X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq(xq xqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = xqVar;
        this.V = new Rect();
        this.F = xqVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new sq(this, (byte) 0);
    }

    @Override // wq
    public final CharSequence f() {
        return this.T;
    }

    @Override // wq
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // wq
    public final void l(int i) {
        this.W = i;
    }

    @Override // wq
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        fq fqVar = this.P;
        boolean isShowing = fqVar.isShowing();
        s();
        fqVar.setInputMethodMode(2);
        g();
        cu3 cu3Var = this.c;
        byte b = 1;
        cu3Var.setChoiceMode(1);
        oq.d(cu3Var, i);
        oq.c(cu3Var, i2);
        xq xqVar = this.X;
        int selectedItemPosition = xqVar.getSelectedItemPosition();
        cu3 cu3Var2 = this.c;
        byte b2 = 0;
        if (fqVar.isShowing() && cu3Var2 != null) {
            cu3Var2.setListSelectionHidden(false);
            cu3Var2.setSelection(selectedItemPosition);
            if (cu3Var2.getChoiceMode() != 0) {
                cu3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = xqVar.getViewTreeObserver()) == null) {
            return;
        }
        mq mqVar = new mq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(mqVar);
        fqVar.setOnDismissListener(new tq(this, mqVar, b2));
    }

    @Override // gc6, wq
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.U = (rq) listAdapter;
    }

    public final void s() {
        int i;
        fq fqVar = this.P;
        Drawable background = fqVar.getBackground();
        xq xqVar = this.X;
        Rect rect = xqVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = drc.a(xqVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = xqVar.getPaddingLeft();
        int paddingRight = xqVar.getPaddingRight();
        int width = xqVar.getWidth();
        int i2 = xqVar.h;
        if (i2 == -2) {
            int a = xqVar.a(this.U, fqVar.getBackground());
            int i3 = (xqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = drc.a(xqVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
