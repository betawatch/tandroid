// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cr extends RadioButton implements h0f {
    public final cq a;
    public final jv4 b;
    public final ds c;
    public wq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        f0f.a(context);
        bye.a(getContext(), this);
        cq cqVar = new cq(this);
        this.a = cqVar;
        cqVar.e(attributeSet, R.attr.radioButtonStyle);
        jv4 jv4Var = new jv4(this);
        this.b = jv4Var;
        jv4Var.h(attributeSet, R.attr.radioButtonStyle);
        ds dsVar = new ds(this);
        this.c = dsVar;
        dsVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.d;
        if (wqVar != null) {
            return wqVar;
        }
        wq wqVar2 = new wq(this);
        this.d = wqVar2;
        return wqVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.b();
        }
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            return jv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            return jv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (ColorStateList) cqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (PorterDuff.Mode) cqVar.b;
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
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        cq cqVar = this.a;
        if (cqVar != null) {
            if (cqVar.e) {
                cqVar.e = false;
            } else {
                cqVar.e = true;
                cqVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((yvh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.a = colorStateList;
            cqVar.c = true;
            cqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.b = mode;
            cqVar.d = true;
            cqVar.a();
        }
    }

    @Override // h0f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.c;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override // h0f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.c;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a1h.a(getContext(), i));
    }
}
