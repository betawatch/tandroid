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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ts extends TextView implements pcc {
    public final w35 a;
    public final qs b;
    public final is c;
    public jr d;
    public boolean e;
    public bw6 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ncc.a(context);
        this.e = false;
        this.f = null;
        lac.a(getContext(), this);
        w35 w35Var = new w35(this);
        this.a = w35Var;
        w35Var.h(attributeSet, i);
        qs qsVar = new qs(this);
        this.b = qsVar;
        qsVar.f(attributeSet, i);
        qsVar.b();
        is isVar = new is();
        isVar.a = this;
        this.c = isVar;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.d;
        if (jrVar != null) {
            return jrVar;
        }
        jr jrVar2 = new jr(this);
        this.d = jrVar2;
        return jrVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.b();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (y4d.b) {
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
        if (y4d.b) {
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
        if (y4d.b) {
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
        if (y4d.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        qs qsVar = this.b;
        return qsVar != null ? qsVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (y4d.b) {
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
        return kof.d(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public rs getSuperCaller() {
        bw6 bw6Var = this.f;
        if (bw6Var != null) {
            return bw6Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            ss ssVar = new ss(this);
            this.f = ssVar;
            return ssVar;
        }
        if (i < 26) {
            return bw6Var;
        }
        bw6 bw6Var2 = new bw6(this);
        this.f = bw6Var2;
        return bw6Var2;
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.g();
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
                kof.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        is isVar;
        if (Build.VERSION.SDK_INT >= 28 || (isVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = isVar.b;
        return textClassifier == null ? hs.a(isVar.a) : textClassifier;
    }

    public pz8 getTextMetricsParamsCompat() {
        return kof.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        qs.h(editorInfo, onCreateInputConnection, this);
        bee.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qs qsVar = this.b;
        if (qsVar == null || y4d.b) {
            return;
        }
        qsVar.i.a();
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
                kof.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        qs qsVar = this.b;
        if (qsVar != null) {
            at atVar = qsVar.i;
            if (y4d.b || !atVar.f()) {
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
        if (y4d.b) {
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
        if (y4d.b) {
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
        if (y4d.b) {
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
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? fee.a(context, i) : null, i2 != 0 ? fee.a(context, i2) : null, i3 != 0 ? fee.a(context, i3) : null, i4 != 0 ? fee.a(context, i4) : null);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? fee.a(context, i) : null, i2 != 0 ? fee.a(context, i2) : null, i3 != 0 ? fee.a(context, i3) : null, i4 != 0 ? fee.a(context, i4) : null);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(kof.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((n7f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().S(i);
        } else {
            kof.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i);
        } else {
            kof.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            qe8.d();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(qz8 qz8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        kof.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    @Override // pcc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.b;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override // pcc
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
    public void setTextClassifier(TextClassifier textClassifier) {
        is isVar;
        if (Build.VERSION.SDK_INT >= 28 || (isVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            isVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<qz8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(pz8 pz8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = pz8Var.b;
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
        getPaint().set(pz8Var.a);
        setBreakStrategy(pz8Var.c);
        setHyphenationFrequency(pz8Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = y4d.b;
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
            jpf jpfVar = orc.a;
            if (context == null) {
                to6.k("Context cannot be null");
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
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    public ts(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
