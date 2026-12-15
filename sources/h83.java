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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class h83 extends yw3 implements xxb {
    public final ayb f2;
    public final xl4 g2;
    public Runnable h2;
    public int i2;

    public h83(int i, ayb aybVar, Context context) {
        super(context, aybVar);
        this.f2 = aybVar;
        this.g2 = new xl4(getContext(), new g83());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(bm.M(18.0f), bm.M(4.0f), bm.M(18.0f), bm.M(12.0f));
        gzb.X(this, eyb.Fe, aybVar);
        gzb.G(this, eyb.Sc, aybVar);
        gzb.C(this, eyb.fg, aybVar);
        int i2 = eyb.Ge;
        gzb.l(this, 34, i2, aybVar);
        gzb.D(this, i2, aybVar);
        gzb.l(this, 30, eyb.He, aybVar);
        gzb.l(this, 36, eyb.gg, aybVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new cu0((oa2) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((ta[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ta.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            ta taVar = new ta(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, sv7.d4);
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
            ty2 ty2Var = new ty2(this, taVar, (byte) 21);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, 0);
                ofInt.addUpdateListener(new sa(taVar, this, (byte) 1));
                ofInt.addListener(new h0(ty2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                ty2Var.run();
            }
        }
    }

    @Override // cx3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!((GestureDetector) this.g2.b).onTouchEvent(motionEvent) || isLongClickable()) {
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
        menu.add(R.id.menu_delete, R.id.menu_delete, 0, ii6.M0(2131751557, null));
    }

    @Override // cx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (!hasSelection() || ((ta[]) getText().getSpans(i, i2, ta.class)).length == 0) {
            return;
        }
        setSelection(i, i2 - 1);
    }

    public void setMaxLength(int i) {
        if (this.i2 != i) {
            this.i2 = i;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void setOnFocused(Runnable runnable) {
        this.h2 = runnable;
    }

    @Override // xxb
    public final void updateColors() {
        ayb aybVar = this.f2;
        try {
            setHintColor(eyb.u0(eyb.Ge, aybVar));
            setCursorColor(eyb.u0(eyb.He, aybVar));
            setHandlesColor(eyb.u0(eyb.gg, aybVar));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
