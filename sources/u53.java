// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MotionEvent;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class u53 extends xv3 implements tue {
    public final wue i2;
    public final lh3 j2;
    public Runnable k2;
    public int l2;

    public u53(int i, wue wueVar, Context context) {
        super(context, wueVar);
        this.i2 = wueVar;
        this.j2 = new lh3(getContext(), new t53());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.l2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(pm.M(18.0f), pm.M(4.0f), pm.M(18.0f), pm.M(12.0f));
        bwe.X(this, ave.Fe, wueVar);
        bwe.G(this, ave.Sc, wueVar);
        bwe.C(this, ave.fg, wueVar);
        int i2 = ave.Ge;
        bwe.l(this, 34, i2, wueVar);
        bwe.D(this, i2, wueVar);
        bwe.l(this, 30, ave.He, wueVar);
        bwe.l(this, 36, ave.gg, wueVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new au0((c92) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((ta[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ta.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            ta taVar = new ta(this.i2);
            ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, ws7.d4);
            ofInt.addUpdateListener(new sa(taVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(taVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void L(boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (ta taVar : (ta[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ta.class)) {
            kv2 kv2Var = new kv2(this, taVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, 0);
                ofInt.addUpdateListener(new sa(taVar, this, (byte) 1));
                ofInt.addListener(new g0(kv2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                kv2Var.run();
            }
        }
    }

    @Override // bw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!((GestureDetector) this.j2.b).onTouchEvent(motionEvent) || isLongClickable()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public int getEditTextSelectionEnd() {
        int selectionEnd = getSelectionEnd();
        if (selectionEnd < 0) {
            return 0;
        }
        return selectionEnd;
    }

    public int getEditTextSelectionStart() {
        int selectionStart = getSelectionStart();
        if (selectionStart < 0) {
            return 0;
        }
        return selectionStart;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return getPaint().getFontMetricsInt();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        menu.clear();
        menu.add(R.id.menu_delete, R.id.menu_delete, 0, rf6.M0(2131751521, null));
    }

    @Override // bw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (!hasSelection() || ((ta[]) getText().getSpans(i, i2, ta.class)).length == 0) {
            return;
        }
        setSelection(i, i2 - 1);
    }

    public void setMaxLength(int i) {
        if (this.l2 != i) {
            this.l2 = i;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void setOnFocused(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override // tue
    public final void updateColors() {
        wue wueVar = this.i2;
        try {
            setHintColor(ave.u0(ave.Ge, wueVar));
            setCursorColor(ave.u0(ave.He, wueVar));
            setHandlesColor(ave.u0(ave.gg, wueVar));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
