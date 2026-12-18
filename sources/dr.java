// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dr extends pj6 implements fr {
    public CharSequence W;
    public ar X;
    public final Rect Y;
    public int Z;
    public final /* synthetic */ gr a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr(gr grVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.a0 = grVar;
        this.Y = new Rect();
        this.I = grVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new br(this, (byte) 0);
    }

    @Override // fr
    public final CharSequence e() {
        return this.W;
    }

    @Override // fr
    public final void h(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // fr
    public final void k(int i) {
        this.Z = i;
    }

    @Override // fr
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        oq oqVar = this.S;
        boolean isShowing = oqVar.isShowing();
        r();
        oqVar.setInputMethodMode(2);
        g();
        jx3 jx3Var = this.c;
        byte b = 1;
        jx3Var.setChoiceMode(1);
        xq.d(jx3Var, i);
        xq.c(jx3Var, i2);
        gr grVar = this.a0;
        int selectedItemPosition = grVar.getSelectedItemPosition();
        jx3 jx3Var2 = this.c;
        byte b2 = 0;
        if (oqVar.isShowing() && jx3Var2 != null) {
            jx3Var2.setListSelectionHidden(false);
            jx3Var2.setSelection(selectedItemPosition);
            if (jx3Var2.getChoiceMode() != 0) {
                jx3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = grVar.getViewTreeObserver()) == null) {
            return;
        }
        vq vqVar = new vq(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(vqVar);
        oqVar.setOnDismissListener(new cr(this, vqVar, b2));
    }

    @Override // pj6, fr
    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.X = (ar) listAdapter;
    }

    public final void r() {
        int i;
        oq oqVar = this.S;
        Drawable background = oqVar.getBackground();
        gr grVar = this.a0;
        Rect rect = grVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = z3d.a(grVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = grVar.getPaddingLeft();
        int paddingRight = grVar.getPaddingRight();
        int width = grVar.getWidth();
        int i2 = grVar.h;
        if (i2 == -2) {
            int a = grVar.a(this.X, oqVar.getBackground());
            int i3 = (grVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.f = z3d.a(grVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
