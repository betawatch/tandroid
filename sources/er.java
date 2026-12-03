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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class er extends TextView implements xyb {
    public final ix4 a;
    public final br b;
    public final tq c;
    public up d;
    public boolean e;
    public hf9 f;
    public Future h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vyb.a(context);
        this.e = false;
        this.f = null;
        ywb.a(getContext(), this);
        ix4 ix4Var = new ix4(this);
        this.a = ix4Var;
        ix4Var.h(attributeSet, i);
        br brVar = new br(this);
        this.b = brVar;
        brVar.f(attributeSet, i);
        brVar.b();
        tq tqVar = new tq();
        tqVar.a = this;
        this.c = tqVar;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private up getEmojiTextViewHelper() {
        up upVar = this.d;
        if (upVar != null) {
            return upVar;
        }
        up upVar2 = new up(this);
        this.d = upVar2;
        return upVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.b();
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (gpc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (gpc.b) {
            return super.getAutoSizeMinTextSize();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (gpc.b) {
            return super.getAutoSizeStepGranularity();
        }
        br brVar = this.b;
        if (brVar != null) {
            return Math.round(brVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (gpc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        br brVar = this.b;
        return brVar != null ? brVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (gpc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        br brVar = this.b;
        if (brVar != null) {
            return brVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public cr getSuperCaller() {
        hf9 hf9Var = this.f;
        if (hf9Var != null) {
            return hf9Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            dr drVar = new dr(this);
            this.f = drVar;
            return drVar;
        }
        if (i < 26) {
            return hf9Var;
        }
        hf9 hf9Var2 = new hf9(this, (byte) 5);
        this.f = hf9Var2;
        return hf9Var2;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.g();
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
                x6f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        tq tqVar;
        if (Build.VERSION.SDK_INT >= 28 || (tqVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = tqVar.b;
        return textClassifier == null ? sq.a(tqVar.a) : textClassifier;
    }

    public so8 getTextMetricsParamsCompat() {
        return x6f.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        br.h(editorInfo, onCreateInputConnection, this);
        uxd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        br brVar = this.b;
        if (brVar == null || gpc.b) {
            return;
        }
        brVar.i.a();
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
                x6f.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        br brVar = this.b;
        if (brVar != null) {
            lr lrVar = brVar.i;
            if (gpc.b || !lrVar.f()) {
                return;
            }
            lrVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (gpc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (gpc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (gpc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? vxd.a(context, i) : null, i2 != 0 ? vxd.a(context, i2) : null, i3 != 0 ? vxd.a(context, i3) : null, i4 != 0 ? vxd.a(context, i4) : null);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? vxd.a(context, i) : null, i2 != 0 ? vxd.a(context, i2) : null, i3 != 0 ? vxd.a(context, i3) : null, i4 != 0 ? vxd.a(context, i4) : null);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((wqe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().e(i);
        } else {
            x6f.b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().c(i);
        } else {
            x6f.c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            yf8.d();
            return;
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(to8 to8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        x6f.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.q(mode);
        }
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.b;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.b;
        brVar.m(mode);
        brVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.b;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        tq tqVar;
        if (Build.VERSION.SDK_INT >= 28 || (tqVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            tqVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<to8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(so8 so8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = so8Var.b;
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
        getPaint().set(so8Var.a);
        setBreakStrategy(so8Var.c);
        setHyphenationFrequency(so8Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = gpc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        br brVar = this.b;
        if (brVar != null) {
            lr lrVar = brVar.i;
            if (z || lrVar.f()) {
                return;
            }
            lrVar.g(f, i);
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
            o8f o8fVar = rdc.a;
            if (context == null) {
                nf6.i("Context cannot be null");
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
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    public er(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
