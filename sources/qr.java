// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qr extends a96 implements sr {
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
    public final void g(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // sr
    public final void l(int i) {
        this.Z = i;
    }

    @Override // sr
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        br brVar = this.S;
        boolean isShowing = brVar.isShowing();
        r();
        brVar.setInputMethodMode(2);
        e();
        ls3 ls3Var = this.c;
        byte b = 1;
        ls3Var.setChoiceMode(1);
        kr.d(ls3Var, i);
        kr.c(ls3Var, i2);
        tr trVar = this.a0;
        int selectedItemPosition = trVar.getSelectedItemPosition();
        ls3 ls3Var2 = this.c;
        byte b2 = 0;
        if (brVar.isShowing() && ls3Var2 != null) {
            ls3Var2.setListSelectionHidden(false);
            ls3Var2.setSelection(selectedItemPosition);
            if (ls3Var2.getChoiceMode() != 0) {
                ls3Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = trVar.getViewTreeObserver()) == null) {
            return;
        }
        ir irVar = new ir(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(irVar);
        brVar.setOnDismissListener(new pr(this, irVar, b2));
    }

    @Override // a96, sr
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.X = (nr) listAdapter;
    }

    public final void r() {
        int i;
        br brVar = this.S;
        Drawable background = brVar.getBackground();
        tr trVar = this.a0;
        Rect rect = trVar.n;
        if (background != null) {
            background.getPadding(rect);
            i = csf.a(trVar) ? rect.right : -rect.left;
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
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.f = csf.a(trVar) ? (((width - paddingRight) - this.e) - this.Z) + i : paddingLeft + this.Z + i;
    }
}
