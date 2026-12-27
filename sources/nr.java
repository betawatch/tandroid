// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nr extends RadioButton implements exd {
    public final nq a;
    public final t35 b;
    public final os c;
    public hr d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        cxd.a(context);
        yud.a(getContext(), this);
        nq nqVar = new nq(this);
        this.a = nqVar;
        nqVar.e(attributeSet, R.attr.radioButtonStyle);
        t35 t35Var = new t35(this);
        this.b = t35Var;
        t35Var.h(attributeSet, R.attr.radioButtonStyle);
        os osVar = new os(this);
        this.c = osVar;
        osVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private hr getEmojiTextViewHelper() {
        hr hrVar = this.d;
        if (hrVar != null) {
            return hrVar;
        }
        hr hrVar2 = new hr(this);
        this.d = hrVar2;
        return hrVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.b();
        }
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        t35 t35Var = this.b;
        if (t35Var != null) {
            return t35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t35 t35Var = this.b;
        if (t35Var != null) {
            return t35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (ColorStateList) nqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (PorterDuff.Mode) nqVar.b;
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
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.j(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        nq nqVar = this.a;
        if (nqVar != null) {
            if (nqVar.e) {
                nqVar.e = false;
            } else {
                nqVar.e = true;
                nqVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((csg) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.a = colorStateList;
            nqVar.c = true;
            nqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.b = mode;
            nqVar.d = true;
            nqVar.a();
        }
    }

    @Override // exd
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.c;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override // exd
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.c;
        osVar.m(mode);
        osVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(uyf.a(getContext(), i));
    }
}
