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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class ow3 extends FrameLayout implements as7, osa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final stb M;
    public boolean N;
    public boolean O;
    public final gw3 P;
    public nw3 Q;
    public fw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final cf3 W;
    public final hw3 a;
    public boolean a0;
    public final c51 b;
    public boolean b0;
    public final ig9 c;
    public int c0;
    public iw3 d;
    public boolean e;
    public psa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public ow3(Context context, psa psaVar, e eVar, int i, boolean z, stb stbVar) {
        super(context);
        this.F = true;
        this.P = new gw3(this, (byte) 0);
        this.W = new cf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = stbVar;
        this.L = i;
        this.h = eVar;
        this.f = psaVar;
        psaVar.r.add(this);
        hw3 hw3Var = new hw3(this, context, stbVar, i);
        this.a = hw3Var;
        hw3Var.setImeOptions(TLObject.FLAG_28);
        hw3Var.setInputType(hw3Var.getInputType() | TLObject.FLAG_14);
        hw3Var.setFocusable(hw3Var.isEnabled());
        hw3Var.setCursorSize(pl.M(20.0f));
        hw3Var.setCursorWidth(1.5f);
        int i2 = wtb.G6;
        uub.l(hw3Var, 30, i2, stbVar);
        if (i == 0) {
            hw3Var.setTextSize(1, 18.0f);
            hw3Var.setMaxLines(4);
            hw3Var.setGravity((qf6.a0 ? 5 : 3) | 16);
            hw3Var.setBackground(null);
            uub.F(hw3Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
            uub.D(hw3Var, wtb.H6, stbVar);
            uub.X(hw3Var, i2, stbVar);
            uub.l(hw3Var, 36, wtb.mg, stbVar);
            hw3Var.setPadding(qf6.a0 ? pl.M(40.0f) : 0, 0, qf6.a0 ? 0 : pl.M(40.0f), pl.M(11.0f));
            boolean z2 = qf6.a0;
            addView(hw3Var, sye.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            hw3Var.setTextSize(1, 16.0f);
            hw3Var.setMaxLines(8);
            hw3Var.setGravity(19);
            hw3Var.setAllowTextEntitiesIntersection(true);
            hw3Var.setHintTextColor(-1929379841);
            hw3Var.setTextColor(-1);
            hw3Var.setCursorColor(-1);
            hw3Var.setBackground(null);
            hw3Var.setClipToPadding(false);
            hw3Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
            hw3Var.setHandlesColor(-1);
            hw3Var.setHighlightColor(822083583);
            hw3Var.setLinkTextColor(-12147733);
            hw3Var.E = -1;
            hw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(hw3Var, sye.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            hw3Var.setTextSize(1, 18.0f);
            hw3Var.setMaxLines(4);
            hw3Var.setGravity(19);
            uub.D(hw3Var, wtb.t5, stbVar);
            uub.X(hw3Var, wtb.j5, stbVar);
            hw3Var.setBackground(null);
            hw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
            addView(hw3Var, sye.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            hw3Var.setTextSize(1, 18.0f);
            hw3Var.setMaxLines(4);
            hw3Var.setGravity(19);
            uub.D(hw3Var, wtb.t5, stbVar);
            uub.X(hw3Var, wtb.j5, stbVar);
            hw3Var.setBackground(null);
            hw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
            addView(hw3Var, sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        c51 c51Var = new c51(this, context);
        this.b = c51Var;
        c51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ig9 ig9Var = new ig9(context);
        this.c = ig9Var;
        c51Var.setImageDrawable(ig9Var);
        if (i == 0) {
            uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(c51Var, sye.d(48, 48.0f, (qf6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            ig9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            ig9Var.a(R.drawable.input_smile, false);
            addView(c51Var, sye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(c51Var, sye.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            uub.x(this, ig9Var, wtb.f7, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(c51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            uub.x(this, ig9Var, wtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(c51Var, sye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i3, stbVar), 1, -1);
        qub M = uub.M(i3);
        c51Var.setBackground(f0);
        uub.j(c51Var, f0, null, M, stbVar);
        c51Var.setOnClickListener(new c0(this, psaVar, stbVar, (byte) 28));
        c51Var.setContentDescription(qf6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [fw3] */
    public final void B(int i) {
        int i2;
        ig9 ig9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    ig9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    ig9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.Q == null && (pl.D || pl.E)) {
                    this.d.setVisibility(8);
                    this.V = 0.0f;
                }
            }
            psa psaVar = this.f;
            if (psaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                psaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            iw3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        iw3 iw3Var2 = this.d;
        nw3 nw3Var = this.Q;
        if (nw3Var != null) {
            i2 = ((rfd) nw3Var).O0(this.y);
        } else {
            if (this.r <= 0) {
                if (pl.Q1()) {
                    this.r = pl.M(150.0f);
                } else {
                    this.r = ah7.d1().getInt("kbd_height", pl.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (pl.Q1()) {
                    i3 = pl.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = ah7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = pl.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? pl.n : 0);
            if (this.y) {
                i2 = Math.min(pl.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iw3Var2.getLayoutParams();
        layoutParams.height = i2;
        iw3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: fw3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    ow3 ow3Var = ow3.this;
                    fw3 fw3Var = ow3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (fw3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = ow3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!ow3Var.e) {
                            ow3Var.d();
                            return true;
                        }
                        iw3 iw3Var3 = ow3Var.d;
                        if (iw3Var3 == null || !iw3Var3.isLaidOut() || ow3Var.d.getHeight() <= 0) {
                            int i4 = ow3Var.T + 1;
                            ow3Var.T = i4;
                        }
                        ow3Var.d();
                        ow3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!pl.E && !pl.Q1())) {
            d();
            l();
        }
        psa psaVar2 = this.f;
        if (psaVar2 != null) {
            this.x = i2;
            psaVar2.requestLayout();
            ig9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        nw3 nw3Var2 = this.Q;
        iw3 iw3Var3 = this.d;
        if (nw3Var2 != null) {
            iw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            iw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // osa
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > pl.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !pl.E && !pl.Q1())) {
            if (z) {
                this.s = i;
                ah7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ah7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            nw3 nw3Var = this.Q;
            if (nw3Var != null) {
                i2 = ((rfd) nw3Var).O0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? pl.n : 0);
                if (this.y) {
                    i2 = Math.min(pl.M(200.0f) + i2, pl.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : pl.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                psa psaVar = this.f;
                if (psaVar != null) {
                    this.x = layoutParams.height;
                    psaVar.requestLayout();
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
        hw3 hw3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (hw3Var.isFocused() && i > 0) {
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
        boolean z5 = hw3Var.isFocused() && i > 0;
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
            pl.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof kb5;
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            iw3 iw3Var = this.d;
            if (iw3Var != null) {
                iw3Var.Q.m1();
            }
            hw3 hw3Var = this.a;
            if (hw3Var != null) {
                int currentTextColor = hw3Var.getCurrentTextColor();
                hw3Var.setTextColor(-1);
                hw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        pl.r(this.W);
        pl.r(this.P);
    }

    public void g() {
        iw3 iw3Var = this.d;
        if (iw3Var != null && iw3Var.d1 != ygc.t0) {
            this.f.removeView(iw3Var);
            iw3Var = null;
            this.d = null;
        }
        if (iw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        iw3 iw3Var2 = new iw3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = iw3Var2;
        iw3Var2.c = this.c0;
        iw3Var2.V0 = this.U;
        iw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (pl.Q1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new lw3(this));
        this.f.addView(this.d);
    }

    public aw3 getEditText() {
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

    public s44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        nw3 nw3Var = this.Q;
        if (nw3Var != null) {
            return ((rfd) nw3Var).O0(this.y);
        }
        Point point = pl.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? pl.n : 0);
        return this.y ? Math.min(pl.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return em.f();
    }

    public final void k() {
        iw3 iw3Var;
        if (!this.e && (iw3Var = this.d) != null && iw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            iw3 iw3Var2 = this.d;
            if (iw3Var2 != null) {
                iw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        nw3 nw3Var = this.Q;
        hw3 hw3Var = this.a;
        if (nw3Var != null) {
            ((x22) ((rfd) nw3Var).a).j(hw3Var);
        } else {
            pl.v1(hw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            iw3 iw3Var = this.d;
            if (iw3Var == null || iw3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new by0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new fi2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            iw3 iw3Var2 = this.d;
            if (iw3Var2 != null) {
                iw3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        iw3 iw3Var = this.d;
        return iw3Var != null && iw3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        es7.e().n(this, es7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            iw3Var.z();
        }
        psa psaVar = this.f;
        if (psaVar != null) {
            psaVar.r.remove(this);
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
                psa psaVar = this.f;
                if (psaVar != null) {
                    psaVar.requestLayout();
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
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            iw3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        hw3 hw3Var = this.a;
        hw3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = pl.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            hw3Var.setPadding(qf6.a0 ? pl.M(40.0f) : 0, 0, qf6.a0 ? 0 : pl.M(40.0f), M);
        } else {
            hw3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(nw3 nw3Var) {
        this.Q = nw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(psa psaVar) {
        psa psaVar2 = this.f;
        if (psaVar2 != null) {
            psaVar2.r.remove(this);
        }
        this.f = psaVar;
        psaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        hw3 hw3Var = this.a;
        int inputType = hw3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (hw3Var.getInputType() != i) {
            hw3Var.setInputType(i);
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
            hw3 hw3Var = this.a;
            hw3Var.requestFocus();
            nw3 nw3Var = this.Q;
            if (nw3Var != null) {
                ((x22) ((rfd) nw3Var).a).v(hw3Var);
            } else {
                pl.G3(hw3Var);
            }
            if (pl.D || this.w || pl.E || pl.Q1()) {
                return;
            }
            this.N = true;
            x();
            gw3 gw3Var = this.P;
            pl.r(gw3Var);
            pl.f3(gw3Var, 100L);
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
        B((pl.D || this.F) ? 0 : 2);
        hw3 hw3Var = this.a;
        hw3Var.requestFocus();
        nw3 nw3Var = this.Q;
        if (nw3Var != null) {
            ((x22) ((rfd) nw3Var).a).v(hw3Var);
        } else {
            pl.G3(hw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        nw3 nw3Var2 = this.Q;
        gw3 gw3Var = this.P;
        if (nw3Var2 == null) {
            if (pl.D || this.w || pl.E || pl.Q1()) {
                return;
            }
            this.N = true;
            pl.r(gw3Var);
            pl.f3(gw3Var, 100L);
            return;
        }
        if (hw3Var.isFocused() && ((x22) ((rfd) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (pl.D || z) {
            return;
        }
        this.N = true;
        cf3 cf3Var = this.W;
        pl.r(cf3Var);
        pl.f3(cf3Var, 1500L);
        if (pl.E || pl.Q1()) {
            return;
        }
        pl.r(gw3Var);
        pl.f3(gw3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(mw3 mw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, iw3 iw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public ow3(Context context, hz0 hz0Var, va2 va2Var) {
        this(context, hz0Var, va2Var, 0, false, null);
    }
}
