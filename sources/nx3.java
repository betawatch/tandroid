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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class nx3 extends FrameLayout implements tw7, nya {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final k0c M;
    public boolean N;
    public boolean O;
    public final gx3 P;
    public mx3 Q;
    public fx3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final uf3 W;
    public final hx3 a;
    public boolean a0;
    public final j51 b;
    public boolean b0;
    public final vl9 c;
    public int c0;
    public ix3 d;
    public boolean e;
    public oya f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public nx3(Context context, oya oyaVar, e eVar, int i, boolean z, k0c k0cVar) {
        super(context);
        this.F = true;
        this.P = new gx3(this, (byte) 0);
        this.W = new uf3(this, (byte) 19);
        this.c0 = 2;
        this.J = z;
        this.M = k0cVar;
        this.L = i;
        this.h = eVar;
        this.f = oyaVar;
        oyaVar.r.add(this);
        hx3 hx3Var = new hx3(this, context, k0cVar, i);
        this.a = hx3Var;
        hx3Var.setImeOptions(TLObject.FLAG_28);
        hx3Var.setInputType(hx3Var.getInputType() | TLObject.FLAG_14);
        hx3Var.setFocusable(hx3Var.isEnabled());
        hx3Var.setCursorSize(bm.M(20.0f));
        hx3Var.setCursorWidth(1.5f);
        int i2 = p0c.A6;
        r1c.l(hx3Var, 30, i2, k0cVar);
        if (i == 0) {
            hx3Var.setTextSize(1, 18.0f);
            hx3Var.setMaxLines(4);
            hx3Var.setGravity((wi6.a0 ? 5 : 3) | 16);
            hx3Var.setBackground(null);
            r1c.F(hx3Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
            r1c.D(hx3Var, p0c.B6, k0cVar);
            r1c.X(hx3Var, i2, k0cVar);
            r1c.l(hx3Var, 36, p0c.gg, k0cVar);
            hx3Var.setPadding(wi6.a0 ? bm.M(40.0f) : 0, 0, wi6.a0 ? 0 : bm.M(40.0f), bm.M(11.0f));
            boolean z2 = wi6.a0;
            addView(hx3Var, n6f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            hx3Var.setTextSize(1, 16.0f);
            hx3Var.setMaxLines(8);
            hx3Var.setGravity(19);
            hx3Var.setAllowTextEntitiesIntersection(true);
            hx3Var.setHintTextColor(-1929379841);
            hx3Var.setTextColor(-1);
            hx3Var.setCursorColor(-1);
            hx3Var.setBackground(null);
            hx3Var.setClipToPadding(false);
            hx3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            hx3Var.setHandlesColor(-1);
            hx3Var.setHighlightColor(822083583);
            hx3Var.setLinkTextColor(-12147733);
            hx3Var.E = -1;
            hx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(hx3Var, n6f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            hx3Var.setTextSize(1, 18.0f);
            hx3Var.setMaxLines(4);
            hx3Var.setGravity(19);
            r1c.D(hx3Var, p0c.n5, k0cVar);
            r1c.X(hx3Var, p0c.d5, k0cVar);
            hx3Var.setBackground(null);
            hx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(hx3Var, n6f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            hx3Var.setTextSize(1, 18.0f);
            hx3Var.setMaxLines(4);
            hx3Var.setGravity(19);
            r1c.D(hx3Var, p0c.n5, k0cVar);
            r1c.X(hx3Var, p0c.d5, k0cVar);
            hx3Var.setBackground(null);
            hx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(hx3Var, n6f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        j51 j51Var = new j51(this, context);
        this.b = j51Var;
        j51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        vl9 vl9Var = new vl9(context);
        this.c = vl9Var;
        j51Var.setImageDrawable(vl9Var);
        if (i == 0) {
            r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
            vl9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(j51Var, n6f.d(48, 48.0f, (wi6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            vl9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            vl9Var.a(R.drawable.input_smile, false);
            addView(j51Var, n6f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
            vl9Var.a(R.drawable.input_smile, false);
            addView(j51Var, n6f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            r1c.x(this, vl9Var, p0c.Z6, k0cVar, PorterDuff.Mode.MULTIPLY);
            vl9Var.a(R.drawable.input_smile, false);
            addView(j51Var, n6f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            r1c.x(this, vl9Var, p0c.Ie, k0cVar, PorterDuff.Mode.MULTIPLY);
            vl9Var.a(R.drawable.input_smile, false);
            addView(j51Var, n6f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, -1);
        n1c M = r1c.M(i3);
        j51Var.setBackground(d0);
        r1c.j(j51Var, d0, null, M, k0cVar);
        j51Var.setOnClickListener(new c0(this, oyaVar, k0cVar, (byte) 28));
        j51Var.setContentDescription(wi6.M0(2131751152, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [fx3] */
    public final void B(int i) {
        int i2;
        vl9 vl9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    vl9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    vl9Var.a(R.drawable.input_smile, true);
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
            oya oyaVar = this.f;
            if (oyaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                oyaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        ix3 ix3Var = this.d;
        if (ix3Var != null) {
            ix3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        ix3 ix3Var2 = this.d;
        mx3 mx3Var = this.Q;
        if (mx3Var != null) {
            i2 = ((mnd) mx3Var).p(this.y);
        } else {
            if (this.r <= 0) {
                if (bm.S1()) {
                    this.r = bm.M(150.0f);
                } else {
                    this.r = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (bm.S1()) {
                    i3 = bm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ix3Var2.getLayoutParams();
        layoutParams.height = i2;
        ix3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: fx3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    nx3 nx3Var = nx3.this;
                    fx3 fx3Var = nx3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (fx3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = nx3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!nx3Var.e) {
                            nx3Var.d();
                            return true;
                        }
                        ix3 ix3Var3 = nx3Var.d;
                        if (ix3Var3 == null || !ix3Var3.isLaidOut() || nx3Var.d.getHeight() <= 0) {
                            int i4 = nx3Var.T + 1;
                            nx3Var.T = i4;
                        }
                        nx3Var.d();
                        nx3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!bm.E && !bm.S1())) {
            d();
            l();
        }
        oya oyaVar2 = this.f;
        if (oyaVar2 != null) {
            this.x = i2;
            oyaVar2.requestLayout();
            vl9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        mx3 mx3Var2 = this.Q;
        ix3 ix3Var3 = this.d;
        if (mx3Var2 != null) {
            ix3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            ix3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // nya
    public final void L(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !bm.E && !bm.S1())) {
            if (z) {
                this.s = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                pk7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            mx3 mx3Var = this.Q;
            if (mx3Var != null) {
                i2 = ((mnd) mx3Var).p(this.y);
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
                oya oyaVar = this.f;
                if (oyaVar != null) {
                    this.x = layoutParams.height;
                    oyaVar.requestLayout();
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
        hx3 hx3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (hx3Var.isFocused() && i > 0) {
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
        boolean z5 = hx3Var.isFocused() && i > 0;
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
        return this instanceof ne5;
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            ix3 ix3Var = this.d;
            if (ix3Var != null) {
                ix3Var.Q.n1();
            }
            hx3 hx3Var = this.a;
            if (hx3Var != null) {
                int currentTextColor = hx3Var.getCurrentTextColor();
                hx3Var.setTextColor(-1);
                hx3Var.setTextColor(currentTextColor);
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
        ix3 ix3Var = this.d;
        if (ix3Var != null && ix3Var.d1 != znc.t0) {
            this.f.removeView(ix3Var);
            ix3Var = null;
            this.d = null;
        }
        if (ix3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        ix3 ix3Var2 = new ix3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = ix3Var2;
        ix3Var2.c = this.c0;
        ix3Var2.V0 = this.U;
        ix3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new kx3(this));
        this.f.addView(this.d);
    }

    public zw3 getEditText() {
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

    public n54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        mx3 mx3Var = this.Q;
        if (mx3Var != null) {
            return ((mnd) mx3Var).p(this.y);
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
        ix3 ix3Var;
        if (!this.e && (ix3Var = this.d) != null && ix3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ix3 ix3Var2 = this.d;
            if (ix3Var2 != null) {
                ix3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        mx3 mx3Var = this.Q;
        hx3 hx3Var = this.a;
        if (mx3Var != null) {
            ((u22) ((mnd) mx3Var).b).j(hx3Var);
        } else {
            bm.x1(hx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            ix3 ix3Var = this.d;
            if (ix3Var == null || ix3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new hy0(this, measuredHeight, (byte) 1));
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
            ix3 ix3Var2 = this.d;
            if (ix3Var2 != null) {
                ix3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        ix3 ix3Var = this.d;
        return ix3Var != null && ix3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        xw7.e().n(this, xw7.q4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        ix3 ix3Var = this.d;
        if (ix3Var != null) {
            ix3Var.A();
        }
        oya oyaVar = this.f;
        if (oyaVar != null) {
            oyaVar.r.remove(this);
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
                oya oyaVar = this.f;
                if (oyaVar != null) {
                    oyaVar.requestLayout();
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
        ix3 ix3Var = this.d;
        if (ix3Var != null) {
            ix3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        hx3 hx3Var = this.a;
        hx3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = bm.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            hx3Var.setPadding(wi6.a0 ? bm.M(40.0f) : 0, 0, wi6.a0 ? 0 : bm.M(40.0f), M);
        } else {
            hx3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(mx3 mx3Var) {
        this.Q = mx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(oya oyaVar) {
        oya oyaVar2 = this.f;
        if (oyaVar2 != null) {
            oyaVar2.r.remove(this);
        }
        this.f = oyaVar;
        oyaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        hx3 hx3Var = this.a;
        int inputType = hx3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (hx3Var.getInputType() != i) {
            hx3Var.setInputType(i);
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
            hx3 hx3Var = this.a;
            hx3Var.requestFocus();
            mx3 mx3Var = this.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
            }
            if (bm.D || this.w || bm.E || bm.S1()) {
                return;
            }
            this.N = true;
            x();
            gx3 gx3Var = this.P;
            bm.r(gx3Var);
            bm.h3(gx3Var, 100L);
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
        hx3 hx3Var = this.a;
        hx3Var.requestFocus();
        mx3 mx3Var = this.Q;
        if (mx3Var != null) {
            ((u22) ((mnd) mx3Var).b).v(hx3Var);
        } else {
            bm.I3(hx3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        mx3 mx3Var2 = this.Q;
        gx3 gx3Var = this.P;
        if (mx3Var2 == null) {
            if (bm.D || this.w || bm.E || bm.S1()) {
                return;
            }
            this.N = true;
            bm.r(gx3Var);
            bm.h3(gx3Var, 100L);
            return;
        }
        if (hx3Var.isFocused() && ((u22) ((mnd) this.Q).b).G) {
            z = true;
        }
        this.w = z;
        if (bm.D || z) {
            return;
        }
        this.N = true;
        uf3 uf3Var = this.W;
        bm.r(uf3Var);
        bm.h3(uf3Var, 1500L);
        if (bm.E || bm.S1()) {
            return;
        }
        bm.r(gx3Var);
        bm.h3(gx3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void x() {
    }

    public void setDelegate(lx3 lx3Var) {
    }

    public void h(Canvas canvas, ix3 ix3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public nx3(Context context, nz0 nz0Var, eb2 eb2Var) {
        this(context, nz0Var, eb2Var, 0, false, null);
    }
}
