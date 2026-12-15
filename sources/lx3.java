// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class lx3 extends FrameLayout implements nv7, lwa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final yxb M;
    public boolean N;
    public boolean O;
    public final dx3 P;
    public kx3 Q;
    public cx3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final xf3 W;
    public final ex3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final xj9 c;
    public int c0;
    public fx3 d;
    public boolean e;
    public mwa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public lx3(Context context, mwa mwaVar, e eVar, int i, boolean z, yxb yxbVar) {
        super(context);
        this.F = true;
        this.P = new dx3(this, (byte) 0);
        this.W = new xf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = yxbVar;
        this.L = i;
        this.h = eVar;
        this.f = mwaVar;
        mwaVar.r.add(this);
        ex3 ex3Var = new ex3(this, context, yxbVar, i);
        this.a = ex3Var;
        ex3Var.setImeOptions(TLObject.FLAG_28);
        ex3Var.setInputType(ex3Var.getInputType() | TLObject.FLAG_14);
        ex3Var.setFocusable(ex3Var.isEnabled());
        ex3Var.setCursorSize(bm.M(20.0f));
        ex3Var.setCursorWidth(1.5f);
        int i2 = cyb.A6;
        ezb.l(ex3Var, 30, i2, yxbVar);
        if (i == 0) {
            ex3Var.setTextSize(1, 18.0f);
            ex3Var.setMaxLines(4);
            ex3Var.setGravity((hi6.a0 ? 5 : 3) | 16);
            ex3Var.setBackground(null);
            ezb.F(ex3Var, cyb.e6, cyb.f6, cyb.j7, yxbVar);
            ezb.D(ex3Var, cyb.B6, yxbVar);
            ezb.X(ex3Var, i2, yxbVar);
            ezb.l(ex3Var, 36, cyb.gg, yxbVar);
            ex3Var.setPadding(hi6.a0 ? bm.M(40.0f) : 0, 0, hi6.a0 ? 0 : bm.M(40.0f), bm.M(11.0f));
            boolean z2 = hi6.a0;
            addView(ex3Var, h3f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            ex3Var.setTextSize(1, 16.0f);
            ex3Var.setMaxLines(8);
            ex3Var.setGravity(19);
            ex3Var.setAllowTextEntitiesIntersection(true);
            ex3Var.setHintTextColor(-1929379841);
            ex3Var.setTextColor(-1);
            ex3Var.setCursorColor(-1);
            ex3Var.setBackground(null);
            ex3Var.setClipToPadding(false);
            ex3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            ex3Var.setHandlesColor(-1);
            ex3Var.setHighlightColor(822083583);
            ex3Var.setLinkTextColor(-12147733);
            ex3Var.E = -1;
            ex3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(ex3Var, h3f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            ex3Var.setTextSize(1, 18.0f);
            ex3Var.setMaxLines(4);
            ex3Var.setGravity(19);
            ezb.D(ex3Var, cyb.n5, yxbVar);
            ezb.X(ex3Var, cyb.d5, yxbVar);
            ex3Var.setBackground(null);
            ex3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(ex3Var, h3f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            ex3Var.setTextSize(1, 18.0f);
            ex3Var.setMaxLines(4);
            ex3Var.setGravity(19);
            ezb.D(ex3Var, cyb.n5, yxbVar);
            ezb.X(ex3Var, cyb.d5, yxbVar);
            ex3Var.setBackground(null);
            ex3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(ex3Var, h3f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xj9 xj9Var = new xj9(context);
        this.c = xj9Var;
        m51Var.setImageDrawable(xj9Var);
        if (i == 0) {
            ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
            xj9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(m51Var, h3f.d(48, 48.0f, (hi6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            xj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            xj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, h3f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
            xj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, h3f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            ezb.x(this, xj9Var, cyb.Z6, yxbVar, PorterDuff.Mode.MULTIPLY);
            xj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, h3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            ezb.x(this, xj9Var, cyb.Ie, yxbVar, PorterDuff.Mode.MULTIPLY);
            xj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, h3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i3, yxbVar), 1, -1);
        azb M = ezb.M(i3);
        m51Var.setBackground(c0);
        ezb.j(m51Var, c0, null, M, yxbVar);
        m51Var.setOnClickListener(new c0(this, mwaVar, yxbVar, (byte) 28));
        m51Var.setContentDescription(hi6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [cx3] */
    public final void B(int i) {
        int i2;
        xj9 xj9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    xj9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    xj9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.Q == null && (bm.D || bm.E)) {
                    this.d.setVisibility(8);
                    this.V = 0.0f;
                }
            }
            mwa mwaVar = this.f;
            if (mwaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                mwaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        fx3 fx3Var = this.d;
        if (fx3Var != null) {
            fx3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        fx3 fx3Var2 = this.d;
        kx3 kx3Var = this.Q;
        if (kx3Var != null) {
            i2 = ((akd) kx3Var).I2(this.y);
        } else {
            if (this.r <= 0) {
                if (bm.R1()) {
                    this.r = bm.M(150.0f);
                } else {
                    this.r = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (bm.R1()) {
                    i3 = bm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? bm.n : 0);
            if (this.y) {
                i2 = Math.min(bm.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fx3Var2.getLayoutParams();
        layoutParams.height = i2;
        fx3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: cx3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    lx3 lx3Var = lx3.this;
                    cx3 cx3Var = lx3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (cx3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = lx3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!lx3Var.e) {
                            lx3Var.d();
                            return true;
                        }
                        fx3 fx3Var3 = lx3Var.d;
                        if (fx3Var3 == null || !fx3Var3.isLaidOut() || lx3Var.d.getHeight() <= 0) {
                            int i4 = lx3Var.T + 1;
                            lx3Var.T = i4;
                        }
                        lx3Var.d();
                        lx3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!bm.E && !bm.R1())) {
            d();
            l();
        }
        mwa mwaVar2 = this.f;
        if (mwaVar2 != null) {
            this.x = i2;
            mwaVar2.requestLayout();
            xj9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        kx3 kx3Var2 = this.Q;
        fx3 fx3Var3 = this.d;
        if (kx3Var2 != null) {
            fx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            fx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // lwa
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !bm.E && !bm.R1())) {
            if (z) {
                this.s = i;
                lj7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                lj7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            kx3 kx3Var = this.Q;
            if (kx3Var != null) {
                i2 = ((akd) kx3Var).I2(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? bm.n : 0);
                if (this.y) {
                    i2 = Math.min(bm.M(200.0f) + i2, bm.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : bm.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                mwa mwaVar = this.f;
                if (mwaVar != null) {
                    this.x = layoutParams.height;
                    mwaVar.requestLayout();
                    y();
                    if (this.b0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.b0 = this.y;
        if (this.Q != null) {
            y();
            return;
        }
        int i5 = this.H;
        ex3 ex3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (ex3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z4 = this.w;
        boolean z5 = ex3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.N) {
            this.N = false;
            bm.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof ae5;
    }

    public final void d() {
        if (this.R != null) {
            ViewTreeObserver viewTreeObserver = this.S;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.S.removeOnPreDrawListener(this.R);
            }
            this.R = null;
            this.S = null;
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
            fx3 fx3Var = this.d;
            if (fx3Var != null) {
                fx3Var.Q.m1();
            }
            ex3 ex3Var = this.a;
            if (ex3Var != null) {
                int currentTextColor = ex3Var.getCurrentTextColor();
                ex3Var.setTextColor(-1);
                ex3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        bm.r(this.W);
        bm.r(this.P);
    }

    public void g() {
        fx3 fx3Var = this.d;
        if (fx3Var != null && fx3Var.d1 != dlc.t0) {
            this.f.removeView(fx3Var);
            fx3Var = null;
            this.d = null;
        }
        if (fx3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        fx3 fx3Var2 = new fx3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = fx3Var2;
        fx3Var2.c = this.c0;
        fx3Var2.V0 = this.U;
        fx3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new ix3(this));
        this.f.addView(this.d);
    }

    public xw3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.V;
    }

    public o54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        kx3 kx3Var = this.Q;
        if (kx3Var != null) {
            return ((akd) kx3Var).I2(this.y);
        }
        Point point = bm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? bm.n : 0);
        return this.y ? Math.min(bm.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return qm.f();
    }

    public final void k() {
        fx3 fx3Var;
        if (!this.e && (fx3Var = this.d) != null && fx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            fx3 fx3Var2 = this.d;
            if (fx3Var2 != null) {
                fx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        kx3 kx3Var = this.Q;
        ex3 ex3Var = this.a;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).j(ex3Var);
        } else {
            bm.w1(ex3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            fx3 fx3Var = this.d;
            if (fx3Var == null || fx3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ly0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new zi2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            fx3 fx3Var2 = this.d;
            if (fx3Var2 != null) {
                fx3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        fx3 fx3Var = this.d;
        return fx3Var != null && fx3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        rv7.e().n(this, rv7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        fx3 fx3Var = this.d;
        if (fx3Var != null) {
            fx3Var.A();
        }
        mwa mwaVar = this.f;
        if (mwaVar != null) {
            mwaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        if (this.Q != null) {
            boolean z3 = this.w;
            boolean z4 = this.a.isFocused() && z;
            this.w = z4;
            if (z4 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z2 = this.w) && z2 != z3 && !this.e) {
                this.x = 0;
                mwa mwaVar = this.f;
                if (mwaVar != null) {
                    mwaVar.requestLayout();
                }
            }
            if (this.w) {
                e();
            }
            if (this.f != null) {
                y();
            }
        }
    }

    public void setEmojiViewCacheType(int i) {
        this.c0 = i;
        fx3 fx3Var = this.d;
        if (fx3Var != null) {
            fx3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        ex3 ex3Var = this.a;
        ex3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = bm.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            ex3Var.setPadding(hi6.a0 ? bm.M(40.0f) : 0, 0, hi6.a0 ? 0 : bm.M(40.0f), M);
        } else {
            ex3Var.setPadding(0, 0, 0, M);
        }
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.a.setFilters(inputFilterArr);
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setKeyboardHost(kx3 kx3Var) {
        this.Q = kx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(mwa mwaVar) {
        mwa mwaVar2 = this.f;
        if (mwaVar2 != null) {
            mwaVar2.r.remove(this);
        }
        this.f = mwaVar;
        mwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        ex3 ex3Var = this.a;
        int inputType = ex3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (ex3Var.getInputType() != i) {
            ex3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.F = true;
        l();
    }

    public final void v() {
        this.F = false;
        if (this.G) {
            this.G = false;
            ex3 ex3Var = this.a;
            ex3Var.requestFocus();
            kx3 kx3Var = this.Q;
            if (kx3Var != null) {
                ((b32) ((akd) kx3Var).a).w(ex3Var);
            } else {
                bm.H3(ex3Var);
            }
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            x();
            dx3 dx3Var = this.P;
            bm.r(dx3Var);
            bm.g3(dx3Var, 100L);
        }
    }

    public boolean w(int i) {
        return true;
    }

    public final void y() {
        this.f.getHeight();
    }

    public final void z() {
        x();
        boolean z = false;
        B((bm.D || this.F) ? 0 : 2);
        ex3 ex3Var = this.a;
        ex3Var.requestFocus();
        kx3 kx3Var = this.Q;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).w(ex3Var);
        } else {
            bm.H3(ex3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        kx3 kx3Var2 = this.Q;
        dx3 dx3Var = this.P;
        if (kx3Var2 == null) {
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            bm.r(dx3Var);
            bm.g3(dx3Var, 100L);
            return;
        }
        if (ex3Var.isFocused() && ((b32) ((akd) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (bm.D || z) {
            return;
        }
        this.N = true;
        xf3 xf3Var = this.W;
        bm.r(xf3Var);
        bm.g3(xf3Var, 1500L);
        if (bm.E || bm.R1()) {
            return;
        }
        bm.r(dx3Var);
        bm.g3(dx3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(jx3 jx3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, fx3 fx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public lx3(Context context, rz0 rz0Var, fb2 fb2Var) {
        this(context, rz0Var, fb2Var, 0, false, null);
    }
}
