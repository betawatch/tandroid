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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mp extends Button implements ubc {
    public final u25 a;
    public final qr b;
    public jq c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        sbc.a(context);
        s9c.a(getContext(), this);
        u25 u25Var = new u25(this);
        this.a = u25Var;
        u25Var.h(attributeSet, R.attr.buttonStyle);
        qr qrVar = new qr(this);
        this.b = qrVar;
        qrVar.f(attributeSet, R.attr.buttonStyle);
        qrVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private jq getEmojiTextViewHelper() {
        jq jqVar = this.c;
        if (jqVar != null) {
            return jqVar;
        }
        jq jqVar2 = new jq(this);
        this.c = jqVar2;
        return jqVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.b();
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (z3d.b) {
            return super.getAutoSizeMaxTextSize();
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            return Math.round(qrVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (z3d.b) {
            return super.getAutoSizeMinTextSize();
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            return Math.round(qrVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (z3d.b) {
            return super.getAutoSizeStepGranularity();
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            return Math.round(qrVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (z3d.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        qr qrVar = this.b;
        return qrVar != null ? qrVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (z3d.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            return qrVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return dnf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.g();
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
        qr qrVar = this.b;
        if (qrVar == null || z3d.b) {
            return;
        }
        qrVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        qr qrVar = this.b;
        if (qrVar != null) {
            as asVar = qrVar.i;
            if (z3d.b || !asVar.f()) {
                return;
            }
            asVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (z3d.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (z3d.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (z3d.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(dnf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((f6f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.q(mode);
        }
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qr qrVar = this.b;
        qrVar.l(colorStateList);
        qrVar.b();
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qr qrVar = this.b;
        qrVar.m(mode);
        qrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = z3d.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            as asVar = qrVar.i;
            if (z || asVar.f()) {
                return;
            }
            asVar.g(f, i);
        }
    }
}
