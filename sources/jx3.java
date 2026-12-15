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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class jx3 extends FrameLayout implements kv7, iwa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final rxb M;
    public boolean N;
    public boolean O;
    public final bx3 P;
    public ix3 Q;
    public ax3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final xf3 W;
    public final cx3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final uj9 c;
    public int c0;
    public dx3 d;
    public boolean e;
    public jwa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public jx3(Context context, jwa jwaVar, e eVar, int i, boolean z, rxb rxbVar) {
        super(context);
        this.F = true;
        this.P = new bx3(this, (byte) 0);
        this.W = new xf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = rxbVar;
        this.L = i;
        this.h = eVar;
        this.f = jwaVar;
        jwaVar.r.add(this);
        cx3 cx3Var = new cx3(this, context, rxbVar, i);
        this.a = cx3Var;
        cx3Var.setImeOptions(TLObject.FLAG_28);
        cx3Var.setInputType(cx3Var.getInputType() | TLObject.FLAG_14);
        cx3Var.setFocusable(cx3Var.isEnabled());
        cx3Var.setCursorSize(bm.M(20.0f));
        cx3Var.setCursorWidth(1.5f);
        int i2 = vxb.A6;
        xyb.l(cx3Var, 30, i2, rxbVar);
        if (i == 0) {
            cx3Var.setTextSize(1, 18.0f);
            cx3Var.setMaxLines(4);
            cx3Var.setGravity((fi6.a0 ? 5 : 3) | 16);
            cx3Var.setBackground(null);
            xyb.F(cx3Var, vxb.e6, vxb.f6, vxb.j7, rxbVar);
            xyb.D(cx3Var, vxb.B6, rxbVar);
            xyb.X(cx3Var, i2, rxbVar);
            xyb.l(cx3Var, 36, vxb.gg, rxbVar);
            cx3Var.setPadding(fi6.a0 ? bm.M(40.0f) : 0, 0, fi6.a0 ? 0 : bm.M(40.0f), bm.M(11.0f));
            boolean z2 = fi6.a0;
            addView(cx3Var, x2f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            cx3Var.setTextSize(1, 16.0f);
            cx3Var.setMaxLines(8);
            cx3Var.setGravity(19);
            cx3Var.setAllowTextEntitiesIntersection(true);
            cx3Var.setHintTextColor(-1929379841);
            cx3Var.setTextColor(-1);
            cx3Var.setCursorColor(-1);
            cx3Var.setBackground(null);
            cx3Var.setClipToPadding(false);
            cx3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            cx3Var.setHandlesColor(-1);
            cx3Var.setHighlightColor(822083583);
            cx3Var.setLinkTextColor(-12147733);
            cx3Var.E = -1;
            cx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(cx3Var, x2f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            cx3Var.setTextSize(1, 18.0f);
            cx3Var.setMaxLines(4);
            cx3Var.setGravity(19);
            xyb.D(cx3Var, vxb.n5, rxbVar);
            xyb.X(cx3Var, vxb.d5, rxbVar);
            cx3Var.setBackground(null);
            cx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(cx3Var, x2f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            cx3Var.setTextSize(1, 18.0f);
            cx3Var.setMaxLines(4);
            cx3Var.setGravity(19);
            xyb.D(cx3Var, vxb.n5, rxbVar);
            xyb.X(cx3Var, vxb.d5, rxbVar);
            cx3Var.setBackground(null);
            cx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(cx3Var, x2f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        uj9 uj9Var = new uj9(context);
        this.c = uj9Var;
        m51Var.setImageDrawable(uj9Var);
        if (i == 0) {
            xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
            uj9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(m51Var, x2f.d(48, 48.0f, (fi6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            uj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            uj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, x2f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
            uj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, x2f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            xyb.x(this, uj9Var, vxb.Z6, rxbVar, PorterDuff.Mode.MULTIPLY);
            uj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, x2f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            xyb.x(this, uj9Var, vxb.Ie, rxbVar, PorterDuff.Mode.MULTIPLY);
            uj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, x2f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 1, -1);
        tyb M = xyb.M(i3);
        m51Var.setBackground(c0);
        xyb.j(m51Var, c0, null, M, rxbVar);
        m51Var.setOnClickListener(new c0(this, jwaVar, rxbVar, (byte) 28));
        m51Var.setContentDescription(fi6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [ax3] */
    public final void B(int i) {
        int i2;
        uj9 uj9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    uj9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    uj9Var.a(R.drawable.input_smile, true);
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
            jwa jwaVar = this.f;
            if (jwaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                jwaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            dx3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        dx3 dx3Var2 = this.d;
        ix3 ix3Var = this.Q;
        if (ix3Var != null) {
            i2 = ((rjd) ix3Var).I2(this.y);
        } else {
            if (this.r <= 0) {
                if (bm.R1()) {
                    this.r = bm.M(150.0f);
                } else {
                    this.r = ij7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (bm.R1()) {
                    i3 = bm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = ij7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dx3Var2.getLayoutParams();
        layoutParams.height = i2;
        dx3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: ax3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    jx3 jx3Var = jx3.this;
                    ax3 ax3Var = jx3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (ax3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = jx3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!jx3Var.e) {
                            jx3Var.d();
                            return true;
                        }
                        dx3 dx3Var3 = jx3Var.d;
                        if (dx3Var3 == null || !dx3Var3.isLaidOut() || jx3Var.d.getHeight() <= 0) {
                            int i4 = jx3Var.T + 1;
                            jx3Var.T = i4;
                        }
                        jx3Var.d();
                        jx3Var.l();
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
        jwa jwaVar2 = this.f;
        if (jwaVar2 != null) {
            this.x = i2;
            jwaVar2.requestLayout();
            uj9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        ix3 ix3Var2 = this.Q;
        dx3 dx3Var3 = this.d;
        if (ix3Var2 != null) {
            dx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            dx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // iwa
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !bm.E && !bm.R1())) {
            if (z) {
                this.s = i;
                ij7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ij7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            ix3 ix3Var = this.Q;
            if (ix3Var != null) {
                i2 = ((rjd) ix3Var).I2(this.y);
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
                jwa jwaVar = this.f;
                if (jwaVar != null) {
                    this.x = layoutParams.height;
                    jwaVar.requestLayout();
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
        cx3 cx3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (cx3Var.isFocused() && i > 0) {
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
        boolean z5 = cx3Var.isFocused() && i > 0;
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
        return this instanceof yd5;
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.n4) {
            dx3 dx3Var = this.d;
            if (dx3Var != null) {
                dx3Var.Q.m1();
            }
            cx3 cx3Var = this.a;
            if (cx3Var != null) {
                int currentTextColor = cx3Var.getCurrentTextColor();
                cx3Var.setTextColor(-1);
                cx3Var.setTextColor(currentTextColor);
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
        dx3 dx3Var = this.d;
        if (dx3Var != null && dx3Var.d1 != wkc.t0) {
            this.f.removeView(dx3Var);
            dx3Var = null;
            this.d = null;
        }
        if (dx3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        dx3 dx3Var2 = new dx3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = dx3Var2;
        dx3Var2.c = this.c0;
        dx3Var2.V0 = this.U;
        dx3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new gx3(this));
        this.f.addView(this.d);
    }

    public vw3 getEditText() {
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

    public m54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        ix3 ix3Var = this.Q;
        if (ix3Var != null) {
            return ((rjd) ix3Var).I2(this.y);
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
        dx3 dx3Var;
        if (!this.e && (dx3Var = this.d) != null && dx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            dx3 dx3Var2 = this.d;
            if (dx3Var2 != null) {
                dx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        ix3 ix3Var = this.Q;
        cx3 cx3Var = this.a;
        if (ix3Var != null) {
            ((b32) ((rjd) ix3Var).a).j(cx3Var);
        } else {
            bm.w1(cx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            dx3 dx3Var = this.d;
            if (dx3Var == null || dx3Var.getVisibility() != 0 || this.N) {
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
            dx3 dx3Var2 = this.d;
            if (dx3Var2 != null) {
                dx3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        dx3 dx3Var = this.d;
        return dx3Var != null && dx3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ov7.e().n(this, ov7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            dx3Var.A();
        }
        jwa jwaVar = this.f;
        if (jwaVar != null) {
            jwaVar.r.remove(this);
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
                jwa jwaVar = this.f;
                if (jwaVar != null) {
                    jwaVar.requestLayout();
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
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            dx3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        cx3 cx3Var = this.a;
        cx3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = bm.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            cx3Var.setPadding(fi6.a0 ? bm.M(40.0f) : 0, 0, fi6.a0 ? 0 : bm.M(40.0f), M);
        } else {
            cx3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(ix3 ix3Var) {
        this.Q = ix3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(jwa jwaVar) {
        jwa jwaVar2 = this.f;
        if (jwaVar2 != null) {
            jwaVar2.r.remove(this);
        }
        this.f = jwaVar;
        jwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        cx3 cx3Var = this.a;
        int inputType = cx3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (cx3Var.getInputType() != i) {
            cx3Var.setInputType(i);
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
            cx3 cx3Var = this.a;
            cx3Var.requestFocus();
            ix3 ix3Var = this.Q;
            if (ix3Var != null) {
                ((b32) ((rjd) ix3Var).a).v(cx3Var);
            } else {
                bm.H3(cx3Var);
            }
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            x();
            bx3 bx3Var = this.P;
            bm.r(bx3Var);
            bm.g3(bx3Var, 100L);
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
        cx3 cx3Var = this.a;
        cx3Var.requestFocus();
        ix3 ix3Var = this.Q;
        if (ix3Var != null) {
            ((b32) ((rjd) ix3Var).a).v(cx3Var);
        } else {
            bm.H3(cx3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        ix3 ix3Var2 = this.Q;
        bx3 bx3Var = this.P;
        if (ix3Var2 == null) {
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            bm.r(bx3Var);
            bm.g3(bx3Var, 100L);
            return;
        }
        if (cx3Var.isFocused() && ((b32) ((rjd) this.Q).a).G) {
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
        bm.r(bx3Var);
        bm.g3(bx3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(hx3 hx3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, dx3 dx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public jx3(Context context, rz0 rz0Var, fb2 fb2Var) {
        this(context, rz0Var, fb2Var, 0, false, null);
    }
}
