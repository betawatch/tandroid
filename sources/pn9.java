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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class pn9 extends hw3 implements bwb {
    public int A2;
    public final mn9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final mn9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public qq9 M2;
    public boolean N2;
    public final kn9 O2;
    public on9 f2;
    public nn9 g2;
    public final ewb h2;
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
    public xb6 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final l52 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public pn9(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.i2 = djc.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new l52(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new mn9(this, (byte) 0);
        this.C2 = jwb.G6;
        this.H2 = new mn9(this, (byte) 1);
        this.O2 = new kn9(this, (byte) 0);
        this.h2 = ewbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        b68 b68Var = new b68((byte) 3);
        mm2 mm2Var = new mm2(this, (byte) 1);
        setCustomSelectionActionModeCallback(b68Var);
        setCustomInsertionActionModeCallback(mm2Var);
        setOnLongClickListener(new xt(this, (byte) 12));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new t6(this, (byte) 22));
        addTextChangedListener(new ln9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override // hw3
    public final mgc C(String str) {
        return zt9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            qq9[] qq9VarArr = (qq9[]) text.getSpans(0, text.length(), qq9.class);
            for (qq9 qq9Var : qq9VarArr) {
                qq9Var.d(text);
            }
            for (qq9 qq9Var2 : qq9VarArr) {
                qq9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void L() {
        jo4 jo4Var = this.Z0;
        if (jo4Var != null) {
            try {
                jo4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final qq9 M(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (qq9 qq9Var : (qq9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), qq9.class)) {
                int spanStart = text.getSpanStart(qq9Var);
                int spanEnd = text.getSpanEnd(qq9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - am.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + am.M(2.0f)) {
                        return qq9Var;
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
            int M = am.M(2.0f);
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
        on9 on9Var = this.f2;
        if (on9Var != null) {
            on9Var.d(this);
        }
        requestFocus();
        am.H3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new kn9(this, (byte) 1));
    }

    @Override // hw3, sp4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        zt9.o(text, i2, min, i, true, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // hw3, sp4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.r2 = false;
        }
        zt9.o(text, i2, min, i, false, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // hw3, sp4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return zt9.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        on9 on9Var;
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
                this.f2.M(this);
            }
        } else if (keyEvent.getAction() == 0 && (on9Var = this.f2) != null) {
            on9Var.O(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public ewb getResourcesProvider() {
        return this.h2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.view.View
    public final void onDetachedFromWindow() {
        am.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (qq9 qq9Var : (qq9[]) text.getSpans(0, text.length(), qq9.class)) {
                tr9 tr9Var = qq9Var.b;
                if (tr9Var != null && qq9Var.c == this) {
                    tr9Var.h = null;
                    tr9Var.a.a.h(this);
                    qq9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // hw3, org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        xb6 xb6Var = null;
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
                    cvb[] cvbVarArr = (cvb[]) spanned.getSpans(0, spanned.length(), cvb.class);
                    int length = cvbVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        cvb cvbVar = cvbVarArr[i2];
                        int i3 = cvbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(cvbVar);
                            int spanEnd = spanned.getSpanEnd(cvbVar);
                            xb6Var = xb6Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (xb6Var == null) {
                                    xb6 xb6Var2 = new xb6(true);
                                    xb6Var2.n = false;
                                    xb6Var = xb6Var2;
                                }
                                xb6Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -am.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? am.M(2.0f) : 0;
                                if (M != 0) {
                                    i = am.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                xb6Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, xb6Var);
                            }
                        }
                        i2++;
                        xb6Var = xb6Var;
                    }
                    if (xb6Var != null) {
                        xb6Var.n = true;
                    }
                    this.s2 = xb6Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(xb6.c());
            }
            this.t2.setColor(jwb.w0(jwb.K6, this.h2) & 872415231);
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
                this.f2.A();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.z(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // mw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        on9 on9Var = this.f2;
        if (on9Var != null) {
            on9Var.n(this, i, i2);
        }
    }

    @Override // mw3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override // hw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        on9 on9Var;
        on9 on9Var2;
        if (i == 16908319 && (on9Var2 = this.f2) != null && on9Var2.h()) {
            return true;
        }
        if (i == 16908322 && (on9Var = this.f2) != null && on9Var.x(this)) {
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
            jr6 jr6Var = null;
            kn9 kn9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                qq9 M = M(motionEvent.getX(), motionEvent.getY());
                this.M2 = M;
                if (M != null && this.g2 != null) {
                    this.N2 = false;
                    M.b().a.m(true);
                    am.r(kn9Var);
                    am.g3(kn9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                qq9 qq9Var = this.M2;
                if (qq9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == qq9Var;
                    if (!z2 || z) {
                        qq9Var.b().a.m(false);
                        am.r(kn9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((ap9) this.g2).a(this, qq9Var, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - am.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + am.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                jr6[] jr6VarArr = (jr6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), jr6.class);
                                int length = jr6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    jr6 jr6Var2 = jr6VarArr[i];
                                    int spanStart = text.getSpanStart(jr6Var2);
                                    int spanEnd = text.getSpanEnd(jr6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - am.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + am.M(2.0f)) {
                                            jr6Var = jr6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (jr6Var != null) {
                            q92.o0(getContext(), jr6Var.a, new t75(this, jr6Var, (byte) 29), this.h2);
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
            int M = am.M(2.0f);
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

    public void setInlineButtonClickListener(nn9 nn9Var) {
        this.g2 = nn9Var;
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

    public void setListener(on9 on9Var) {
        this.f2 = on9Var;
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

    @Override // mw3, android.widget.TextView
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

    @Override // bwb
    public final void updateColors() {
        int w0;
        this.F2 = true;
        try {
            boolean z = this.D2;
            ewb ewbVar = this.h2;
            if (!z && getCurrentTextColor() != (w0 = jwb.w0(this.C2, ewbVar))) {
                setTextColor(w0);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                this.G2 = this.m2 ? jwb.r1(0.5f, jwb.w0(jwb.Di, ewbVar)) : jwb.w0(jwb.H6, ewbVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int w02 = jwb.w0(jwb.Xc, ewbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != w02) {
                setLinkTextColor(w02);
            }
            setCursorColor(jwb.w0(jwb.G6, ewbVar));
            setHandlesColor(jwb.w0(jwb.l6, ewbVar));
            boolean h1 = jwb.h1();
            mn9 mn9Var = this.H2;
            if (h1) {
                removeCallbacks(mn9Var);
                postDelayed(mn9Var, 100L);
            } else {
                removeCallbacks(mn9Var);
                K();
            }
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
