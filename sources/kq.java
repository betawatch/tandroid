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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kq extends Button implements exd {
    public final t35 a;
    public final os b;
    public hr c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        cxd.a(context);
        yud.a(getContext(), this);
        t35 t35Var = new t35(this);
        this.a = t35Var;
        t35Var.h(attributeSet, R.attr.buttonStyle);
        os osVar = new os(this);
        this.b = osVar;
        osVar.f(attributeSet, R.attr.buttonStyle);
        osVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private hr getEmojiTextViewHelper() {
        hr hrVar = this.c;
        if (hrVar != null) {
            return hrVar;
        }
        hr hrVar2 = new hr(this);
        this.c = hrVar2;
        return hrVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.b();
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (ppe.b) {
            return super.getAutoSizeMaxTextSize();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (ppe.b) {
            return super.getAutoSizeMinTextSize();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (ppe.b) {
            return super.getAutoSizeStepGranularity();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (ppe.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        os osVar = this.b;
        return osVar != null ? osVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (ppe.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        os osVar = this.b;
        if (osVar != null) {
            return osVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return g9h.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.g();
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
        os osVar = this.b;
        if (osVar == null || ppe.b) {
            return;
        }
        osVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        os osVar = this.b;
        if (osVar != null) {
            ys ysVar = osVar.i;
            if (ppe.b || !ysVar.f()) {
                return;
            }
            ysVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (ppe.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (ppe.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (ppe.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g9h.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((csg) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        os osVar = this.b;
        if (osVar != null) {
            osVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.q(mode);
        }
    }

    @Override // exd
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.b;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override // exd
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.b;
        osVar.m(mode);
        osVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        os osVar = this.b;
        if (osVar != null) {
            osVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = ppe.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            ys ysVar = osVar.i;
            if (z || ysVar.f()) {
                return;
            }
            ysVar.g(f, i);
        }
    }
}
