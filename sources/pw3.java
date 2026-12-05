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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class pw3 extends FrameLayout implements nt7, aua {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final hvb M;
    public boolean N;
    public boolean O;
    public final hw3 P;
    public ow3 Q;
    public gw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final bf3 W;
    public final iw3 a;
    public boolean a0;
    public final c51 b;
    public boolean b0;
    public final nh9 c;
    public int c0;
    public jw3 d;
    public boolean e;
    public bua f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public pw3(Context context, bua buaVar, e eVar, int i, boolean z, hvb hvbVar) {
        super(context);
        this.F = true;
        this.P = new hw3(this, (byte) 0);
        this.W = new bf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = hvbVar;
        this.L = i;
        this.h = eVar;
        this.f = buaVar;
        buaVar.r.add(this);
        iw3 iw3Var = new iw3(this, context, hvbVar, i);
        this.a = iw3Var;
        iw3Var.setImeOptions(TLObject.FLAG_28);
        iw3Var.setInputType(iw3Var.getInputType() | TLObject.FLAG_14);
        iw3Var.setFocusable(iw3Var.isEnabled());
        iw3Var.setCursorSize(pl.M(20.0f));
        iw3Var.setCursorWidth(1.5f);
        int i2 = lvb.G6;
        jwb.l(iw3Var, 30, i2, hvbVar);
        if (i == 0) {
            iw3Var.setTextSize(1, 18.0f);
            iw3Var.setMaxLines(4);
            iw3Var.setGravity((ag6.a0 ? 5 : 3) | 16);
            iw3Var.setBackground(null);
            jwb.F(iw3Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
            jwb.D(iw3Var, lvb.H6, hvbVar);
            jwb.X(iw3Var, i2, hvbVar);
            jwb.l(iw3Var, 36, lvb.mg, hvbVar);
            iw3Var.setPadding(ag6.a0 ? pl.M(40.0f) : 0, 0, ag6.a0 ? 0 : pl.M(40.0f), pl.M(11.0f));
            boolean z2 = ag6.a0;
            addView(iw3Var, j0f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            iw3Var.setTextSize(1, 16.0f);
            iw3Var.setMaxLines(8);
            iw3Var.setGravity(19);
            iw3Var.setAllowTextEntitiesIntersection(true);
            iw3Var.setHintTextColor(-1929379841);
            iw3Var.setTextColor(-1);
            iw3Var.setCursorColor(-1);
            iw3Var.setBackground(null);
            iw3Var.setClipToPadding(false);
            iw3Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
            iw3Var.setHandlesColor(-1);
            iw3Var.setHighlightColor(822083583);
            iw3Var.setLinkTextColor(-12147733);
            iw3Var.E = -1;
            iw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(iw3Var, j0f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            iw3Var.setTextSize(1, 18.0f);
            iw3Var.setMaxLines(4);
            iw3Var.setGravity(19);
            jwb.D(iw3Var, lvb.t5, hvbVar);
            jwb.X(iw3Var, lvb.j5, hvbVar);
            iw3Var.setBackground(null);
            iw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
            addView(iw3Var, j0f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            iw3Var.setTextSize(1, 18.0f);
            iw3Var.setMaxLines(4);
            iw3Var.setGravity(19);
            jwb.D(iw3Var, lvb.t5, hvbVar);
            jwb.X(iw3Var, lvb.j5, hvbVar);
            iw3Var.setBackground(null);
            iw3Var.setPadding(0, pl.M(11.0f), 0, pl.M(12.0f));
            addView(iw3Var, j0f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        c51 c51Var = new c51(this, context);
        this.b = c51Var;
        c51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        nh9 nh9Var = new nh9(context);
        this.c = nh9Var;
        c51Var.setImageDrawable(nh9Var);
        if (i == 0) {
            jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
            nh9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(c51Var, j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            nh9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            nh9Var.a(R.drawable.input_smile, false);
            addView(c51Var, j0f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
            nh9Var.a(R.drawable.input_smile, false);
            addView(c51Var, j0f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            jwb.x(this, nh9Var, lvb.f7, hvbVar, PorterDuff.Mode.MULTIPLY);
            nh9Var.a(R.drawable.input_smile, false);
            addView(c51Var, j0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            jwb.x(this, nh9Var, lvb.Oe, hvbVar, PorterDuff.Mode.MULTIPLY);
            nh9Var.a(R.drawable.input_smile, false);
            addView(c51Var, j0f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 1, -1);
        fwb M = jwb.M(i3);
        c51Var.setBackground(f0);
        jwb.j(c51Var, f0, null, M, hvbVar);
        c51Var.setOnClickListener(new c0(this, buaVar, hvbVar, (byte) 28));
        c51Var.setContentDescription(ag6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [gw3] */
    public final void B(int i) {
        int i2;
        nh9 nh9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    nh9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    nh9Var.a(R.drawable.input_smile, true);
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
            bua buaVar = this.f;
            if (buaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                buaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        jw3 jw3Var = this.d;
        if (jw3Var != null) {
            jw3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        jw3 jw3Var2 = this.d;
        ow3 ow3Var = this.Q;
        if (ow3Var != null) {
            i2 = ((ghd) ow3Var).M0(this.y);
        } else {
            if (this.r <= 0) {
                if (pl.Q1()) {
                    this.r = pl.M(150.0f);
                } else {
                    this.r = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (pl.Q1()) {
                    i3 = pl.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = kh7.d1().getInt("kbd_height_land3", pl.M(200.0f));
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jw3Var2.getLayoutParams();
        layoutParams.height = i2;
        jw3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: gw3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    pw3 pw3Var = pw3.this;
                    gw3 gw3Var = pw3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (gw3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = pw3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!pw3Var.e) {
                            pw3Var.d();
                            return true;
                        }
                        jw3 jw3Var3 = pw3Var.d;
                        if (jw3Var3 == null || !jw3Var3.isLaidOut() || pw3Var.d.getHeight() <= 0) {
                            int i4 = pw3Var.T + 1;
                            pw3Var.T = i4;
                        }
                        pw3Var.d();
                        pw3Var.l();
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
        bua buaVar2 = this.f;
        if (buaVar2 != null) {
            this.x = i2;
            buaVar2.requestLayout();
            nh9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        ow3 ow3Var2 = this.Q;
        jw3 jw3Var3 = this.d;
        if (ow3Var2 != null) {
            jw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            jw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // aua
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > pl.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !pl.E && !pl.Q1())) {
            if (z) {
                this.s = i;
                kh7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                kh7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            ow3 ow3Var = this.Q;
            if (ow3Var != null) {
                i2 = ((ghd) ow3Var).M0(this.y);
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
                bua buaVar = this.f;
                if (buaVar != null) {
                    this.x = layoutParams.height;
                    buaVar.requestLayout();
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
        iw3 iw3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (iw3Var.isFocused() && i > 0) {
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
        boolean z5 = iw3Var.isFocused() && i > 0;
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
        return this instanceof sb5;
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            jw3 jw3Var = this.d;
            if (jw3Var != null) {
                jw3Var.Q.l1();
            }
            iw3 iw3Var = this.a;
            if (iw3Var != null) {
                int currentTextColor = iw3Var.getCurrentTextColor();
                iw3Var.setTextColor(-1);
                iw3Var.setTextColor(currentTextColor);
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
        jw3 jw3Var = this.d;
        if (jw3Var != null && jw3Var.d1 != nic.t0) {
            this.f.removeView(jw3Var);
            jw3Var = null;
            this.d = null;
        }
        if (jw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        jw3 jw3Var2 = new jw3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = jw3Var2;
        jw3Var2.c = this.c0;
        jw3Var2.V0 = this.U;
        jw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (pl.Q1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new mw3(this));
        this.f.addView(this.d);
    }

    public bw3 getEditText() {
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
        ow3 ow3Var = this.Q;
        if (ow3Var != null) {
            return ((ghd) ow3Var).M0(this.y);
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
        jw3 jw3Var;
        if (!this.e && (jw3Var = this.d) != null && jw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            jw3 jw3Var2 = this.d;
            if (jw3Var2 != null) {
                jw3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        ow3 ow3Var = this.Q;
        iw3 iw3Var = this.a;
        if (ow3Var != null) {
            ((w22) ((ghd) ow3Var).a).j(iw3Var);
        } else {
            pl.v1(iw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            jw3 jw3Var = this.d;
            if (jw3Var == null || jw3Var.getVisibility() != 0 || this.N) {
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
                ofFloat.addListener(new ei2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            jw3 jw3Var2 = this.d;
            if (jw3Var2 != null) {
                jw3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        jw3 jw3Var = this.d;
        return jw3Var != null && jw3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        rt7.e().n(this, rt7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        jw3 jw3Var = this.d;
        if (jw3Var != null) {
            jw3Var.z();
        }
        bua buaVar = this.f;
        if (buaVar != null) {
            buaVar.r.remove(this);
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
                bua buaVar = this.f;
                if (buaVar != null) {
                    buaVar.requestLayout();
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
        jw3 jw3Var = this.d;
        if (jw3Var != null) {
            jw3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        iw3 iw3Var = this.a;
        iw3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = pl.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            iw3Var.setPadding(ag6.a0 ? pl.M(40.0f) : 0, 0, ag6.a0 ? 0 : pl.M(40.0f), M);
        } else {
            iw3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(ow3 ow3Var) {
        this.Q = ow3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(bua buaVar) {
        bua buaVar2 = this.f;
        if (buaVar2 != null) {
            buaVar2.r.remove(this);
        }
        this.f = buaVar;
        buaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        iw3 iw3Var = this.a;
        int inputType = iw3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (iw3Var.getInputType() != i) {
            iw3Var.setInputType(i);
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
            iw3 iw3Var = this.a;
            iw3Var.requestFocus();
            ow3 ow3Var = this.Q;
            if (ow3Var != null) {
                ((w22) ((ghd) ow3Var).a).v(iw3Var);
            } else {
                pl.G3(iw3Var);
            }
            if (pl.D || this.w || pl.E || pl.Q1()) {
                return;
            }
            this.N = true;
            x();
            hw3 hw3Var = this.P;
            pl.r(hw3Var);
            pl.f3(hw3Var, 100L);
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
        iw3 iw3Var = this.a;
        iw3Var.requestFocus();
        ow3 ow3Var = this.Q;
        if (ow3Var != null) {
            ((w22) ((ghd) ow3Var).a).v(iw3Var);
        } else {
            pl.G3(iw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        ow3 ow3Var2 = this.Q;
        hw3 hw3Var = this.P;
        if (ow3Var2 == null) {
            if (pl.D || this.w || pl.E || pl.Q1()) {
                return;
            }
            this.N = true;
            pl.r(hw3Var);
            pl.f3(hw3Var, 100L);
            return;
        }
        if (iw3Var.isFocused() && ((w22) ((ghd) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (pl.D || z) {
            return;
        }
        this.N = true;
        bf3 bf3Var = this.W;
        pl.r(bf3Var);
        pl.f3(bf3Var, 1500L);
        if (pl.E || pl.Q1()) {
            return;
        }
        pl.r(hw3Var);
        pl.f3(hw3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(nw3 nw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, jw3 jw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public pw3(Context context, hz0 hz0Var, ua2 ua2Var) {
        this(context, hz0Var, ua2Var, 0, false, null);
    }
}
