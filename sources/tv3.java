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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class tv3 extends FrameLayout implements kr7, vra {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final atb M;
    public boolean N;
    public boolean O;
    public final lv3 P;
    public sv3 Q;
    public kv3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final ie3 W;
    public final mv3 a;
    public boolean a0;
    public final p41 b;
    public boolean b0;
    public final sf9 c;
    public int c0;
    public nv3 d;
    public boolean e;
    public wra f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public tv3(Context context, wra wraVar, e eVar, int i, boolean z, atb atbVar) {
        super(context);
        this.F = true;
        this.P = new lv3(this, (byte) 0);
        this.W = new ie3(this, (byte) 22);
        this.c0 = 2;
        this.J = z;
        this.M = atbVar;
        this.L = i;
        this.h = eVar;
        this.f = wraVar;
        wraVar.r.add(this);
        mv3 mv3Var = new mv3(this, context, atbVar, i);
        this.a = mv3Var;
        mv3Var.setImeOptions(TLObject.FLAG_28);
        mv3Var.setInputType(mv3Var.getInputType() | TLObject.FLAG_14);
        mv3Var.setFocusable(mv3Var.isEnabled());
        mv3Var.setCursorSize(gl.M(20.0f));
        mv3Var.setCursorWidth(1.5f);
        int i2 = etb.G6;
        cub.l(mv3Var, 30, i2, atbVar);
        if (i == 0) {
            mv3Var.setTextSize(1, 18.0f);
            mv3Var.setMaxLines(4);
            mv3Var.setGravity((ue6.a0 ? 5 : 3) | 16);
            mv3Var.setBackground(null);
            cub.F(mv3Var, etb.k6, etb.l6, etb.p7, atbVar);
            cub.D(mv3Var, etb.H6, atbVar);
            cub.X(mv3Var, i2, atbVar);
            cub.l(mv3Var, 36, etb.mg, atbVar);
            mv3Var.setPadding(ue6.a0 ? gl.M(40.0f) : 0, 0, ue6.a0 ? 0 : gl.M(40.0f), gl.M(11.0f));
            boolean z2 = ue6.a0;
            addView(mv3Var, vxe.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            mv3Var.setTextSize(1, 16.0f);
            mv3Var.setMaxLines(8);
            mv3Var.setGravity(19);
            mv3Var.setAllowTextEntitiesIntersection(true);
            mv3Var.setHintTextColor(-1929379841);
            mv3Var.setTextColor(-1);
            mv3Var.setCursorColor(-1);
            mv3Var.setBackground(null);
            mv3Var.setClipToPadding(false);
            mv3Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            mv3Var.setHandlesColor(-1);
            mv3Var.setHighlightColor(822083583);
            mv3Var.setLinkTextColor(-12147733);
            mv3Var.E = -1;
            mv3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(mv3Var, vxe.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            mv3Var.setTextSize(1, 18.0f);
            mv3Var.setMaxLines(4);
            mv3Var.setGravity(19);
            cub.D(mv3Var, etb.t5, atbVar);
            cub.X(mv3Var, etb.j5, atbVar);
            mv3Var.setBackground(null);
            mv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
            addView(mv3Var, vxe.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            mv3Var.setTextSize(1, 18.0f);
            mv3Var.setMaxLines(4);
            mv3Var.setGravity(19);
            cub.D(mv3Var, etb.t5, atbVar);
            cub.X(mv3Var, etb.j5, atbVar);
            mv3Var.setBackground(null);
            mv3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
            addView(mv3Var, vxe.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        p41 p41Var = new p41(this, context);
        this.b = p41Var;
        p41Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        sf9 sf9Var = new sf9(context);
        this.c = sf9Var;
        p41Var.setImageDrawable(sf9Var);
        if (i == 0) {
            cub.x(this, sf9Var, etb.Oe, atbVar, PorterDuff.Mode.MULTIPLY);
            sf9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(p41Var, vxe.d(48, 48.0f, (ue6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            sf9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            sf9Var.a(R.drawable.input_smile, false);
            addView(p41Var, vxe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            cub.x(this, sf9Var, etb.Oe, atbVar, PorterDuff.Mode.MULTIPLY);
            sf9Var.a(R.drawable.input_smile, false);
            addView(p41Var, vxe.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            cub.x(this, sf9Var, etb.f7, atbVar, PorterDuff.Mode.MULTIPLY);
            sf9Var.a(R.drawable.input_smile, false);
            addView(p41Var, vxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            cub.x(this, sf9Var, etb.Oe, atbVar, PorterDuff.Mode.MULTIPLY);
            sf9Var.a(R.drawable.input_smile, false);
            addView(p41Var, vxe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, -1);
        ytb M = cub.M(i3);
        p41Var.setBackground(f0);
        cub.j(p41Var, f0, null, M, atbVar);
        p41Var.setOnClickListener(new c0(this, wraVar, atbVar, (byte) 28));
        p41Var.setContentDescription(ue6.M0(2131751153, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [kv3] */
    public final void B(int i) {
        int i2;
        sf9 sf9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    sf9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    sf9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.Q == null && (gl.D || gl.E)) {
                    this.d.setVisibility(8);
                    this.V = 0.0f;
                }
            }
            wra wraVar = this.f;
            if (wraVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                wraVar.requestLayout();
                y();
                return;
            }
            return;
        }
        nv3 nv3Var = this.d;
        if (nv3Var != null) {
            nv3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        nv3 nv3Var2 = this.d;
        sv3 sv3Var = this.Q;
        if (sv3Var != null) {
            i2 = ((sed) sv3Var).I0(this.y);
        } else {
            if (this.r <= 0) {
                if (gl.P1()) {
                    this.r = gl.M(150.0f);
                } else {
                    this.r = fg7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (gl.P1()) {
                    i3 = gl.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? gl.n : 0);
            if (this.y) {
                i2 = Math.min(gl.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nv3Var2.getLayoutParams();
        layoutParams.height = i2;
        nv3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: kv3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    tv3 tv3Var = tv3.this;
                    kv3 kv3Var = tv3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (kv3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = tv3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!tv3Var.e) {
                            tv3Var.d();
                            return true;
                        }
                        nv3 nv3Var3 = tv3Var.d;
                        if (nv3Var3 == null || !nv3Var3.isLaidOut() || tv3Var.d.getHeight() <= 0) {
                            int i4 = tv3Var.T + 1;
                            tv3Var.T = i4;
                        }
                        tv3Var.d();
                        tv3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!gl.E && !gl.P1())) {
            d();
            l();
        }
        wra wraVar2 = this.f;
        if (wraVar2 != null) {
            this.x = i2;
            wraVar2.requestLayout();
            sf9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        sv3 sv3Var2 = this.Q;
        nv3 nv3Var3 = this.d;
        if (sv3Var2 != null) {
            nv3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            nv3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // vra
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > gl.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !gl.E && !gl.P1())) {
            if (z) {
                this.s = i;
                fg7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                fg7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            sv3 sv3Var = this.Q;
            if (sv3Var != null) {
                i2 = ((sed) sv3Var).I0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? gl.n : 0);
                if (this.y) {
                    i2 = Math.min(gl.M(200.0f) + i2, gl.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : gl.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                wra wraVar = this.f;
                if (wraVar != null) {
                    this.x = layoutParams.height;
                    wraVar.requestLayout();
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
        mv3 mv3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (mv3Var.isFocused() && i > 0) {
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
        boolean z5 = mv3Var.isFocused() && i > 0;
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
            gl.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof oa5;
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            nv3 nv3Var = this.d;
            if (nv3Var != null) {
                nv3Var.Q.l1();
            }
            mv3 mv3Var = this.a;
            if (mv3Var != null) {
                int currentTextColor = mv3Var.getCurrentTextColor();
                mv3Var.setTextColor(-1);
                mv3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        gl.r(this.W);
        gl.r(this.P);
    }

    public void g() {
        nv3 nv3Var = this.d;
        if (nv3Var != null && nv3Var.d1 != dgc.t0) {
            this.f.removeView(nv3Var);
            nv3Var = null;
            this.d = null;
        }
        if (nv3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        nv3 nv3Var2 = new nv3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = nv3Var2;
        nv3Var2.c = this.c0;
        nv3Var2.V0 = this.U;
        nv3Var2.setVisibility(8);
        this.V = 0.0f;
        if (gl.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new qv3(this));
        this.f.addView(this.d);
    }

    public fv3 getEditText() {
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

    public w34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        sv3 sv3Var = this.Q;
        if (sv3Var != null) {
            return ((sed) sv3Var).I0(this.y);
        }
        Point point = gl.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? gl.n : 0);
        return this.y ? Math.min(gl.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return vl.f();
    }

    public final void k() {
        nv3 nv3Var;
        if (!this.e && (nv3Var = this.d) != null && nv3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            nv3 nv3Var2 = this.d;
            if (nv3Var2 != null) {
                nv3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        sv3 sv3Var = this.Q;
        mv3 mv3Var = this.a;
        if (sv3Var != null) {
            ((j22) ((sed) sv3Var).a).j(mv3Var);
        } else {
            gl.u1(mv3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            nv3 nv3Var = this.d;
            if (nv3Var == null || nv3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ox0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new rh2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            nv3 nv3Var2 = this.d;
            if (nv3Var2 != null) {
                nv3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        nv3 nv3Var = this.d;
        return nv3Var != null && nv3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        or7.e().n(this, or7.l4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        nv3 nv3Var = this.d;
        if (nv3Var != null) {
            nv3Var.A();
        }
        wra wraVar = this.f;
        if (wraVar != null) {
            wraVar.r.remove(this);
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
                wra wraVar = this.f;
                if (wraVar != null) {
                    wraVar.requestLayout();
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
        nv3 nv3Var = this.d;
        if (nv3Var != null) {
            nv3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        mv3 mv3Var = this.a;
        mv3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = gl.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            mv3Var.setPadding(ue6.a0 ? gl.M(40.0f) : 0, 0, ue6.a0 ? 0 : gl.M(40.0f), M);
        } else {
            mv3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(sv3 sv3Var) {
        this.Q = sv3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(wra wraVar) {
        wra wraVar2 = this.f;
        if (wraVar2 != null) {
            wraVar2.r.remove(this);
        }
        this.f = wraVar;
        wraVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        mv3 mv3Var = this.a;
        int inputType = mv3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (mv3Var.getInputType() != i) {
            mv3Var.setInputType(i);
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
            mv3 mv3Var = this.a;
            mv3Var.requestFocus();
            sv3 sv3Var = this.Q;
            if (sv3Var != null) {
                ((j22) ((sed) sv3Var).a).w(mv3Var);
            } else {
                gl.F3(mv3Var);
            }
            if (gl.D || this.w || gl.E || gl.P1()) {
                return;
            }
            this.N = true;
            x();
            lv3 lv3Var = this.P;
            gl.r(lv3Var);
            gl.e3(lv3Var, 100L);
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
        B((gl.D || this.F) ? 0 : 2);
        mv3 mv3Var = this.a;
        mv3Var.requestFocus();
        sv3 sv3Var = this.Q;
        if (sv3Var != null) {
            ((j22) ((sed) sv3Var).a).w(mv3Var);
        } else {
            gl.F3(mv3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        sv3 sv3Var2 = this.Q;
        lv3 lv3Var = this.P;
        if (sv3Var2 == null) {
            if (gl.D || this.w || gl.E || gl.P1()) {
                return;
            }
            this.N = true;
            gl.r(lv3Var);
            gl.e3(lv3Var, 100L);
            return;
        }
        if (mv3Var.isFocused() && ((j22) ((sed) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (gl.D || z) {
            return;
        }
        this.N = true;
        ie3 ie3Var = this.W;
        gl.r(ie3Var);
        gl.e3(ie3Var, 1500L);
        if (gl.E || gl.P1()) {
            return;
        }
        gl.r(lv3Var);
        gl.e3(lv3Var, 100L);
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

    public void setDelegate(rv3 rv3Var) {
    }

    public void h(Canvas canvas, nv3 nv3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public tv3(Context context, uy0 uy0Var, ha2 ha2Var) {
        this(context, uy0Var, ha2Var, 0, false, null);
    }
}
