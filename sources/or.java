// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class or extends re6 implements qr {
    public CharSequence W;
    public lr X;
    public final Rect Y;
    public int Z;
    public final /* synthetic */ rr a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or(rr rrVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.a0 = rrVar;
        this.Y = new Rect();
        this.I = rrVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new mr(this, (byte) 0);
    }

    @Override // qr
    public final CharSequence e() {
        return this.W;
    }

    @Override // qr
    public final void i(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // qr
    public final void m(int i) {
        this.Z = i;
    }

    @Override // qr
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        zq zqVar = this.S;
        boolean isShowing = zqVar.isShowing();
        s();
        zqVar.setInputMethodMode(2);
        g();
        lv3 lv3Var = this.c;
        byte b = 1;
        lv3Var.setChoiceMode(1);
        ir.d(lv3Var, i);
        ir.c(lv3Var, i2);
        rr rrVar = this.a0;
        int selectedItemPosition = rrVar.getSelectedItemPosition();
        lv3 lv3Var2 = this.c;
        byte b2 = 0;
        if (zqVar.isShowing() && lv3Var2 != null) {
            lv3Var2.setListSelectionHidden(false);
            lv3Var2.setSelection(selectedItemPosition);
            if (lv3Var2.getChoiceMode() != 0) {
                lv3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = rrVar.getViewTreeObserver()) == null) {
            return;
        }
        gr grVar = new gr(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(grVar);
        zqVar.setOnDismissListener(new nr(this, grVar, b2));
    }

    @Override // re6, qr
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.X = (lr) listAdapter;
    }

    public final void s() {
        int i;
        zq zqVar = this.S;
        Drawable background = zqVar.getBackground();
        rr rrVar = this.a0;
        Rect rect = rrVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = akf.a(rrVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = rrVar.getPaddingLeft();
        int paddingRight = rrVar.getPaddingRight();
        int width = rrVar.getWidth();
        int i2 = rrVar.h;
        if (i2 == -2) {
            int a = rrVar.a(this.X, zqVar.getBackground());
            int i3 = (rrVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = akf.a(rrVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
