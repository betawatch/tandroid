// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qr extends db6 implements sr {
    public CharSequence W;
    public nr X;
    public final Rect Y;
    public int Z;
    public final /* synthetic */ tr a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr(tr trVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.a0 = trVar;
        this.Y = new Rect();
        this.I = trVar;
        this.R = true;
        this.S.setFocusable(true);
        this.J = new or(this, (byte) 0);
    }

    @Override // sr
    public final CharSequence d() {
        return this.W;
    }

    @Override // sr
    public final void i(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // sr
    public final void m(int i) {
        this.Z = i;
    }

    @Override // sr
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        br brVar = this.S;
        boolean isShowing = brVar.isShowing();
        s();
        brVar.setInputMethodMode(2);
        e();
        vt3 vt3Var = this.c;
        byte b = 1;
        vt3Var.setChoiceMode(1);
        kr.d(vt3Var, i);
        kr.c(vt3Var, i2);
        tr trVar = this.a0;
        int selectedItemPosition = trVar.getSelectedItemPosition();
        vt3 vt3Var2 = this.c;
        byte b2 = 0;
        if (brVar.isShowing() && vt3Var2 != null) {
            vt3Var2.setListSelectionHidden(false);
            vt3Var2.setSelection(selectedItemPosition);
            if (vt3Var2.getChoiceMode() != 0) {
                vt3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = trVar.getViewTreeObserver()) == null) {
            return;
        }
        ir irVar = new ir(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(irVar);
        brVar.setOnDismissListener(new pr(this, irVar, b2));
    }

    @Override // db6, sr
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.X = (nr) listAdapter;
    }

    public final void s() {
        int i;
        br brVar = this.S;
        Drawable background = brVar.getBackground();
        tr trVar = this.a0;
        Rect rect = trVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = esf.a(trVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = trVar.getPaddingLeft();
        int paddingRight = trVar.getPaddingRight();
        int width = trVar.getWidth();
        int i2 = trVar.h;
        if (i2 == -2) {
            int a = trVar.a(this.X, brVar.getBackground());
            int i3 = (trVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            r(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = esf.a(trVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
