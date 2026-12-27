// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bs extends qk6 implements ds {
    public CharSequence W;
    public yr X;
    public final Rect Y;
    public int Z;
    public final /* synthetic */ es a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(es esVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.a0 = esVar;
        this.Y = new Rect();
        this.I = esVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new zr(this, (byte) 0);
    }

    @Override // ds
    public final CharSequence e() {
        return this.W;
    }

    @Override // ds
    public final void h(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // ds
    public final void l(int i) {
        this.Z = i;
    }

    @Override // ds
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        mr mrVar = this.S;
        boolean isShowing = mrVar.isShowing();
        r();
        mrVar.setInputMethodMode(2);
        f();
        ky3 ky3Var = this.c;
        byte b = 1;
        ky3Var.setChoiceMode(1);
        vr.d(ky3Var, i);
        vr.c(ky3Var, i2);
        es esVar = this.a0;
        int selectedItemPosition = esVar.getSelectedItemPosition();
        ky3 ky3Var2 = this.c;
        byte b2 = 0;
        if (mrVar.isShowing() && ky3Var2 != null) {
            ky3Var2.setListSelectionHidden(false);
            ky3Var2.setSelection(selectedItemPosition);
            if (ky3Var2.getChoiceMode() != 0) {
                ky3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = esVar.getViewTreeObserver()) == null) {
            return;
        }
        tr trVar = new tr(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(trVar);
        mrVar.setOnDismissListener(new as(this, trVar, b2));
    }

    @Override // qk6, ds
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.X = (yr) listAdapter;
    }

    public final void r() {
        int i;
        mr mrVar = this.S;
        Drawable background = mrVar.getBackground();
        es esVar = this.a0;
        Rect rect = esVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = aoe.a(esVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = esVar.getPaddingLeft();
        int paddingRight = esVar.getPaddingRight();
        int width = esVar.getWidth();
        int i2 = esVar.h;
        if (i2 == -2) {
            int a = esVar.a(this.X, mrVar.getBackground());
            int i3 = (esVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.f = aoe.a(esVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
