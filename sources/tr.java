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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class tr extends TextView implements ubc {
    public final u25 a;
    public final qr b;
    public final ir c;
    public jq d;
    public boolean e;
    public uu6 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        sbc.a(context);
        this.e = false;
        this.f = null;
        s9c.a(getContext(), this);
        u25 u25Var = new u25(this);
        this.a = u25Var;
        u25Var.h(attributeSet, i);
        qr qrVar = new qr(this);
        this.b = qrVar;
        qrVar.f(attributeSet, i);
        qrVar.b();
        ir irVar = new ir();
        irVar.a = this;
        this.c = irVar;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private jq getEmojiTextViewHelper() {
        jq jqVar = this.d;
        if (jqVar != null) {
            return jqVar;
        }
        jq jqVar2 = new jq(this);
        this.d = jqVar2;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public rr getSuperCaller() {
        uu6 uu6Var = this.f;
        if (uu6Var != null) {
            return uu6Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            sr srVar = new sr(this);
            this.f = srVar;
            return srVar;
        }
        if (i < 26) {
            return uu6Var;
        }
        uu6 uu6Var2 = new uu6(this);
        this.f = uu6Var2;
        return uu6Var2;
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
                dnf.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        ir irVar;
        if (Build.VERSION.SDK_INT >= 28 || (irVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = irVar.b;
        return textClassifier == null ? hr.a(irVar.a) : textClassifier;
    }

    public bz8 getTextMetricsParamsCompat() {
        return dnf.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        qr.h(editorInfo, onCreateInputConnection, this);
        sce.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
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
                dnf.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? tce.a(context, i) : null, i2 != 0 ? tce.a(context, i2) : null, i3 != 0 ? tce.a(context, i3) : null, i4 != 0 ? tce.a(context, i4) : null);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? tce.a(context, i) : null, i2 != 0 ? tce.a(context, i2) : null, i3 != 0 ? tce.a(context, i3) : null, i4 != 0 ? tce.a(context, i4) : null);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().T(i);
        } else {
            dnf.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i);
        } else {
            dnf.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            ce8.d();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(cz8 cz8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        dnf.a(this);
        throw null;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        ir irVar;
        if (Build.VERSION.SDK_INT >= 28 || (irVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            irVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<cz8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(bz8 bz8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = bz8Var.b;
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
        getPaint().set(bz8Var.a);
        setBreakStrategy(bz8Var.c);
        setHyphenationFrequency(bz8Var.d);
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
            eof eofVar = pqc.a;
            if (context == null) {
                nn6.k("Context cannot be null");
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
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    public tr(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
