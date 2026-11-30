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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lo extends Button implements xwb {
    public final sv4 a;
    public final pq b;
    public ip c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        vwb.a(context);
        zub.a(getContext(), this);
        sv4 sv4Var = new sv4(this);
        this.a = sv4Var;
        sv4Var.h(attributeSet, R.attr.buttonStyle);
        pq pqVar = new pq(this);
        this.b = pqVar;
        pqVar.f(attributeSet, R.attr.buttonStyle);
        pqVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private ip getEmojiTextViewHelper() {
        ip ipVar = this.c;
        if (ipVar != null) {
            return ipVar;
        }
        ip ipVar2 = new ip(this);
        this.c = ipVar2;
        return ipVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.b();
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (enc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            return Math.round(pqVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (enc.b) {
            return super.getAutoSizeMinTextSize();
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            return Math.round(pqVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (enc.b) {
            return super.getAutoSizeStepGranularity();
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            return Math.round(pqVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (enc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        pq pqVar = this.b;
        return pqVar != null ? pqVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (enc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            return pqVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return t4f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.g();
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
        pq pqVar = this.b;
        if (pqVar == null || enc.b) {
            return;
        }
        pqVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        pq pqVar = this.b;
        if (pqVar != null) {
            zq zqVar = pqVar.i;
            if (enc.b || !zqVar.f()) {
                return;
            }
            zqVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (enc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (enc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (enc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(t4f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((uoe) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.q(mode);
        }
    }

    @Override // xwb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        pq pqVar = this.b;
        pqVar.l(colorStateList);
        pqVar.b();
    }

    @Override // xwb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        pq pqVar = this.b;
        pqVar.m(mode);
        pqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        pq pqVar = this.b;
        if (pqVar != null) {
            pqVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = enc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        pq pqVar = this.b;
        if (pqVar != null) {
            zq zqVar = pqVar.i;
            if (z || zqVar.f()) {
                return;
            }
            zqVar.g(f, i);
        }
    }
}
