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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jw9 extends n04 implements ypd {
    public final c72 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final gw9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final gw9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public iz9 P2;
    public boolean Q2;
    public final ew9 R2;
    public iw9 i2;
    public hw9 j2;
    public final bqd k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public dj6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public jw9(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.l2 = aee.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new c72(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new gw9(this, (byte) 0);
        this.F2 = fqd.A6;
        this.K2 = new gw9(this, (byte) 1);
        this.R2 = new ew9(this, (byte) 0);
        this.k2 = bqdVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        ge8 ge8Var = new ge8((byte) 3);
        uo2 uo2Var = new uo2(this, (byte) 1);
        setCustomSelectionActionModeCallback(ge8Var);
        setCustomInsertionActionModeCallback(uo2Var);
        setOnLongClickListener(new yu(this, (byte) 13));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new t6(this, (byte) 23));
        addTextChangedListener(new fw9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override // n04
    public final fbe C(String str) {
        return s2a.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            iz9[] iz9VarArr = (iz9[]) text.getSpans(0, text.length(), iz9.class);
            for (iz9 iz9Var : iz9VarArr) {
                iz9Var.d(text);
            }
            for (iz9 iz9Var2 : iz9VarArr) {
                iz9Var2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        qt4 qt4Var = this.c1;
        if (qt4Var != null) {
            try {
                qt4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final iz9 M(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (iz9 iz9Var : (iz9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), iz9.class)) {
                int spanStart = text.getSpanStart(iz9Var);
                int spanEnd = text.getSpanEnd(iz9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - an.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + an.M(2.0f)) {
                        return iz9Var;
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
        this.n2 = true;
        getText().replace(max, max2, "\n");
        this.n2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (this.s2) {
            this.t2 = true;
            int M = an.M(2.0f);
            CharSequence hint = getHint();
            if (length() != 0 || getWidth() <= 0 || TextUtils.isEmpty(hint)) {
                super.setGravity(17);
                setPadding(M, getPaddingTop(), M, getPaddingBottom());
            } else {
                int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
                super.setGravity(51);
                setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
            }
            this.t2 = false;
        }
    }

    public final void P() {
        iw9 iw9Var = this.i2;
        if (iw9Var != null) {
            iw9Var.e(this);
        }
        requestFocus();
        an.J3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new ew9(this, (byte) 1));
    }

    @Override // n04, zu4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        s2a.o(text, i2, min, i, true, this.B2);
        if ((i & 256) != 0) {
            h();
        }
        l04 l04Var = this.X1;
        if (l04Var != null) {
            l04Var.h();
        }
        this.z2 = true;
        invalidate();
    }

    @Override // n04, zu4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.u2 = false;
        }
        s2a.o(text, i2, min, i, false, this.B2);
        if ((i & 256) != 0) {
            h();
        }
        l04 l04Var = this.X1;
        if (l04Var != null) {
            l04Var.h();
        }
        this.z2 = true;
        invalidate();
    }

    @Override // n04, zu4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return s2a.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        iw9 iw9Var;
        if (keyEvent.getKeyCode() != 61) {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode != 66 && keyCode != 160) || this.i2 == null || this.r2) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0) {
                boolean z = (keyEvent.getFlags() & 2) != 0;
                if (this.o2 && (z || keyEvent.isShiftPressed())) {
                    N();
                    return true;
                }
                this.i2.H1(this);
            }
        } else if (keyEvent.getAction() == 0 && (iw9Var = this.i2) != null) {
            iw9Var.Q1(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public bqd getResourcesProvider() {
        return this.k2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.view.View
    public final void onDetachedFromWindow() {
        an.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (iz9 iz9Var : (iz9[]) text.getSpans(0, text.length(), iz9.class)) {
                m0a m0aVar = iz9Var.b;
                if (m0aVar != null && iz9Var.c == this) {
                    m0aVar.h = null;
                    m0aVar.a.a.h(this);
                    iz9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // n04, org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        dj6 dj6Var = null;
        if (layout == null) {
            this.v2 = null;
            this.x2 = null;
            this.y2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.z2 || layout != this.x2 || text.length() != this.y2) {
                this.z2 = false;
                this.x2 = layout;
                this.y2 = text.length();
                this.v2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    yod[] yodVarArr = (yod[]) spanned.getSpans(0, spanned.length(), yod.class);
                    int length = yodVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        yod yodVar = yodVarArr[i2];
                        int i3 = yodVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(yodVar);
                            int spanEnd = spanned.getSpanEnd(yodVar);
                            dj6Var = dj6Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (dj6Var == null) {
                                    dj6 dj6Var2 = new dj6(true);
                                    dj6Var2.n = false;
                                    dj6Var = dj6Var2;
                                }
                                dj6Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -an.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? an.M(2.0f) : 0;
                                if (M != 0) {
                                    i = an.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                dj6Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, dj6Var);
                            }
                        }
                        i2++;
                        dj6Var = dj6Var;
                    }
                    if (dj6Var != null) {
                        dj6Var.n = true;
                    }
                    this.v2 = dj6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(dj6.c());
            }
            this.w2.setColor(fqd.u0(fqd.E6, this.k2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.S);
            canvas.drawPath(this.v2, this.w2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.i2 != null) {
            this.C2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.i2.w0();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.v0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // r04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        iw9 iw9Var = this.i2;
        if (iw9Var != null) {
            iw9Var.G(this, i, i2);
        }
    }

    @Override // r04, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override // n04, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        iw9 iw9Var;
        iw9 iw9Var2;
        if (i == 16908319 && (iw9Var2 = this.i2) != null && iw9Var2.p()) {
            return true;
        }
        if (i == 16908322 && (iw9Var = this.i2) != null && iw9Var.M(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.i2 != null && isEnabled() && isFocusable()) {
            this.i2.e(this);
        }
        if (!this.q2) {
            int action = motionEvent.getAction();
            ry6 ry6Var = null;
            ew9 ew9Var = this.R2;
            int i = 0;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                iz9 M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    an.r(ew9Var);
                    an.i3(ew9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                iz9 iz9Var = this.P2;
                if (iz9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == iz9Var;
                    if (!z2 || z) {
                        iz9Var.b().a.m(false);
                        an.r(ew9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((vx9) this.j2).a(this, iz9Var, false);
                        }
                        this.Q2 = false;
                    }
                    return true;
                }
                if (motionEvent.getAction() == 1) {
                    if (this.O2 == 0) {
                        this.O2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.L2;
                    float y = motionEvent.getY() - this.M2;
                    float f = (y * y) + (x * x);
                    int i2 = this.O2;
                    if (f <= i2 * i2 && motionEvent.getEventTime() - this.N2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - an.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + an.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                ry6[] ry6VarArr = (ry6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), ry6.class);
                                int length = ry6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    ry6 ry6Var2 = ry6VarArr[i];
                                    int spanStart = text.getSpanStart(ry6Var2);
                                    int spanEnd = text.getSpanEnd(ry6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - an.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + an.M(2.0f)) {
                                            ry6Var = ry6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (ry6Var != null) {
                            hb2.p0(getContext(), ry6Var.a, new qt9(this, ry6Var, (byte) 2), this.k2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        this.H2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.r2 = z;
    }

    public void setAutoBold(boolean z) {
        this.u2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.B2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.s2 == z) {
            return;
        }
        this.s2 = z;
        if (z) {
            O();
        } else {
            int M = an.M(2.0f);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(hw9 hw9Var) {
        this.j2 = hw9Var;
    }

    public void setInlineButtonContext(int i) {
        this.l2 = i;
        K();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.D2 = -1;
            return;
        }
        if (isFocused() && SystemClock.uptimeMillis() - this.C2 < 500) {
            if (this.D2 < 0) {
                postDelayed(this.E2, 500L);
            }
            this.D2 = i;
        } else {
            this.D2 = -1;
            super.setInputType(i);
            if (!isFocused() || (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) == null) {
                return;
            }
            inputMethodManager.restartInput(this);
        }
    }

    public void setListener(iw9 iw9Var) {
        this.i2 = iw9Var;
    }

    public void setLocked(boolean z) {
        c72 c72Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            c72Var = this.A2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == c72Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = c72Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.o2 = z;
    }

    @Override // r04, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (this.I2) {
            return;
        }
        this.G2 = true;
    }

    public void setTextColorKey(int i) {
        this.F2 = i;
        this.G2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.m2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.m2 = false;
    }

    @Override // ypd
    public final void updateColors() {
        int u0;
        this.I2 = true;
        try {
            boolean z = this.G2;
            bqd bqdVar = this.k2;
            if (!z && getCurrentTextColor() != (u0 = fqd.u0(this.F2, bqdVar))) {
                setTextColor(u0);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                this.J2 = this.p2 ? fqd.q1(0.5f, fqd.u0(fqd.xi, bqdVar)) : fqd.u0(fqd.B6, bqdVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u02 = fqd.u0(fqd.Rc, bqdVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u02) {
                setLinkTextColor(u02);
            }
            setCursorColor(fqd.u0(fqd.A6, bqdVar));
            setHandlesColor(fqd.u0(fqd.f6, bqdVar));
            boolean g1 = fqd.g1();
            gw9 gw9Var = this.K2;
            if (g1) {
                removeCallbacks(gw9Var);
                postDelayed(gw9Var, 100L);
            } else {
                removeCallbacks(gw9Var);
                K();
            }
        } catch (Throwable th) {
            this.I2 = false;
            throw th;
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
