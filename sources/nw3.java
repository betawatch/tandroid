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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class nw3 extends FrameLayout implements as7, osa {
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
    public final fw3 P;
    public mw3 Q;
    public ew3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final bf3 W;
    public final gw3 a;
    public boolean a0;
    public final b51 b;
    public boolean b0;
    public final ig9 c;
    public int c0;
    public hw3 d;
    public boolean e;
    public psa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public nw3(Context context, psa psaVar, e eVar, int i, boolean z, stb stbVar) {
        super(context);
        this.F = true;
        this.P = new fw3(this, (byte) 0);
        this.W = new bf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = stbVar;
        this.L = i;
        this.h = eVar;
        this.f = psaVar;
        psaVar.r.add(this);
        gw3 gw3Var = new gw3(this, context, stbVar, i);
        this.a = gw3Var;
        gw3Var.setImeOptions(TLObject.FLAG_28);
        gw3Var.setInputType(gw3Var.getInputType() | TLObject.FLAG_14);
        gw3Var.setFocusable(gw3Var.isEnabled());
        gw3Var.setCursorSize(ol.M(20.0f));
        gw3Var.setCursorWidth(1.5f);
        int i2 = xtb.G6;
        vub.l(gw3Var, 30, i2, stbVar);
        if (i == 0) {
            gw3Var.setTextSize(1, 18.0f);
            gw3Var.setMaxLines(4);
            gw3Var.setGravity((pf6.a0 ? 5 : 3) | 16);
            gw3Var.setBackground(null);
            vub.F(gw3Var, xtb.k6, xtb.l6, xtb.p7, stbVar);
            vub.D(gw3Var, xtb.H6, stbVar);
            vub.X(gw3Var, i2, stbVar);
            vub.l(gw3Var, 36, xtb.mg, stbVar);
            gw3Var.setPadding(pf6.a0 ? ol.M(40.0f) : 0, 0, pf6.a0 ? 0 : ol.M(40.0f), ol.M(11.0f));
            boolean z2 = pf6.a0;
            addView(gw3Var, tye.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            gw3Var.setTextSize(1, 16.0f);
            gw3Var.setMaxLines(8);
            gw3Var.setGravity(19);
            gw3Var.setAllowTextEntitiesIntersection(true);
            gw3Var.setHintTextColor(-1929379841);
            gw3Var.setTextColor(-1);
            gw3Var.setCursorColor(-1);
            gw3Var.setBackground(null);
            gw3Var.setClipToPadding(false);
            gw3Var.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
            gw3Var.setHandlesColor(-1);
            gw3Var.setHighlightColor(822083583);
            gw3Var.setLinkTextColor(-12147733);
            gw3Var.E = -1;
            gw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(gw3Var, tye.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            gw3Var.setTextSize(1, 18.0f);
            gw3Var.setMaxLines(4);
            gw3Var.setGravity(19);
            vub.D(gw3Var, xtb.t5, stbVar);
            vub.X(gw3Var, xtb.j5, stbVar);
            gw3Var.setBackground(null);
            gw3Var.setPadding(0, ol.M(11.0f), 0, ol.M(12.0f));
            addView(gw3Var, tye.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            gw3Var.setTextSize(1, 18.0f);
            gw3Var.setMaxLines(4);
            gw3Var.setGravity(19);
            vub.D(gw3Var, xtb.t5, stbVar);
            vub.X(gw3Var, xtb.j5, stbVar);
            gw3Var.setBackground(null);
            gw3Var.setPadding(0, ol.M(11.0f), 0, ol.M(12.0f));
            addView(gw3Var, tye.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        b51 b51Var = new b51(this, context);
        this.b = b51Var;
        b51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ig9 ig9Var = new ig9(context);
        this.c = ig9Var;
        b51Var.setImageDrawable(ig9Var);
        if (i == 0) {
            vub.x(this, ig9Var, xtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(b51Var, tye.d(48, 48.0f, (pf6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            ig9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            ig9Var.a(R.drawable.input_smile, false);
            addView(b51Var, tye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            vub.x(this, ig9Var, xtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(b51Var, tye.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            vub.x(this, ig9Var, xtb.f7, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(b51Var, tye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            vub.x(this, ig9Var, xtb.Oe, stbVar, PorterDuff.Mode.MULTIPLY);
            ig9Var.a(R.drawable.input_smile, false);
            addView(b51Var, tye.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, -1);
        rub M = vub.M(i3);
        b51Var.setBackground(f0);
        vub.j(b51Var, f0, null, M, stbVar);
        b51Var.setOnClickListener(new c0(this, psaVar, stbVar, (byte) 28));
        b51Var.setContentDescription(pf6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [ew3] */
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
                if (this.Q == null && (ol.D || ol.E)) {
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
        hw3 hw3Var = this.d;
        if (hw3Var != null) {
            hw3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        hw3 hw3Var2 = this.d;
        mw3 mw3Var = this.Q;
        if (mw3Var != null) {
            i2 = ((sfd) mw3Var).O0(this.y);
        } else {
            if (this.r <= 0) {
                if (ol.P1()) {
                    this.r = ol.M(150.0f);
                } else {
                    this.r = zg7.d1().getInt("kbd_height", ol.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (ol.P1()) {
                    i3 = ol.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = zg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = ol.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? ol.n : 0);
            if (this.y) {
                i2 = Math.min(ol.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hw3Var2.getLayoutParams();
        layoutParams.height = i2;
        hw3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: ew3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    nw3 nw3Var = nw3.this;
                    ew3 ew3Var = nw3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (ew3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = nw3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!nw3Var.e) {
                            nw3Var.d();
                            return true;
                        }
                        hw3 hw3Var3 = nw3Var.d;
                        if (hw3Var3 == null || !hw3Var3.isLaidOut() || nw3Var.d.getHeight() <= 0) {
                            int i4 = nw3Var.T + 1;
                            nw3Var.T = i4;
                        }
                        nw3Var.d();
                        nw3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!ol.E && !ol.P1())) {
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
        mw3 mw3Var2 = this.Q;
        hw3 hw3Var3 = this.d;
        if (mw3Var2 != null) {
            hw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            hw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // osa
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > ol.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !ol.E && !ol.P1())) {
            if (z) {
                this.s = i;
                zg7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                zg7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            mw3 mw3Var = this.Q;
            if (mw3Var != null) {
                i2 = ((sfd) mw3Var).O0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? ol.n : 0);
                if (this.y) {
                    i2 = Math.min(ol.M(200.0f) + i2, ol.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : ol.q.x;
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
        gw3 gw3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (gw3Var.isFocused() && i > 0) {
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
        boolean z5 = gw3Var.isFocused() && i > 0;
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
            ol.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof jb5;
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
            hw3 hw3Var = this.d;
            if (hw3Var != null) {
                hw3Var.Q.m1();
            }
            gw3 gw3Var = this.a;
            if (gw3Var != null) {
                int currentTextColor = gw3Var.getCurrentTextColor();
                gw3Var.setTextColor(-1);
                gw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        ol.r(this.W);
        ol.r(this.P);
    }

    public void g() {
        hw3 hw3Var = this.d;
        if (hw3Var != null && hw3Var.d1 != ygc.t0) {
            this.f.removeView(hw3Var);
            hw3Var = null;
            this.d = null;
        }
        if (hw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        hw3 hw3Var2 = new hw3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = hw3Var2;
        hw3Var2.c = this.c0;
        hw3Var2.V0 = this.U;
        hw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (ol.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new kw3(this));
        this.f.addView(this.d);
    }

    public zv3 getEditText() {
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

    public r44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        mw3 mw3Var = this.Q;
        if (mw3Var != null) {
            return ((sfd) mw3Var).O0(this.y);
        }
        Point point = ol.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? ol.n : 0);
        return this.y ? Math.min(ol.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return dm.f();
    }

    public final void k() {
        hw3 hw3Var;
        if (!this.e && (hw3Var = this.d) != null && hw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            hw3 hw3Var2 = this.d;
            if (hw3Var2 != null) {
                hw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        mw3 mw3Var = this.Q;
        gw3 gw3Var = this.a;
        if (mw3Var != null) {
            ((w22) ((sfd) mw3Var).a).j(gw3Var);
        } else {
            ol.u1(gw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            hw3 hw3Var = this.d;
            if (hw3Var == null || hw3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ay0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new ei2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            hw3 hw3Var2 = this.d;
            if (hw3Var2 != null) {
                hw3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        hw3 hw3Var = this.d;
        return hw3Var != null && hw3Var.getVisibility() == 0;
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
        hw3 hw3Var = this.d;
        if (hw3Var != null) {
            hw3Var.z();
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
        hw3 hw3Var = this.d;
        if (hw3Var != null) {
            hw3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        gw3 gw3Var = this.a;
        gw3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = ol.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            gw3Var.setPadding(pf6.a0 ? ol.M(40.0f) : 0, 0, pf6.a0 ? 0 : ol.M(40.0f), M);
        } else {
            gw3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(mw3 mw3Var) {
        this.Q = mw3Var;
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
        gw3 gw3Var = this.a;
        int inputType = gw3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (gw3Var.getInputType() != i) {
            gw3Var.setInputType(i);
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
            gw3 gw3Var = this.a;
            gw3Var.requestFocus();
            mw3 mw3Var = this.Q;
            if (mw3Var != null) {
                ((w22) ((sfd) mw3Var).a).v(gw3Var);
            } else {
                ol.F3(gw3Var);
            }
            if (ol.D || this.w || ol.E || ol.P1()) {
                return;
            }
            this.N = true;
            x();
            fw3 fw3Var = this.P;
            ol.r(fw3Var);
            ol.e3(fw3Var, 100L);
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
        B((ol.D || this.F) ? 0 : 2);
        gw3 gw3Var = this.a;
        gw3Var.requestFocus();
        mw3 mw3Var = this.Q;
        if (mw3Var != null) {
            ((w22) ((sfd) mw3Var).a).v(gw3Var);
        } else {
            ol.F3(gw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        mw3 mw3Var2 = this.Q;
        fw3 fw3Var = this.P;
        if (mw3Var2 == null) {
            if (ol.D || this.w || ol.E || ol.P1()) {
                return;
            }
            this.N = true;
            ol.r(fw3Var);
            ol.e3(fw3Var, 100L);
            return;
        }
        if (gw3Var.isFocused() && ((w22) ((sfd) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (ol.D || z) {
            return;
        }
        this.N = true;
        bf3 bf3Var = this.W;
        ol.r(bf3Var);
        ol.e3(bf3Var, 1500L);
        if (ol.E || ol.P1()) {
            return;
        }
        ol.r(fw3Var);
        ol.e3(fw3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(lw3 lw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, hw3 hw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public nw3(Context context, gz0 gz0Var, ua2 ua2Var) {
        this(context, gz0Var, ua2Var, 0, false, null);
    }
}
