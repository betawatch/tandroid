// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cr extends RadioButton implements c0f {
    public final cq a;
    public final dx4 b;
    public final ds c;
    public wq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        a0f.a(context);
        xxe.a(getContext(), this);
        cq cqVar = new cq(this);
        this.a = cqVar;
        cqVar.e(attributeSet, R.attr.radioButtonStyle);
        dx4 dx4Var = new dx4(this);
        this.b = dx4Var;
        dx4Var.h(attributeSet, R.attr.radioButtonStyle);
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
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.b();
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
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            return dx4Var.g();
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
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.j(i);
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
        super.setFilters(((xvh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.q(mode);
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

    @Override // c0f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.c;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override // c0f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.c;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(h1h.a(getContext(), i));
    }
}
