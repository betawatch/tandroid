// default package

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class rs extends TextView implements exd {
    public final t35 a;
    public final os b;
    public final gs c;
    public hr d;
    public boolean e;
    public xv6 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cxd.a(context);
        this.e = false;
        this.f = null;
        yud.a(getContext(), this);
        t35 t35Var = new t35(this);
        this.a = t35Var;
        t35Var.h(attributeSet, i);
        os osVar = new os(this);
        this.b = osVar;
        osVar.f(attributeSet, i);
        osVar.b();
        gs gsVar = new gs();
        gsVar.a = this;
        this.c = gsVar;
        getEmojiTextViewHelper().a(attributeSet, i);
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ps getSuperCaller() {
        xv6 xv6Var = this.f;
        if (xv6Var != null) {
            return xv6Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            qs qsVar = new qs(this);
            this.f = qsVar;
            return qsVar;
        }
        if (i < 26) {
            return xv6Var;
        }
        xv6 xv6Var2 = new xv6(this);
        this.f = xv6Var2;
        return xv6Var2;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.h;
        if (future != null) {
            try {
                this.h = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                g9h.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        gs gsVar;
        if (Build.VERSION.SDK_INT >= 28 || (gsVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = gsVar.b;
        return textClassifier == null ? fs.a(gsVar.a) : textClassifier;
    }

    public l09 getTextMetricsParamsCompat() {
        return g9h.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        os.h(editorInfo, onCreateInputConnection, this);
        qyf.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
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

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.h;
        if (future != null) {
            try {
                this.h = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                g9h.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? uyf.a(context, i) : null, i2 != 0 ? uyf.a(context, i2) : null, i3 != 0 ? uyf.a(context, i3) : null, i4 != 0 ? uyf.a(context, i4) : null);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? uyf.a(context, i) : null, i2 != 0 ? uyf.a(context, i2) : null, i3 != 0 ? uyf.a(context, i3) : null, i4 != 0 ? uyf.a(context, i4) : null);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().y(i);
        } else {
            g9h.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().s(i);
        } else {
            g9h.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            lf8.d();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(m09 m09Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        g9h.a(this);
        throw null;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        gs gsVar;
        if (Build.VERSION.SDK_INT >= 28 || (gsVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            gsVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<m09> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(l09 l09Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = l09Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(l09Var.a);
        setBreakStrategy(l09Var.c);
        setHyphenationFrequency(l09Var.d);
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

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.e) {
            return;
        }
        if (typeface == null || i <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            eah eahVar = bce.a;
            if (context == null) {
                po6.j("Context cannot be null");
                return;
            }
            typeface2 = Typeface.create(typeface, i);
        }
        this.e = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.e = false;
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    public rs(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
