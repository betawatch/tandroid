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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class rr extends TextView implements i1c {
    public final ay4 a;
    public final or b;
    public final gr c;
    public hq d;
    public boolean e;
    public no6 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g1c.a(context);
        this.e = false;
        this.f = null;
        lzb.a(getContext(), this);
        ay4 ay4Var = new ay4(this);
        this.a = ay4Var;
        ay4Var.h(attributeSet, i);
        or orVar = new or(this);
        this.b = orVar;
        orVar.f(attributeSet, i);
        orVar.b();
        gr grVar = new gr();
        grVar.a = this;
        this.c = grVar;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private hq getEmojiTextViewHelper() {
        hq hqVar = this.d;
        if (hqVar != null) {
            return hqVar;
        }
        hq hqVar2 = new hq(this);
        this.d = hqVar2;
        return hqVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.b();
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (mrc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (mrc.b) {
            return super.getAutoSizeMinTextSize();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (mrc.b) {
            return super.getAutoSizeStepGranularity();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (mrc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        or orVar = this.b;
        return orVar != null ? orVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (mrc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        or orVar = this.b;
        if (orVar != null) {
            return orVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i9f.d(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public pr getSuperCaller() {
        no6 no6Var = this.f;
        if (no6Var != null) {
            return no6Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            qr qrVar = new qr(this);
            this.f = qrVar;
            return qrVar;
        }
        if (i < 26) {
            return no6Var;
        }
        no6 no6Var2 = new no6(this);
        this.f = no6Var2;
        return no6Var2;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.g();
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
                i9f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        gr grVar;
        if (Build.VERSION.SDK_INT >= 28 || (grVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = grVar.b;
        return textClassifier == null ? fr.a(grVar.a) : textClassifier;
    }

    public er8 getTextMetricsParamsCompat() {
        return i9f.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        or.h(editorInfo, onCreateInputConnection, this);
        a0e.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        or orVar = this.b;
        if (orVar == null || mrc.b) {
            return;
        }
        orVar.i.a();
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
                i9f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        or orVar = this.b;
        if (orVar != null) {
            yr yrVar = orVar.i;
            if (mrc.b || !yrVar.f()) {
                return;
            }
            yrVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (mrc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (mrc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (mrc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? b0e.a(context, i) : null, i2 != 0 ? b0e.a(context, i2) : null, i3 != 0 ? b0e.a(context, i3) : null, i4 != 0 ? b0e.a(context, i4) : null);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? b0e.a(context, i) : null, i2 != 0 ? b0e.a(context, i2) : null, i3 != 0 ? b0e.a(context, i3) : null, i4 != 0 ? b0e.a(context, i4) : null);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i9f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((cte) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().y0(i);
        } else {
            i9f.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g0(i);
        } else {
            i9f.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            dc8.i();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(fr8 fr8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        i9f.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    @Override // i1c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.b;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override // i1c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.b;
        orVar.m(mode);
        orVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        or orVar = this.b;
        if (orVar != null) {
            orVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        gr grVar;
        if (Build.VERSION.SDK_INT >= 28 || (grVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            grVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<fr8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(er8 er8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = er8Var.b;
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
        getPaint().set(er8Var.a);
        setBreakStrategy(er8Var.c);
        setHyphenationFrequency(er8Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = mrc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            yr yrVar = orVar.i;
            if (z || yrVar.f()) {
                return;
            }
            yrVar.g(f, i);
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
            bbf bbfVar = wfc.a;
            if (context == null) {
                ih6.i("Context cannot be null");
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
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    public rr(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
