// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pr extends RadioButton implements pcc {
    public final pq a;
    public final w35 b;
    public final qs c;
    public jr d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        ncc.a(context);
        lac.a(getContext(), this);
        pq pqVar = new pq(this);
        this.a = pqVar;
        pqVar.e(attributeSet, R.attr.radioButtonStyle);
        w35 w35Var = new w35(this);
        this.b = w35Var;
        w35Var.h(attributeSet, R.attr.radioButtonStyle);
        qs qsVar = new qs(this);
        this.c = qsVar;
        qsVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.d;
        if (jrVar != null) {
            return jrVar;
        }
        jr jrVar2 = new jr(this);
        this.d = jrVar2;
        return jrVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.b();
        }
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (ColorStateList) pqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (PorterDuff.Mode) pqVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        pq pqVar = this.a;
        if (pqVar != null) {
            if (pqVar.e) {
                pqVar.e = false;
            } else {
                pqVar.e = true;
                pqVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((n7f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.a = colorStateList;
            pqVar.c = true;
            pqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.b = mode;
            pqVar.d = true;
            pqVar.a();
        }
    }

    @Override // pcc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.c;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override // pcc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.c;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(fee.a(getContext(), i));
    }
}
