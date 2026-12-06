// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class en9 extends fw3 implements kvb {
    public int A2;
    public final bn9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final bn9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public cq9 M2;
    public boolean N2;
    public final zm9 O2;
    public dn9 f2;
    public cn9 g2;
    public final nvb h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public ta6 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final l52 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public en9(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.i2 = uic.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new l52(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new bn9(this, (byte) 0);
        this.C2 = svb.G6;
        this.H2 = new bn9(this, (byte) 1);
        this.O2 = new zm9(this, (byte) 0);
        this.h2 = nvbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        f58 f58Var = new f58((byte) 3);
        im2 im2Var = new im2(this, (byte) 1);
        setCustomSelectionActionModeCallback(f58Var);
        setCustomInsertionActionModeCallback(im2Var);
        setOnLongClickListener(new rt(this, (byte) 12));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new t6(this, (byte) 20));
        addTextChangedListener(new an9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override // fw3
    public final egc C(String str) {
        return mt9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            cq9[] cq9VarArr = (cq9[]) text.getSpans(0, text.length(), cq9.class);
            for (cq9 cq9Var : cq9VarArr) {
                cq9Var.d(text);
            }
            for (cq9 cq9Var2 : cq9VarArr) {
                cq9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void L() {
        fo4 fo4Var = this.Z0;
        if (fo4Var != null) {
            try {
                fo4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final cq9 M(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (cq9 cq9Var : (cq9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), cq9.class)) {
                int spanStart = text.getSpanStart(cq9Var);
                int spanEnd = text.getSpanEnd(cq9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - ul.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + ul.M(2.0f)) {
                        return cq9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void N() {
        int max = Math.max(0, getSelectionStart());
        int max2 = Math.max(0, getSelectionEnd());
        if (max > max2) {
            max2 = max;
            max = max2;
        }
        this.k2 = true;
        getText().replace(max, max2, "\n");
        this.k2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (this.p2) {
            this.q2 = true;
            int M = ul.M(2.0f);
            CharSequence hint = getHint();
            if (length() != 0 || getWidth() <= 0 || TextUtils.isEmpty(hint)) {
                super.setGravity(17);
                setPadding(M, getPaddingTop(), M, getPaddingBottom());
            } else {
                int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
                super.setGravity(51);
                setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
            }
            this.q2 = false;
        }
    }

    public final void P() {
        dn9 dn9Var = this.f2;
        if (dn9Var != null) {
            dn9Var.d(this);
        }
        requestFocus();
        ul.G3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new zm9(this, (byte) 1));
    }

    @Override // fw3, op4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        mt9.o(text, i2, min, i, true, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        dw3 dw3Var = this.U1;
        if (dw3Var != null) {
            dw3Var.n();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // fw3, op4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.r2 = false;
        }
        mt9.o(text, i2, min, i, false, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        dw3 dw3Var = this.U1;
        if (dw3Var != null) {
            dw3Var.n();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // fw3, op4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return mt9.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        dn9 dn9Var;
        if (keyEvent.getKeyCode() != 61) {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode != 66 && keyCode != 160) || this.f2 == null || this.o2) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0) {
                boolean z = (keyEvent.getFlags() & 2) != 0;
                if (this.l2 && (z || keyEvent.isShiftPressed())) {
                    N();
                    return true;
                }
                this.f2.P(this);
            }
        } else if (keyEvent.getAction() == 0 && (dn9Var = this.f2) != null) {
            dn9Var.R(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public nvb getResourcesProvider() {
        return this.h2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.view.View
    public final void onDetachedFromWindow() {
        ul.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (cq9 cq9Var : (cq9[]) text.getSpans(0, text.length(), cq9.class)) {
                fr9 fr9Var = cq9Var.b;
                if (fr9Var != null && cq9Var.c == this) {
                    fr9Var.h = null;
                    fr9Var.a.a.h(this);
                    cq9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // fw3, org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        ta6 ta6Var = null;
        if (layout == null) {
            this.s2 = null;
            this.u2 = null;
            this.v2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.w2 || layout != this.u2 || text.length() != this.v2) {
                this.w2 = false;
                this.u2 = layout;
                this.v2 = text.length();
                this.s2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    kub[] kubVarArr = (kub[]) spanned.getSpans(0, spanned.length(), kub.class);
                    int length = kubVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        kub kubVar = kubVarArr[i2];
                        int i3 = kubVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(kubVar);
                            int spanEnd = spanned.getSpanEnd(kubVar);
                            ta6Var = ta6Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (ta6Var == null) {
                                    ta6 ta6Var2 = new ta6(true);
                                    ta6Var2.n = false;
                                    ta6Var = ta6Var2;
                                }
                                ta6Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -ul.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? ul.M(2.0f) : 0;
                                if (M != 0) {
                                    i = ul.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                ta6Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, ta6Var);
                            }
                        }
                        i2++;
                        ta6Var = ta6Var;
                    }
                    if (ta6Var != null) {
                        ta6Var.n = true;
                    }
                    this.s2 = ta6Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(ta6.c());
            }
            this.t2.setColor(svb.w0(svb.K6, this.h2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.P);
            canvas.drawPath(this.s2, this.t2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.f2 != null) {
            this.z2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.f2.F();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.E(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // jw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        dn9 dn9Var = this.f2;
        if (dn9Var != null) {
            dn9Var.q(this, i, i2);
        }
    }

    @Override // jw3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override // fw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        dn9 dn9Var;
        dn9 dn9Var2;
        if (i == 16908319 && (dn9Var2 = this.f2) != null && dn9Var2.i()) {
            return true;
        }
        if (i == 16908322 && (dn9Var = this.f2) != null && dn9Var.w(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.d(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            dq6 dq6Var = null;
            zm9 zm9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                cq9 M = M(motionEvent.getX(), motionEvent.getY());
                this.M2 = M;
                if (M != null && this.g2 != null) {
                    this.N2 = false;
                    M.b().a.m(true);
                    ul.r(zm9Var);
                    ul.f3(zm9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                cq9 cq9Var = this.M2;
                if (cq9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == cq9Var;
                    if (!z2 || z) {
                        cq9Var.b().a.m(false);
                        ul.r(zm9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((oo9) this.g2).a(this, cq9Var, false);
                        }
                        this.N2 = false;
                    }
                    return true;
                }
                if (motionEvent.getAction() == 1) {
                    if (this.L2 == 0) {
                        this.L2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.I2;
                    float y = motionEvent.getY() - this.J2;
                    float f = (y * y) + (x * x);
                    int i2 = this.L2;
                    if (f <= i2 * i2 && motionEvent.getEventTime() - this.K2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - ul.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + ul.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                dq6[] dq6VarArr = (dq6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), dq6.class);
                                int length = dq6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    dq6 dq6Var2 = dq6VarArr[i];
                                    int spanStart = text.getSpanStart(dq6Var2);
                                    int spanEnd = text.getSpanEnd(dq6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - ul.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + ul.M(2.0f)) {
                                            dq6Var = dq6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (dq6Var != null) {
                            o92.o0(getContext(), dq6Var.a, new j75(this, dq6Var, (byte) 27), this.h2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.m2 == z) {
            return;
        }
        this.m2 = z;
        this.E2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.o2 = z;
    }

    public void setAutoBold(boolean z) {
        this.r2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.y2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        if (z) {
            O();
        } else {
            int M = ul.M(2.0f);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (!this.q2) {
            this.p2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(cn9 cn9Var) {
        this.g2 = cn9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        K();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.A2 = -1;
            return;
        }
        if (isFocused() && SystemClock.uptimeMillis() - this.z2 < 500) {
            if (this.A2 < 0) {
                postDelayed(this.B2, 500L);
            }
            this.A2 = i;
        } else {
            this.A2 = -1;
            super.setInputType(i);
            if (!isFocused() || (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) == null) {
                return;
            }
            inputMethodManager.restartInput(this);
        }
    }

    public void setListener(dn9 dn9Var) {
        this.f2 = dn9Var;
    }

    public void setLocked(boolean z) {
        l52 l52Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            l52Var = this.x2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == l52Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = l52Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override // jw3, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (this.F2) {
            return;
        }
        this.D2 = true;
    }

    public void setTextColorKey(int i) {
        this.C2 = i;
        this.D2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.j2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.j2 = false;
    }

    @Override // kvb
    public final void updateColors() {
        int w0;
        this.F2 = true;
        try {
            boolean z = this.D2;
            nvb nvbVar = this.h2;
            if (!z && getCurrentTextColor() != (w0 = svb.w0(this.C2, nvbVar))) {
                setTextColor(w0);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                this.G2 = this.m2 ? svb.r1(0.5f, svb.w0(svb.Di, nvbVar)) : svb.w0(svb.H6, nvbVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int w02 = svb.w0(svb.Xc, nvbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != w02) {
                setLinkTextColor(w02);
            }
            setCursorColor(svb.w0(svb.G6, nvbVar));
            setHandlesColor(svb.w0(svb.l6, nvbVar));
            boolean h1 = svb.h1();
            bn9 bn9Var = this.H2;
            if (h1) {
                removeCallbacks(bn9Var);
                postDelayed(bn9Var, 100L);
            } else {
                removeCallbacks(bn9Var);
                K();
            }
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
