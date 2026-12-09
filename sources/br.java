// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class br extends ld6 implements dr {
    public CharSequence T;
    public yq U;
    public final Rect V;
    public int W;
    public final /* synthetic */ er X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(er erVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.X = erVar;
        this.V = new Rect();
        this.F = erVar;
        this.O = true;
        this.P.setFocusable(true);
        this.G = new zq(this, (byte) 0);
    }

    @Override // dr
    public final CharSequence f() {
        return this.T;
    }

    @Override // dr
    public final void i(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // dr
    public final void l(int i) {
        this.W = i;
    }

    @Override // dr
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        mq mqVar = this.P;
        boolean isShowing = mqVar.isShowing();
        s();
        mqVar.setInputMethodMode(2);
        g();
        gu3 gu3Var = this.c;
        byte b = 1;
        gu3Var.setChoiceMode(1);
        vq.d(gu3Var, i);
        vq.c(gu3Var, i2);
        er erVar = this.X;
        int selectedItemPosition = erVar.getSelectedItemPosition();
        gu3 gu3Var2 = this.c;
        byte b2 = 0;
        if (mqVar.isShowing() && gu3Var2 != null) {
            gu3Var2.setListSelectionHidden(false);
            gu3Var2.setSelection(selectedItemPosition);
            if (gu3Var2.getChoiceMode() != 0) {
                gu3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = erVar.getViewTreeObserver()) == null) {
            return;
        }
        tq tqVar = new tq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(tqVar);
        mqVar.setOnDismissListener(new ar(this, tqVar, b2));
    }

    @Override // ld6, dr
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.U = (yq) listAdapter;
    }

    public final void s() {
        int i;
        mq mqVar = this.P;
        Drawable background = mqVar.getBackground();
        er erVar = this.X;
        Rect rect = erVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = wrc.a(erVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = erVar.getPaddingLeft();
        int paddingRight = erVar.getPaddingRight();
        int width = erVar.getWidth();
        int i2 = erVar.h;
        if (i2 == -2) {
            int a = erVar.a(this.U, mqVar.getBackground());
            int i3 = (erVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = wrc.a(erVar) ? (((width - paddingRight) - this.e) - this.W) + i : paddingLeft + this.W + i;
    }
}
