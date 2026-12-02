// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ko extends Button implements fyb {
    public final ow4 a;
    public final oq b;
    public hp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        dyb.a(context);
        gwb.a(getContext(), this);
        ow4 ow4Var = new ow4(this);
        this.a = ow4Var;
        ow4Var.h(attributeSet, R.attr.buttonStyle);
        oq oqVar = new oq(this);
        this.b = oqVar;
        oqVar.f(attributeSet, R.attr.buttonStyle);
        oqVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private hp getEmojiTextViewHelper() {
        hp hpVar = this.c;
        if (hpVar != null) {
            return hpVar;
        }
        hp hpVar2 = new hp(this);
        this.c = hpVar2;
        return hpVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.b();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (moc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            return Math.round(oqVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (moc.b) {
            return super.getAutoSizeMinTextSize();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            return Math.round(oqVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (moc.b) {
            return super.getAutoSizeStepGranularity();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            return Math.round(oqVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (moc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        oq oqVar = this.b;
        return oqVar != null ? oqVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (moc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            return oqVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return z5f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        oq oqVar = this.b;
        if (oqVar == null || moc.b) {
            return;
        }
        oqVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        oq oqVar = this.b;
        if (oqVar != null) {
            yq yqVar = oqVar.i;
            if (moc.b || !yqVar.f()) {
                return;
            }
            yqVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (moc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (moc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (moc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(z5f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((ype) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.q(mode);
        }
    }

    @Override // fyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.b;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override // fyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.b;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = moc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            yq yqVar = oqVar.i;
            if (z || yqVar.f()) {
                return;
            }
            yqVar.g(f, i);
        }
    }
}
