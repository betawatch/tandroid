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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mq extends Button implements zdc {
    public final y35 a;
    public final qs b;
    public jr c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        xdc.a(context);
        ubc.a(getContext(), this);
        y35 y35Var = new y35(this);
        this.a = y35Var;
        y35Var.h(attributeSet, R.attr.buttonStyle);
        qs qsVar = new qs(this);
        this.b = qsVar;
        qsVar.f(attributeSet, R.attr.buttonStyle);
        qsVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.c;
        if (jrVar != null) {
            return jrVar;
        }
        jr jrVar2 = new jr(this);
        this.c = jrVar2;
        return jrVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.b();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j6d.b) {
            return super.getAutoSizeMaxTextSize();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (j6d.b) {
            return super.getAutoSizeMinTextSize();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (j6d.b) {
            return super.getAutoSizeStepGranularity();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (j6d.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        qs qsVar = this.b;
        return qsVar != null ? qsVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (j6d.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return qsVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qpf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.g();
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
        qs qsVar = this.b;
        if (qsVar == null || j6d.b) {
            return;
        }
        qsVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        qs qsVar = this.b;
        if (qsVar != null) {
            at atVar = qsVar.i;
            if (j6d.b || !atVar.f()) {
                return;
            }
            atVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (j6d.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (j6d.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (j6d.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qpf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((s8f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.q(mode);
        }
    }

    @Override // zdc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.b;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override // zdc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.b;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = j6d.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            at atVar = qsVar.i;
            if (z || atVar.f()) {
                return;
            }
            atVar.g(f, i);
        }
    }
}
