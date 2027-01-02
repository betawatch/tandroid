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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class q43 extends ou3 implements xue {
    public final ave i2;
    public final ya3 j2;
    public Runnable k2;
    public int l2;

    public q43(int i, ave aveVar, Context context) {
        super(context, aveVar);
        this.i2 = aveVar;
        this.j2 = new ya3(getContext(), new p43());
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
        fwe.X(this, eve.Fe, aveVar);
        fwe.G(this, eve.Sc, aveVar);
        fwe.C(this, eve.fg, aveVar);
        int i2 = eve.Ge;
        fwe.l(this, 34, i2, aveVar);
        fwe.D(this, i2, aveVar);
        fwe.l(this, 30, eve.He, aveVar);
        fwe.l(this, 36, eve.gg, aveVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new xt0((l82) this, (byte) 4));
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
            ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, jq7.d4);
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
            mu2 mu2Var = new mu2(this, taVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, 0);
                ofInt.addUpdateListener(new sa(taVar, this, (byte) 1));
                ofInt.addListener(new g0(mu2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                mu2Var.run();
            }
        }
    }

    @Override // su3, android.view.View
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
        menu.add(R.id.menu_delete, R.id.menu_delete, 0, md6.M0(2131751521, null));
    }

    @Override // su3, android.widget.TextView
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

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.i2;
        try {
            setHintColor(eve.u0(eve.Ge, aveVar));
            setCursorColor(eve.u0(eve.He, aveVar));
            setHandlesColor(eve.u0(eve.gg, aveVar));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
