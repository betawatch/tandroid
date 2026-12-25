// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ds extends wk6 implements fs {
    public CharSequence W;
    public as X;
    public final Rect Y;
    public int Z;
    public final /* synthetic */ gs a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds(gs gsVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.a0 = gsVar;
        this.Y = new Rect();
        this.I = gsVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new bs(this, (byte) 0);
    }

    @Override // fs
    public final CharSequence e() {
        return this.W;
    }

    @Override // fs
    public final void h(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // fs
    public final void l(int i) {
        this.Z = i;
    }

    @Override // fs
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        or orVar = this.S;
        boolean isShowing = orVar.isShowing();
        r();
        orVar.setInputMethodMode(2);
        g();
        py3 py3Var = this.c;
        byte b = 1;
        py3Var.setChoiceMode(1);
        xr.d(py3Var, i);
        xr.c(py3Var, i2);
        gs gsVar = this.a0;
        int selectedItemPosition = gsVar.getSelectedItemPosition();
        py3 py3Var2 = this.c;
        byte b2 = 0;
        if (orVar.isShowing() && py3Var2 != null) {
            py3Var2.setListSelectionHidden(false);
            py3Var2.setSelection(selectedItemPosition);
            if (py3Var2.getChoiceMode() != 0) {
                py3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = gsVar.getViewTreeObserver()) == null) {
            return;
        }
        vr vrVar = new vr(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(vrVar);
        orVar.setOnDismissListener(new cs(this, vrVar, b2));
    }

    @Override // wk6, fs
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.X = (as) listAdapter;
    }

    public final void r() {
        int i;
        or orVar = this.S;
        Drawable background = orVar.getBackground();
        gs gsVar = this.a0;
        Rect rect = gsVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = y4d.a(gsVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = gsVar.getPaddingLeft();
        int paddingRight = gsVar.getPaddingRight();
        int width = gsVar.getWidth();
        int i2 = gsVar.h;
        if (i2 == -2) {
            int a = gsVar.a(this.X, orVar.getBackground());
            int i3 = (gsVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.f = y4d.a(gsVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
