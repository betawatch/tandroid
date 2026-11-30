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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class tj9 extends lu3 implements qrb {
    public int A2;
    public final qj9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final qj9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public sm9 M2;
    public boolean N2;
    public final oj9 O2;
    public sj9 f2;
    public rj9 g2;
    public final trb h2;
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
    public l86 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final c42 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public tj9(Context context, trb trbVar) {
        super(context, trbVar);
        this.i2 = wec.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new c42(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new qj9(this, (byte) 0);
        this.C2 = xrb.G6;
        this.H2 = new qj9(this, (byte) 1);
        this.O2 = new oj9(this, (byte) 0);
        this.h2 = trbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        w18 w18Var = new w18((byte) 3);
        xk2 xk2Var = new xk2(this, (byte) 1);
        setCustomSelectionActionModeCallback(w18Var);
        setCustomInsertionActionModeCallback(xk2Var);
        setOnLongClickListener(new ys(this, (byte) 12));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new j(this, (byte) 21));
        addTextChangedListener(new pj9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override // lu3
    public final gcc B(String str) {
        return cq9.k(str);
    }

    public final void J() {
        Editable text = getText();
        if (text != null) {
            sm9[] sm9VarArr = (sm9[]) text.getSpans(0, text.length(), sm9.class);
            for (sm9 sm9Var : sm9VarArr) {
                sm9Var.d(text);
            }
            for (sm9 sm9Var2 : sm9VarArr) {
                sm9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void K() {
        dm4 dm4Var = this.Z0;
        if (dm4Var != null) {
            try {
                dm4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final sm9 L(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (sm9 sm9Var : (sm9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), sm9.class)) {
                int spanStart = text.getSpanStart(sm9Var);
                int spanEnd = text.getSpanEnd(sm9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - hl.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + hl.M(2.0f)) {
                        return sm9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void M() {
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

    public final void N() {
        if (this.p2) {
            this.q2 = true;
            int M = hl.M(2.0f);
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

    public final void O() {
        sj9 sj9Var = this.f2;
        if (sj9Var != null) {
            sj9Var.e(this);
        }
        requestFocus();
        hl.F3(this);
    }

    public final void P() {
        K();
        if (isFocused()) {
            clearFocus();
        }
        O();
        K();
        post(new oj9(this, (byte) 1));
    }

    @Override // lu3, mn4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        cq9.o(text, i2, min, i, true, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        ju3 ju3Var = this.U1;
        if (ju3Var != null) {
            ju3Var.n();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // lu3, mn4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.r2 = false;
        }
        cq9.o(text, i2, min, i, false, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        ju3 ju3Var = this.U1;
        if (ju3Var != null) {
            ju3Var.n();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // lu3, mn4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return cq9.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        sj9 sj9Var;
        if (keyEvent.getKeyCode() != 61) {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode != 66 && keyCode != 160) || this.f2 == null || this.o2) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0) {
                boolean z = (keyEvent.getFlags() & 2) != 0;
                if (this.l2 && (z || keyEvent.isShiftPressed())) {
                    M();
                    return true;
                }
                this.f2.Q(this);
            }
        } else if (keyEvent.getAction() == 0 && (sj9Var = this.f2) != null) {
            sj9Var.S(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public trb getResourcesProvider() {
        return this.h2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.view.View
    public final void onDetachedFromWindow() {
        hl.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (sm9 sm9Var : (sm9[]) text.getSpans(0, text.length(), sm9.class)) {
                vn9 vn9Var = sm9Var.b;
                if (vn9Var != null && sm9Var.c == this) {
                    vn9Var.h = null;
                    vn9Var.a.a.h(this);
                    sm9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // lu3, org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        l86 l86Var = null;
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
                    qqb[] qqbVarArr = (qqb[]) spanned.getSpans(0, spanned.length(), qqb.class);
                    int length = qqbVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        qqb qqbVar = qqbVarArr[i2];
                        int i3 = qqbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(qqbVar);
                            int spanEnd = spanned.getSpanEnd(qqbVar);
                            l86Var = l86Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (l86Var == null) {
                                    l86 l86Var2 = new l86(true);
                                    l86Var2.n = false;
                                    l86Var = l86Var2;
                                }
                                l86Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -hl.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? hl.M(2.0f) : 0;
                                if (M != 0) {
                                    i = hl.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                l86Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, l86Var);
                            }
                        }
                        i2++;
                        l86Var = l86Var;
                    }
                    if (l86Var != null) {
                        l86Var.n = true;
                    }
                    this.s2 = l86Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(l86.c());
            }
            this.t2.setColor(xrb.v0(xrb.K6, this.h2) & 872415231);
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

    @Override // pu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        sj9 sj9Var = this.f2;
        if (sj9Var != null) {
            sj9Var.q(this, i, i2);
        }
    }

    @Override // pu3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        N();
    }

    @Override // lu3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        sj9 sj9Var;
        sj9 sj9Var2;
        if (i == 16908319 && (sj9Var2 = this.f2) != null && sj9Var2.h()) {
            return true;
        }
        if (i == 16908322 && (sj9Var = this.f2) != null && sj9Var.v(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.e(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            vn6 vn6Var = null;
            oj9 oj9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                sm9 L = L(motionEvent.getX(), motionEvent.getY());
                this.M2 = L;
                if (L != null && this.g2 != null) {
                    this.N2 = false;
                    L.b().a.m(true);
                    hl.r(oj9Var);
                    hl.e3(oj9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                sm9 sm9Var = this.M2;
                if (sm9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && L(motionEvent.getX(), motionEvent.getY()) == sm9Var;
                    if (!z2 || z) {
                        sm9Var.b().a.m(false);
                        hl.r(oj9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((dl9) this.g2).a(this, sm9Var, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - hl.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + hl.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                vn6[] vn6VarArr = (vn6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), vn6.class);
                                int length = vn6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    vn6 vn6Var2 = vn6VarArr[i];
                                    int spanStart = text.getSpanStart(vn6Var2);
                                    int spanEnd = text.getSpanEnd(vn6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - hl.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + hl.M(2.0f)) {
                                            vn6Var = vn6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (vn6Var != null) {
                            c82.W(getContext(), vn6Var.a, new c55(this, vn6Var, (byte) 27), this.h2);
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
            N();
        } else {
            int M = hl.M(2.0f);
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

    public void setInlineButtonClickListener(rj9 rj9Var) {
        this.g2 = rj9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        J();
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

    public void setListener(sj9 sj9Var) {
        this.f2 = sj9Var;
    }

    public void setLocked(boolean z) {
        c42 c42Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            c42Var = this.x2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == c42Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = c42Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override // pu3, android.widget.TextView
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
        J();
        setSelection(length());
        this.j2 = false;
    }

    @Override // qrb
    public final void updateColors() {
        int v0;
        this.F2 = true;
        try {
            boolean z = this.D2;
            trb trbVar = this.h2;
            if (!z && getCurrentTextColor() != (v0 = xrb.v0(this.C2, trbVar))) {
                setTextColor(v0);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                this.G2 = this.m2 ? xrb.p1(0.5f, xrb.v0(xrb.Fi, trbVar)) : xrb.v0(xrb.H6, trbVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int v02 = xrb.v0(xrb.Xc, trbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != v02) {
                setLinkTextColor(v02);
            }
            setCursorColor(xrb.v0(xrb.G6, trbVar));
            setHandlesColor(xrb.v0(xrb.l6, trbVar));
            boolean f1 = xrb.f1();
            qj9 qj9Var = this.H2;
            if (f1) {
                removeCallbacks(qj9Var);
                postDelayed(qj9Var, 100L);
            } else {
                removeCallbacks(qj9Var);
                J();
            }
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
