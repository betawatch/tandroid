// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oq extends RadioButton implements a3c {
    public final op a;
    public final oy4 b;
    public final pr c;
    public iq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        y2c.a(context);
        c1c.a(getContext(), this);
        op opVar = new op(this);
        this.a = opVar;
        opVar.e(attributeSet, R.attr.radioButtonStyle);
        oy4 oy4Var = new oy4(this);
        this.b = oy4Var;
        oy4Var.h(attributeSet, R.attr.radioButtonStyle);
        pr prVar = new pr(this);
        this.c = prVar;
        prVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private iq getEmojiTextViewHelper() {
        iq iqVar = this.d;
        if (iqVar != null) {
            return iqVar;
        }
        iq iqVar2 = new iq(this);
        this.d = iqVar2;
        return iqVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            oy4Var.b();
        }
        pr prVar = this.c;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        op opVar = this.a;
        if (opVar != null) {
            opVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            return oy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            return oy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        op opVar = this.a;
        if (opVar != null) {
            return (ColorStateList) opVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        op opVar = this.a;
        if (opVar != null) {
            return (PorterDuff.Mode) opVar.b;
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
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            oy4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            oy4Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        op opVar = this.a;
        if (opVar != null) {
            if (opVar.e) {
                opVar.e = false;
            } else {
                opVar.e = true;
                opVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.c;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.c;
        if (prVar != null) {
            prVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((zue) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            oy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oy4 oy4Var = this.b;
        if (oy4Var != null) {
            oy4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        op opVar = this.a;
        if (opVar != null) {
            opVar.a = colorStateList;
            opVar.c = true;
            opVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        op opVar = this.a;
        if (opVar != null) {
            opVar.b = mode;
            opVar.d = true;
            opVar.a();
        }
    }

    @Override // a3c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        pr prVar = this.c;
        prVar.l(colorStateList);
        prVar.b();
    }

    @Override // a3c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        pr prVar = this.c;
        prVar.m(mode);
        prVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(u1e.a(getContext(), i));
    }
}
