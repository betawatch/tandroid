// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ar extends RadioButton implements gre {
    public final aq a;
    public final tz4 b;
    public final bs c;
    public uq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        ere.a(context);
        bpe.a(getContext(), this);
        aq aqVar = new aq(this);
        this.a = aqVar;
        aqVar.e(attributeSet, R.attr.radioButtonStyle);
        tz4 tz4Var = new tz4(this);
        this.b = tz4Var;
        tz4Var.h(attributeSet, R.attr.radioButtonStyle);
        bs bsVar = new bs(this);
        this.c = bsVar;
        bsVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private uq getEmojiTextViewHelper() {
        uq uqVar = this.d;
        if (uqVar != null) {
            return uqVar;
        }
        uq uqVar2 = new uq(this);
        this.d = uqVar2;
        return uqVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.b();
        }
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (ColorStateList) aqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (PorterDuff.Mode) aqVar.b;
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
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        aq aqVar = this.a;
        if (aqVar != null) {
            if (aqVar.e) {
                aqVar.e = false;
            } else {
                aqVar.e = true;
                aqVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rmh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.a = colorStateList;
            aqVar.c = true;
            aqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.b = mode;
            aqVar.d = true;
            aqVar.a();
        }
    }

    @Override // gre
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.c;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override // gre
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.c;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(wsg.a(getContext(), i));
    }
}
