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
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class su3 extends FrameLayout implements ap7, ipa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public gb L;
    public final int M;
    public final kqb N;
    public boolean O;
    public boolean P;
    public final p1 Q;
    public boolean R;
    public float S;
    public boolean T;
    public boolean U;
    public int V;
    public final mu3 a;
    public final e41 b;
    public final gd9 c;
    public nu3 d;
    public boolean e;
    public jpa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public su3(Context context, jpa jpaVar, e eVar, int i, boolean z, kqb kqbVar) {
        super(context);
        this.F = true;
        this.Q = new p1(this, (byte) 28);
        this.V = 2;
        this.J = z;
        this.N = kqbVar;
        this.M = i;
        this.h = eVar;
        this.f = jpaVar;
        jpaVar.r.add(this);
        mu3 mu3Var = new mu3(this, context, kqbVar, i);
        this.a = mu3Var;
        mu3Var.setImeOptions(TLObject.FLAG_28);
        mu3Var.setInputType(mu3Var.getInputType() | TLObject.FLAG_14);
        mu3Var.setFocusable(mu3Var.isEnabled());
        mu3Var.setCursorSize(gl.M(20.0f));
        mu3Var.setCursorWidth(1.5f);
        int i2 = pqb.G6;
        nrb.l(mu3Var, 30, i2, kqbVar);
        if (i == 0) {
            mu3Var.setTextSize(1, 18.0f);
            mu3Var.setMaxLines(4);
            mu3Var.setGravity((sc6.a0 ? 5 : 3) | 16);
            mu3Var.setBackground(null);
            nrb.F(mu3Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
            nrb.D(mu3Var, pqb.H6, kqbVar);
            nrb.X(mu3Var, i2, kqbVar);
            nrb.l(mu3Var, 36, pqb.mg, kqbVar);
            mu3Var.setPadding(sc6.a0 ? gl.M(40.0f) : 0, 0, sc6.a0 ? 0 : gl.M(40.0f), gl.M(11.0f));
            boolean z2 = sc6.a0;
            addView(mu3Var, que.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            mu3Var.setTextSize(1, 16.0f);
            mu3Var.setMaxLines(8);
            mu3Var.setGravity(19);
            mu3Var.setAllowTextEntitiesIntersection(true);
            mu3Var.setHintTextColor(-1929379841);
            mu3Var.setTextColor(-1);
            mu3Var.setCursorColor(-1);
            mu3Var.setBackground(null);
            mu3Var.setClipToPadding(false);
            mu3Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
            mu3Var.setHandlesColor(-1);
            mu3Var.setHighlightColor(822083583);
            mu3Var.setLinkTextColor(-12147733);
            mu3Var.E = -1;
            mu3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(mu3Var, que.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            mu3Var.setTextSize(1, 18.0f);
            mu3Var.setMaxLines(4);
            mu3Var.setGravity(19);
            nrb.D(mu3Var, pqb.t5, kqbVar);
            nrb.X(mu3Var, pqb.j5, kqbVar);
            mu3Var.setBackground(null);
            mu3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
            addView(mu3Var, que.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            mu3Var.setTextSize(1, 18.0f);
            mu3Var.setMaxLines(4);
            mu3Var.setGravity(19);
            nrb.D(mu3Var, pqb.t5, kqbVar);
            nrb.X(mu3Var, pqb.j5, kqbVar);
            mu3Var.setBackground(null);
            mu3Var.setPadding(0, gl.M(11.0f), 0, gl.M(12.0f));
            addView(mu3Var, que.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        e41 e41Var = new e41(this, context);
        this.b = e41Var;
        e41Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        gd9 gd9Var = new gd9(context);
        this.c = gd9Var;
        e41Var.setImageDrawable(gd9Var);
        if (i == 0) {
            nrb.x(this, gd9Var, pqb.Oe, kqbVar, PorterDuff.Mode.MULTIPLY);
            gd9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(e41Var, que.d(48, 48.0f, (sc6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            gd9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            gd9Var.a(R.drawable.input_smile, false);
            addView(e41Var, que.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            nrb.x(this, gd9Var, pqb.Oe, kqbVar, PorterDuff.Mode.MULTIPLY);
            gd9Var.a(R.drawable.input_smile, false);
            addView(e41Var, que.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            nrb.x(this, gd9Var, pqb.f7, kqbVar, PorterDuff.Mode.MULTIPLY);
            gd9Var.a(R.drawable.input_smile, false);
            addView(e41Var, que.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            nrb.x(this, gd9Var, pqb.Oe, kqbVar, PorterDuff.Mode.MULTIPLY);
            gd9Var.a(R.drawable.input_smile, false);
            addView(e41Var, que.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M = nrb.M(i3);
        e41Var.setBackground(f0);
        nrb.j(e41Var, f0, null, M, kqbVar);
        e41Var.setOnClickListener(new c0(this, jpaVar, kqbVar, (byte) 28));
        e41Var.setContentDescription(sc6.M0(2131751153, null));
    }

    @Override // ipa
    public final void K(int i, boolean z) {
        boolean z2;
        int i2;
        if (i > gl.M(50.0f) && ((this.w || (i2 = this.M) == 2 || i2 == 3) && !gl.E && !gl.P1())) {
            if (z) {
                this.s = i;
                ce7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ce7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            int i3 = (z ? this.s : this.r) + (this.K ? gl.n : 0);
            if (this.y) {
                i3 = Math.min(gl.M(200.0f) + i3, gl.q.y);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = gl.q.x;
            if (i4 != i5 || layoutParams.height != i3) {
                layoutParams.width = i5;
                layoutParams.height = i3;
                this.d.setLayoutParams(layoutParams);
                jpa jpaVar = this.f;
                if (jpaVar != null) {
                    this.x = layoutParams.height;
                    jpaVar.requestLayout();
                    this.f.getHeight();
                    if (this.U != this.y) {
                        p();
                    }
                }
            }
        }
        this.U = this.y;
        int i6 = this.H;
        mu3 mu3Var = this.a;
        if (i6 == i && this.I == z) {
            if (b()) {
                if (mu3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            this.f.getHeight();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z4 = this.w;
        boolean z5 = mu3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            x(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.O) {
            this.O = false;
            gl.r(this.Q);
        }
        this.f.getHeight();
    }

    public boolean a() {
        int i = this.M;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof n85;
    }

    public final void d() {
        gl.u1(this.a);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            nu3 nu3Var = this.d;
            if (nu3Var != null) {
                nu3Var.Q.k1();
            }
            mu3 mu3Var = this.a;
            if (mu3Var != null) {
                int currentTextColor = mu3Var.getCurrentTextColor();
                mu3Var.setTextColor(-1);
                mu3Var.setTextColor(currentTextColor);
            }
        }
    }

    public void f() {
        nu3 nu3Var = this.d;
        if (nu3Var != null && nu3Var.d1 != pdc.t0) {
            this.f.removeView(nu3Var);
            nu3Var = null;
            this.d = null;
        }
        if (nu3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.M;
        nu3 nu3Var2 = new nu3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.N, this.T);
        this.d = nu3Var2;
        nu3Var2.c = this.V;
        nu3Var2.V0 = this.R;
        nu3Var2.setVisibility(8);
        this.S = 0.0f;
        if (gl.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new qu3(this));
        this.f.addView(this.d);
    }

    public hu3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.S;
    }

    public x24 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        Point point = gl.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? gl.n : 0);
        return this.y ? Math.min(gl.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int h() {
        return vl.f();
    }

    public final void j() {
        nu3 nu3Var;
        if (!this.e && (nu3Var = this.d) != null && nu3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.S = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            nu3 nu3Var2 = this.d;
            if (nu3Var2 != null) {
                nu3Var2.r(false);
            }
            y();
        }
    }

    public final void k(boolean z) {
        if (this.e) {
            x(0);
        }
        if (z) {
            nu3 nu3Var = this.d;
            if (nu3Var == null || nu3Var.getVisibility() != 0 || this.O) {
                j();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.S = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new dx0(this, measuredHeight, (byte) 1));
                this.P = true;
                ofFloat.addListener(new ln2(this, (byte) 14));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            nu3 nu3Var2 = this.d;
            if (nu3Var2 != null) {
                nu3Var2.r(false);
            }
            y();
        }
    }

    public final boolean l(View view) {
        return view == this.d;
    }

    public final boolean m() {
        nu3 nu3Var = this.d;
        return nu3Var != null && nu3Var.getVisibility() == 0;
    }

    public final int n() {
        return this.a.length();
    }

    public final void o() {
        this.E = true;
        nu3 nu3Var = this.d;
        if (nu3Var != null) {
            nu3Var.A();
        }
        jpa jpaVar = this.f;
        if (jpaVar != null) {
            jpaVar.r.remove(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
    }

    public final void r() {
        this.F = true;
        d();
    }

    public final void s() {
        this.F = false;
        if (this.G) {
            this.G = false;
            mu3 mu3Var = this.a;
            mu3Var.requestFocus();
            gl.F3(mu3Var);
            if (gl.D || this.w || gl.E || gl.P1()) {
                return;
            }
            this.O = true;
            u();
            p1 p1Var = this.Q;
            gl.r(p1Var);
            gl.e3(p1Var, 100L);
        }
    }

    public void setAdjustPanLayoutHelper(gb gbVar) {
        this.L = gbVar;
    }

    public void setEmojiViewCacheType(int i) {
        this.V = i;
        nu3 nu3Var = this.d;
        if (nu3Var != null) {
            nu3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        mu3 mu3Var = this.a;
        mu3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = gl.M(this.M == 0 ? 11.0f : 8.0f);
        if (z) {
            mu3Var.setPadding(sc6.a0 ? gl.M(40.0f) : 0, 0, sc6.a0 ? 0 : gl.M(40.0f), M);
        } else {
            mu3Var.setPadding(0, 0, 0, M);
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

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(jpa jpaVar) {
        jpa jpaVar2 = this.f;
        if (jpaVar2 != null) {
            jpaVar2.r.remove(this);
        }
        this.f = jpaVar;
        jpaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        mu3 mu3Var = this.a;
        int inputType = mu3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (mu3Var.getInputType() != i) {
            mu3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public boolean t(int i) {
        return true;
    }

    public final void v() {
        u();
        x((gl.D || this.F) ? 0 : 2);
        mu3 mu3Var = this.a;
        mu3Var.requestFocus();
        gl.F3(mu3Var);
        if (this.F) {
            this.G = true;
            return;
        }
        if (gl.D || this.w || gl.E || gl.P1()) {
            return;
        }
        this.O = true;
        p1 p1Var = this.Q;
        gl.r(p1Var);
        gl.e3(p1Var, 100L);
    }

    public final void w(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void x(int i) {
        gd9 gd9Var = this.c;
        if (i != 1) {
            if (this.b != null) {
                if (this.M == 0) {
                    gd9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    gd9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                p();
                if (gl.D || gl.E) {
                    this.d.setVisibility(8);
                    this.S = 0.0f;
                }
            }
            jpa jpaVar = this.f;
            if (jpaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.S = 0.0f;
                }
                jpaVar.requestLayout();
                this.f.getHeight();
                return;
            }
            return;
        }
        nu3 nu3Var = this.d;
        if (nu3Var != null) {
            nu3Var.getVisibility();
        }
        f();
        this.d.setVisibility(0);
        this.e = true;
        this.S = 1.0f;
        nu3 nu3Var2 = this.d;
        if (this.r <= 0) {
            if (gl.P1()) {
                this.r = gl.M(150.0f);
            } else {
                this.r = ce7.d1().getInt("kbd_height", gl.M(200.0f));
            }
        }
        int i2 = this.s;
        if (i2 <= 0) {
            if (gl.P1()) {
                i2 = gl.M(150.0f);
                this.s = i2;
            } else {
                i2 = ce7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                this.s = i2;
            }
        }
        Point point = gl.q;
        if (point.x <= point.y) {
            i2 = this.r;
        }
        int i3 = i2 + (this.K ? gl.n : 0);
        if (this.y) {
            i3 = Math.min(gl.M(200.0f) + i3, point.y);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nu3Var2.getLayoutParams();
        layoutParams.height = i3;
        nu3Var2.setLayoutParams(layoutParams);
        if (!gl.E && !gl.P1()) {
            gl.u1(this.a);
        }
        jpa jpaVar2 = this.f;
        if (jpaVar2 != null) {
            this.x = i3;
            jpaVar2.requestLayout();
            gd9Var.a(R.drawable.input_keyboard, true);
            this.f.getHeight();
        }
        p();
        this.d.setAlpha(1.0f);
        this.S = 1.0f;
        c(0.0f);
    }

    public void e() {
    }

    public void p() {
    }

    public void u() {
    }

    public void y() {
    }

    public void c(float f) {
    }

    public void setDelegate(ru3 ru3Var) {
    }

    public void g(Canvas canvas, nu3 nu3Var) {
    }

    public void i(ActionMode actionMode, Menu menu) {
    }

    public void q(int i, int i2) {
    }

    public su3(Context context, jy0 jy0Var, m92 m92Var) {
        this(context, jy0Var, m92Var, 0, false, null);
    }
}
