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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class kg9 extends ou3 implements xue {
    public final o32 A2;
    public oic B2;
    public long C2;
    public int D2;
    public final hg9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final hg9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public zi9 P2;
    public boolean Q2;
    public final gg9 R2;
    public jg9 i2;
    public ig9 j2;
    public final ave k2;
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
    public n76 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public kg9(Context context, ave aveVar) {
        super(context, aveVar);
        this.l2 = yhf.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new o32(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new hg9(this, (byte) 0);
        this.F2 = eve.A6;
        this.K2 = new hg9(this, (byte) 1);
        this.R2 = new gg9(this, (byte) 0);
        this.k2 = aveVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        c28 c28Var = new c28((byte) 3);
        yj2 yj2Var = new yj2(this, (byte) 1);
        setCustomSelectionActionModeCallback(c28Var);
        setCustomInsertionActionModeCallback(yj2Var);
        setOnLongClickListener(new lu(this, (byte) 13));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new u6(this, (byte) 23));
        addTextChangedListener(new jx4(this, (byte) 21));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override // ou3
    public final fff C(String str) {
        return gqg.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            zi9[] zi9VarArr = (zi9[]) text.getSpans(0, text.length(), zi9.class);
            for (zi9 zi9Var : zi9VarArr) {
                zi9Var.d(text);
            }
            for (zi9 zi9Var2 : zi9VarArr) {
                zi9Var2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        ol4 ol4Var = this.c1;
        if (ol4Var != null) {
            try {
                ol4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final zi9 M(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (zi9 zi9Var : (zi9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), zi9.class)) {
                int spanStart = text.getSpanStart(zi9Var);
                int spanEnd = text.getSpanEnd(zi9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - pm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + pm.M(2.0f)) {
                        return zi9Var;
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
            int M = pm.M(2.0f);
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
        jg9 jg9Var = this.i2;
        if (jg9Var != null) {
            jg9Var.d(this);
        }
        requestFocus();
        pm.J3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new gg9(this, (byte) 1));
    }

    @Override // ou3, xm4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        gqg.o(text, i2, min, i, true, this.B2);
        if ((i & 256) != 0) {
            h();
        }
        mu3 mu3Var = this.X1;
        if (mu3Var != null) {
            mu3Var.i();
        }
        this.z2 = true;
        invalidate();
    }

    @Override // ou3, xm4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.u2 = false;
        }
        gqg.o(text, i2, min, i, false, this.B2);
        if ((i & 256) != 0) {
            h();
        }
        mu3 mu3Var = this.X1;
        if (mu3Var != null) {
            mu3Var.i();
        }
        this.z2 = true;
        invalidate();
    }

    @Override // ou3, xm4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return gqg.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        jg9 jg9Var;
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
                this.i2.E1(this);
            }
        } else if (keyEvent.getAction() == 0 && (jg9Var = this.i2) != null) {
            jg9Var.J1(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public ave getResourcesProvider() {
        return this.k2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.view.View
    public final void onDetachedFromWindow() {
        pm.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (zi9 zi9Var : (zi9[]) text.getSpans(0, text.length(), zi9.class)) {
                zj9 zj9Var = zi9Var.b;
                if (zj9Var != null && zi9Var.c == this) {
                    zj9Var.h = null;
                    zj9Var.a.a.f(this);
                    zi9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // ou3, org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        n76 n76Var = null;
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
                    vte[] vteVarArr = (vte[]) spanned.getSpans(0, spanned.length(), vte.class);
                    int length = vteVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        vte vteVar = vteVarArr[i2];
                        int i3 = vteVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(vteVar);
                            int spanEnd = spanned.getSpanEnd(vteVar);
                            n76Var = n76Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (n76Var == null) {
                                    n76 n76Var2 = new n76(true);
                                    n76Var2.n = false;
                                    n76Var = n76Var2;
                                }
                                n76Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -pm.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? pm.M(2.0f) : 0;
                                if (M != 0) {
                                    i = pm.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                n76Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, n76Var);
                            }
                        }
                        i2++;
                        n76Var = n76Var;
                    }
                    if (n76Var != null) {
                        n76Var.n = true;
                    }
                    this.v2 = n76Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(n76.c());
            }
            this.w2.setColor(eve.u0(eve.E6, this.k2) & 872415231);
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
                this.i2.f0();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.Y(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // su3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        jg9 jg9Var = this.i2;
        if (jg9Var != null) {
            jg9Var.C(this, i, i2);
        }
    }

    @Override // su3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override // ou3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        jg9 jg9Var;
        jg9 jg9Var2;
        if (i == 16908319 && (jg9Var2 = this.i2) != null && jg9Var2.o()) {
            return true;
        }
        if (i == 16908322 && (jg9Var = this.i2) != null && jg9Var.K(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.i2 != null && isEnabled() && isFocusable()) {
            this.i2.d(this);
        }
        if (!this.q2) {
            int action = motionEvent.getAction();
            nn6 nn6Var = null;
            gg9 gg9Var = this.R2;
            int i = 0;
            byte b = 1;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                zi9 M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    pm.r(gg9Var);
                    pm.i3(gg9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                zi9 zi9Var = this.P2;
                if (zi9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == zi9Var;
                    if (!z2 || z) {
                        zi9Var.b().a.m(false);
                        pm.r(gg9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((rh9) this.j2).a(this, zi9Var, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - pm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + pm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                nn6[] nn6VarArr = (nn6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), nn6.class);
                                int length = nn6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    nn6 nn6Var2 = nn6VarArr[i];
                                    int spanStart = text.getSpanStart(nn6Var2);
                                    int spanEnd = text.getSpanEnd(nn6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - pm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + pm.M(2.0f)) {
                                            nn6Var = nn6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (nn6Var != null) {
                            k72.p0(getContext(), nn6Var.a, new qe9(this, nn6Var, b), this.k2);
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

    public void setBlock(oic oicVar) {
        this.B2 = oicVar;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.s2 == z) {
            return;
        }
        this.s2 = z;
        if (z) {
            O();
        } else {
            int M = pm.M(2.0f);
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

    public void setInlineButtonClickListener(ig9 ig9Var) {
        this.j2 = ig9Var;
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

    public void setListener(jg9 jg9Var) {
        this.i2 = jg9Var;
    }

    public void setLocked(boolean z) {
        o32 o32Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            o32Var = this.A2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == o32Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = o32Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.o2 = z;
    }

    @Override // su3, android.widget.TextView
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

    @Override // xue
    public final void updateColors() {
        int u0;
        this.I2 = true;
        try {
            boolean z = this.G2;
            ave aveVar = this.k2;
            if (!z && getCurrentTextColor() != (u0 = eve.u0(this.F2, aveVar))) {
                setTextColor(u0);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                this.J2 = this.p2 ? eve.q1(0.5f, eve.u0(eve.xi, aveVar)) : eve.u0(eve.B6, aveVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u02 = eve.u0(eve.Rc, aveVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u02) {
                setLinkTextColor(u02);
            }
            setCursorColor(eve.u0(eve.A6, aveVar));
            setHandlesColor(eve.u0(eve.f6, aveVar));
            boolean g1 = eve.g1();
            hg9 hg9Var = this.K2;
            if (g1) {
                removeCallbacks(hg9Var);
                postDelayed(hg9Var, 100L);
            } else {
                removeCallbacks(hg9Var);
                K();
            }
        } catch (Throwable th) {
            this.I2 = false;
            throw th;
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
