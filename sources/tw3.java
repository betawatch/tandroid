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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class tw3 extends FrameLayout implements ut7, jua {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final nvb M;
    public boolean N;
    public boolean O;
    public final lw3 P;
    public sw3 Q;
    public kw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final hf3 W;
    public final mw3 a;
    public boolean a0;
    public final h51 b;
    public boolean b0;
    public final yh9 c;
    public int c0;
    public nw3 d;
    public boolean e;
    public kua f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public tw3(Context context, kua kuaVar, e eVar, int i, boolean z, nvb nvbVar) {
        super(context);
        this.F = true;
        this.P = new lw3(this, (byte) 0);
        this.W = new hf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = nvbVar;
        this.L = i;
        this.h = eVar;
        this.f = kuaVar;
        kuaVar.r.add(this);
        mw3 mw3Var = new mw3(this, context, nvbVar, i);
        this.a = mw3Var;
        mw3Var.setImeOptions(TLObject.FLAG_28);
        mw3Var.setInputType(mw3Var.getInputType() | TLObject.FLAG_14);
        mw3Var.setFocusable(mw3Var.isEnabled());
        mw3Var.setCursorSize(ul.M(20.0f));
        mw3Var.setCursorWidth(1.5f);
        int i2 = svb.G6;
        qwb.l(mw3Var, 30, i2, nvbVar);
        if (i == 0) {
            mw3Var.setTextSize(1, 18.0f);
            mw3Var.setMaxLines(4);
            mw3Var.setGravity((fg6.a0 ? 5 : 3) | 16);
            mw3Var.setBackground(null);
            qwb.F(mw3Var, svb.k6, svb.l6, svb.p7, nvbVar);
            qwb.D(mw3Var, svb.H6, nvbVar);
            qwb.X(mw3Var, i2, nvbVar);
            qwb.l(mw3Var, 36, svb.mg, nvbVar);
            mw3Var.setPadding(fg6.a0 ? ul.M(40.0f) : 0, 0, fg6.a0 ? 0 : ul.M(40.0f), ul.M(11.0f));
            boolean z2 = fg6.a0;
            addView(mw3Var, n0f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            mw3Var.setTextSize(1, 16.0f);
            mw3Var.setMaxLines(8);
            mw3Var.setGravity(19);
            mw3Var.setAllowTextEntitiesIntersection(true);
            mw3Var.setHintTextColor(-1929379841);
            mw3Var.setTextColor(-1);
            mw3Var.setCursorColor(-1);
            mw3Var.setBackground(null);
            mw3Var.setClipToPadding(false);
            mw3Var.setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
            mw3Var.setHandlesColor(-1);
            mw3Var.setHighlightColor(822083583);
            mw3Var.setLinkTextColor(-12147733);
            mw3Var.E = -1;
            mw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(mw3Var, n0f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            mw3Var.setTextSize(1, 18.0f);
            mw3Var.setMaxLines(4);
            mw3Var.setGravity(19);
            qwb.D(mw3Var, svb.t5, nvbVar);
            qwb.X(mw3Var, svb.j5, nvbVar);
            mw3Var.setBackground(null);
            mw3Var.setPadding(0, ul.M(11.0f), 0, ul.M(12.0f));
            addView(mw3Var, n0f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            mw3Var.setTextSize(1, 18.0f);
            mw3Var.setMaxLines(4);
            mw3Var.setGravity(19);
            qwb.D(mw3Var, svb.t5, nvbVar);
            qwb.X(mw3Var, svb.j5, nvbVar);
            mw3Var.setBackground(null);
            mw3Var.setPadding(0, ul.M(11.0f), 0, ul.M(12.0f));
            addView(mw3Var, n0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        h51 h51Var = new h51(this, context);
        this.b = h51Var;
        h51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        yh9 yh9Var = new yh9(context);
        this.c = yh9Var;
        h51Var.setImageDrawable(yh9Var);
        if (i == 0) {
            qwb.x(this, yh9Var, svb.Oe, nvbVar, PorterDuff.Mode.MULTIPLY);
            yh9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(h51Var, n0f.d(48, 48.0f, (fg6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            yh9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            yh9Var.a(R.drawable.input_smile, false);
            addView(h51Var, n0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            qwb.x(this, yh9Var, svb.Oe, nvbVar, PorterDuff.Mode.MULTIPLY);
            yh9Var.a(R.drawable.input_smile, false);
            addView(h51Var, n0f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            qwb.x(this, yh9Var, svb.f7, nvbVar, PorterDuff.Mode.MULTIPLY);
            yh9Var.a(R.drawable.input_smile, false);
            addView(h51Var, n0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            qwb.x(this, yh9Var, svb.Oe, nvbVar, PorterDuff.Mode.MULTIPLY);
            yh9Var.a(R.drawable.input_smile, false);
            addView(h51Var, n0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M = qwb.M(i3);
        h51Var.setBackground(f0);
        qwb.j(h51Var, f0, null, M, nvbVar);
        h51Var.setOnClickListener(new c0(this, kuaVar, nvbVar, (byte) 28));
        h51Var.setContentDescription(fg6.M0(2131751154, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [kw3] */
    public final void B(int i) {
        int i2;
        yh9 yh9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    yh9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    yh9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.Q == null && (ul.D || ul.E)) {
                    this.d.setVisibility(8);
                    this.V = 0.0f;
                }
            }
            kua kuaVar = this.f;
            if (kuaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                kuaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        nw3 nw3Var2 = this.d;
        sw3 sw3Var = this.Q;
        if (sw3Var != null) {
            i2 = ((in6) sw3Var).s0(this.y);
        } else {
            if (this.r <= 0) {
                if (ul.Q1()) {
                    this.r = ul.M(150.0f);
                } else {
                    this.r = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (ul.Q1()) {
                    i3 = ul.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = ul.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? ul.n : 0);
            if (this.y) {
                i2 = Math.min(ul.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nw3Var2.getLayoutParams();
        layoutParams.height = i2;
        nw3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: kw3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    tw3 tw3Var = tw3.this;
                    kw3 kw3Var = tw3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (kw3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = tw3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!tw3Var.e) {
                            tw3Var.d();
                            return true;
                        }
                        nw3 nw3Var3 = tw3Var.d;
                        if (nw3Var3 == null || !nw3Var3.isLaidOut() || tw3Var.d.getHeight() <= 0) {
                            int i4 = tw3Var.T + 1;
                            tw3Var.T = i4;
                        }
                        tw3Var.d();
                        tw3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!ul.E && !ul.Q1())) {
            d();
            l();
        }
        kua kuaVar2 = this.f;
        if (kuaVar2 != null) {
            this.x = i2;
            kuaVar2.requestLayout();
            yh9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        sw3 sw3Var2 = this.Q;
        nw3 nw3Var3 = this.d;
        if (sw3Var2 != null) {
            nw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            nw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // jua
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > ul.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !ul.E && !ul.Q1())) {
            if (z) {
                this.s = i;
                qh7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                qh7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            sw3 sw3Var = this.Q;
            if (sw3Var != null) {
                i2 = ((in6) sw3Var).s0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? ul.n : 0);
                if (this.y) {
                    i2 = Math.min(ul.M(200.0f) + i2, ul.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : ul.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                kua kuaVar = this.f;
                if (kuaVar != null) {
                    this.x = layoutParams.height;
                    kuaVar.requestLayout();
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
        mw3 mw3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (mw3Var.isFocused() && i > 0) {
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
        boolean z5 = mw3Var.isFocused() && i > 0;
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
            ul.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof yb5;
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            nw3 nw3Var = this.d;
            if (nw3Var != null) {
                nw3Var.Q.m1();
            }
            mw3 mw3Var = this.a;
            if (mw3Var != null) {
                int currentTextColor = mw3Var.getCurrentTextColor();
                mw3Var.setTextColor(-1);
                mw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        ul.r(this.W);
        ul.r(this.P);
    }

    public void g() {
        nw3 nw3Var = this.d;
        if (nw3Var != null && nw3Var.d1 != uic.t0) {
            this.f.removeView(nw3Var);
            nw3Var = null;
            this.d = null;
        }
        if (nw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        nw3 nw3Var2 = new nw3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = nw3Var2;
        nw3Var2.c = this.c0;
        nw3Var2.V0 = this.U;
        nw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (ul.Q1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new qw3(this));
        this.f.addView(this.d);
    }

    public fw3 getEditText() {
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

    public w44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        sw3 sw3Var = this.Q;
        if (sw3Var != null) {
            return ((in6) sw3Var).s0(this.y);
        }
        Point point = ul.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? ul.n : 0);
        return this.y ? Math.min(ul.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return jm.f();
    }

    public final void k() {
        nw3 nw3Var;
        if (!this.e && (nw3Var = this.d) != null && nw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            nw3 nw3Var2 = this.d;
            if (nw3Var2 != null) {
                nw3Var2.s(false);
            }
            C();
        }
    }

    public final void l() {
        sw3 sw3Var = this.Q;
        mw3 mw3Var = this.a;
        if (sw3Var != null) {
            ((b32) ((in6) sw3Var).a).j(mw3Var);
        } else {
            ul.v1(mw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            nw3 nw3Var = this.d;
            if (nw3Var == null || nw3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new gy0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new ji2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(jb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            nw3 nw3Var2 = this.d;
            if (nw3Var2 != null) {
                nw3Var2.s(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        nw3 nw3Var = this.d;
        return nw3Var != null && nw3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        yt7.e().n(this, yt7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.A();
        }
        kua kuaVar = this.f;
        if (kuaVar != null) {
            kuaVar.r.remove(this);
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
                kua kuaVar = this.f;
                if (kuaVar != null) {
                    kuaVar.requestLayout();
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
        nw3 nw3Var = this.d;
        if (nw3Var != null) {
            nw3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        mw3 mw3Var = this.a;
        mw3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = ul.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            mw3Var.setPadding(fg6.a0 ? ul.M(40.0f) : 0, 0, fg6.a0 ? 0 : ul.M(40.0f), M);
        } else {
            mw3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(sw3 sw3Var) {
        this.Q = sw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(kua kuaVar) {
        kua kuaVar2 = this.f;
        if (kuaVar2 != null) {
            kuaVar2.r.remove(this);
        }
        this.f = kuaVar;
        kuaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        mw3 mw3Var = this.a;
        int inputType = mw3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (mw3Var.getInputType() != i) {
            mw3Var.setInputType(i);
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
            mw3 mw3Var = this.a;
            mw3Var.requestFocus();
            sw3 sw3Var = this.Q;
            if (sw3Var != null) {
                ((b32) ((in6) sw3Var).a).w(mw3Var);
            } else {
                ul.G3(mw3Var);
            }
            if (ul.D || this.w || ul.E || ul.Q1()) {
                return;
            }
            this.N = true;
            x();
            lw3 lw3Var = this.P;
            ul.r(lw3Var);
            ul.f3(lw3Var, 100L);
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
        B((ul.D || this.F) ? 0 : 2);
        mw3 mw3Var = this.a;
        mw3Var.requestFocus();
        sw3 sw3Var = this.Q;
        if (sw3Var != null) {
            ((b32) ((in6) sw3Var).a).w(mw3Var);
        } else {
            ul.G3(mw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        sw3 sw3Var2 = this.Q;
        lw3 lw3Var = this.P;
        if (sw3Var2 == null) {
            if (ul.D || this.w || ul.E || ul.Q1()) {
                return;
            }
            this.N = true;
            ul.r(lw3Var);
            ul.f3(lw3Var, 100L);
            return;
        }
        if (mw3Var.isFocused() && ((b32) ((in6) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (ul.D || z) {
            return;
        }
        this.N = true;
        hf3 hf3Var = this.W;
        ul.r(hf3Var);
        ul.f3(hf3Var, 1500L);
        if (ul.E || ul.Q1()) {
            return;
        }
        ul.r(lw3Var);
        ul.f3(lw3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(rw3 rw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, nw3 nw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public tw3(Context context, mz0 mz0Var, za2 za2Var) {
        this(context, mz0Var, za2Var, 0, false, null);
    }
}
