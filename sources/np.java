// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class np extends RadioButton implements dyb {
    public final no a;
    public final pw4 b;
    public final oq c;
    public hp d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        byb.a(context);
        ewb.a(getContext(), this);
        no noVar = new no(this);
        this.a = noVar;
        noVar.e(attributeSet, R.attr.radioButtonStyle);
        pw4 pw4Var = new pw4(this);
        this.b = pw4Var;
        pw4Var.h(attributeSet, R.attr.radioButtonStyle);
        oq oqVar = new oq(this);
        this.c = oqVar;
        oqVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private hp getEmojiTextViewHelper() {
        hp hpVar = this.d;
        if (hpVar != null) {
            return hpVar;
        }
        hp hpVar2 = new hp(this);
        this.d = hpVar2;
        return hpVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            pw4Var.b();
        }
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        no noVar = this.a;
        if (noVar != null) {
            noVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            return pw4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            return pw4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        no noVar = this.a;
        if (noVar != null) {
            return (ColorStateList) noVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        no noVar = this.a;
        if (noVar != null) {
            return (PorterDuff.Mode) noVar.b;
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
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            pw4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            pw4Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        no noVar = this.a;
        if (noVar != null) {
            if (noVar.e) {
                noVar.e = false;
            } else {
                noVar.e = true;
                noVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xpe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            pw4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        pw4 pw4Var = this.b;
        if (pw4Var != null) {
            pw4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.a = colorStateList;
            noVar.c = true;
            noVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.b = mode;
            noVar.d = true;
            noVar.a();
        }
    }

    @Override // dyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.c;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override // dyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.c;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(vwd.a(getContext(), i));
    }
}
