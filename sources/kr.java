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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class kr extends TextView implements t0c {
    public final yx4 a;
    public final hr b;
    public final zq c;
    public aq d;
    public boolean e;
    public in6 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        r0c.a(context);
        this.e = false;
        this.f = null;
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, i);
        hr hrVar = new hr(this);
        this.b = hrVar;
        hrVar.f(attributeSet, i);
        hrVar.b();
        zq zqVar = new zq();
        zqVar.a = this;
        this.c = zqVar;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private aq getEmojiTextViewHelper() {
        aq aqVar = this.d;
        if (aqVar != null) {
            return aqVar;
        }
        aq aqVar2 = new aq(this);
        this.d = aqVar2;
        return aqVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (drc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (drc.b) {
            return super.getAutoSizeMinTextSize();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (drc.b) {
            return super.getAutoSizeStepGranularity();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (drc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        hr hrVar = this.b;
        return hrVar != null ? hrVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (drc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return hrVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w8f.d(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ir getSuperCaller() {
        in6 in6Var = this.f;
        if (in6Var != null) {
            return in6Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            jr jrVar = new jr(this);
            this.f = jrVar;
            return jrVar;
        }
        if (i < 26) {
            return in6Var;
        }
        in6 in6Var2 = new in6(this);
        this.f = in6Var2;
        return in6Var2;
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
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
                w8f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        zq zqVar;
        if (Build.VERSION.SDK_INT >= 28 || (zqVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = zqVar.b;
        return textClassifier == null ? yq.a(zqVar.a) : textClassifier;
    }

    public jq8 getTextMetricsParamsCompat() {
        return w8f.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        hr.h(editorInfo, onCreateInputConnection, this);
        ozd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hr hrVar = this.b;
        if (hrVar == null || drc.b) {
            return;
        }
        hrVar.i.a();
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
                w8f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hr hrVar = this.b;
        if (hrVar != null) {
            rr rrVar = hrVar.i;
            if (drc.b || !rrVar.f()) {
                return;
            }
            rrVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (drc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (drc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (drc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? pzd.a(context, i) : null, i2 != 0 ? pzd.a(context, i2) : null, i3 != 0 ? pzd.a(context, i3) : null, i4 != 0 ? pzd.a(context, i4) : null);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? pzd.a(context, i) : null, i2 != 0 ? pzd.a(context, i2) : null, i3 != 0 ? pzd.a(context, i3) : null, i4 != 0 ? pzd.a(context, i4) : null);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rse) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().s(i);
        } else {
            w8f.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().r(i);
        } else {
            w8f.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            hb8.i();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(kq8 kq8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        w8f.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.b;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.b;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        zq zqVar;
        if (Build.VERSION.SDK_INT >= 28 || (zqVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zqVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<kq8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(jq8 jq8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = jq8Var.b;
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
        getPaint().set(jq8Var.a);
        setBreakStrategy(jq8Var.c);
        setHyphenationFrequency(jq8Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = drc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            rr rrVar = hrVar.i;
            if (z || rrVar.f()) {
                return;
            }
            rrVar.g(f, i);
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
            paf pafVar = ofc.a;
            if (context == null) {
                eg6.i("Context cannot be null");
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
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    public kr(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
