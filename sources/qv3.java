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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class qv3 extends FrameLayout implements kp7, qpa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public hb L;
    public final int M;
    public final wqb N;
    public boolean O;
    public boolean P;
    public final p1 Q;
    public boolean R;
    public float S;
    public boolean T;
    public boolean U;
    public int V;
    public final lv3 a;
    public final d51 b;
    public final qd9 c;
    public mv3 d;
    public boolean e;
    public rpa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public qv3(Context context, rpa rpaVar, e eVar, int i, boolean z, wqb wqbVar) {
        super(context);
        this.F = true;
        this.Q = new p1(this, (byte) 28);
        this.V = 2;
        this.J = z;
        this.N = wqbVar;
        this.M = i;
        this.h = eVar;
        this.f = rpaVar;
        rpaVar.r.add(this);
        lv3 lv3Var = new lv3(this, context, wqbVar, i);
        this.a = lv3Var;
        lv3Var.setImeOptions(TLObject.FLAG_28);
        lv3Var.setInputType(lv3Var.getInputType() | TLObject.FLAG_14);
        lv3Var.setFocusable(lv3Var.isEnabled());
        lv3Var.setCursorSize(hm.L(20.0f));
        lv3Var.setCursorWidth(1.5f);
        int i2 = brb.G6;
        asb.l(lv3Var, 30, i2, wqbVar);
        if (i == 0) {
            lv3Var.setTextSize(1, 18.0f);
            lv3Var.setMaxLines(4);
            lv3Var.setGravity((nd6.a0 ? 5 : 3) | 16);
            lv3Var.setBackground(null);
            asb.F(lv3Var, brb.k6, brb.l6, brb.p7, wqbVar);
            asb.D(lv3Var, brb.H6, wqbVar);
            asb.X(lv3Var, i2, wqbVar);
            asb.l(lv3Var, 36, brb.mg, wqbVar);
            lv3Var.setPadding(nd6.a0 ? hm.L(40.0f) : 0, 0, nd6.a0 ? 0 : hm.L(40.0f), hm.L(11.0f));
            boolean z2 = nd6.a0;
            addView(lv3Var, dve.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            lv3Var.setTextSize(1, 16.0f);
            lv3Var.setMaxLines(8);
            lv3Var.setGravity(19);
            lv3Var.setAllowTextEntitiesIntersection(true);
            lv3Var.setHintTextColor(-1929379841);
            lv3Var.setTextColor(-1);
            lv3Var.setCursorColor(-1);
            lv3Var.setBackground(null);
            lv3Var.setClipToPadding(false);
            lv3Var.setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
            lv3Var.setHandlesColor(-1);
            lv3Var.setHighlightColor(822083583);
            lv3Var.setLinkTextColor(-12147733);
            lv3Var.E = -1;
            lv3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(lv3Var, dve.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            lv3Var.setTextSize(1, 18.0f);
            lv3Var.setMaxLines(4);
            lv3Var.setGravity(19);
            asb.D(lv3Var, brb.t5, wqbVar);
            asb.X(lv3Var, brb.j5, wqbVar);
            lv3Var.setBackground(null);
            lv3Var.setPadding(0, hm.L(11.0f), 0, hm.L(12.0f));
            addView(lv3Var, dve.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            lv3Var.setTextSize(1, 18.0f);
            lv3Var.setMaxLines(4);
            lv3Var.setGravity(19);
            asb.D(lv3Var, brb.t5, wqbVar);
            asb.X(lv3Var, brb.j5, wqbVar);
            lv3Var.setBackground(null);
            lv3Var.setPadding(0, hm.L(11.0f), 0, hm.L(12.0f));
            addView(lv3Var, dve.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        d51 d51Var = new d51(this, context);
        this.b = d51Var;
        d51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        qd9 qd9Var = new qd9(context);
        this.c = qd9Var;
        d51Var.setImageDrawable(qd9Var);
        if (i == 0) {
            asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
            qd9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(d51Var, dve.d(48, 48.0f, (nd6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            qd9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            qd9Var.a(R.drawable.input_smile, false);
            addView(d51Var, dve.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
            qd9Var.a(R.drawable.input_smile, false);
            addView(d51Var, dve.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            asb.x(this, qd9Var, brb.f7, wqbVar, PorterDuff.Mode.MULTIPLY);
            qd9Var.a(R.drawable.input_smile, false);
            addView(d51Var, dve.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            asb.x(this, qd9Var, brb.Oe, wqbVar, PorterDuff.Mode.MULTIPLY);
            qd9Var.a(R.drawable.input_smile, false);
            addView(d51Var, dve.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M = asb.M(i3);
        d51Var.setBackground(f0);
        asb.j(d51Var, f0, null, M, wqbVar);
        d51Var.setOnClickListener(new c0(this, rpaVar, wqbVar, (byte) 28));
        d51Var.setContentDescription(nd6.M0(2131751129, null));
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        boolean z2;
        int i2;
        if (i > hm.L(50.0f) && ((this.w || (i2 = this.M) == 2 || i2 == 3) && !hm.E && !hm.O1())) {
            if (z) {
                this.s = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ye7.e1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            int i3 = (z ? this.s : this.r) + (this.K ? hm.n : 0);
            if (this.y) {
                i3 = Math.min(hm.L(200.0f) + i3, hm.q.y);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = hm.q.x;
            if (i4 != i5 || layoutParams.height != i3) {
                layoutParams.width = i5;
                layoutParams.height = i3;
                this.d.setLayoutParams(layoutParams);
                rpa rpaVar = this.f;
                if (rpaVar != null) {
                    this.x = layoutParams.height;
                    rpaVar.requestLayout();
                    this.f.getHeight();
                    if (this.U != this.y) {
                        p();
                    }
                }
            }
        }
        this.U = this.y;
        int i6 = this.H;
        lv3 lv3Var = this.a;
        if (i6 == i && this.I == z) {
            if (b()) {
                if (lv3Var.isFocused() && i > 0) {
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
        boolean z5 = lv3Var.isFocused() && i > 0;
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
            hm.r(this.Q);
        }
        this.f.getHeight();
    }

    public boolean a() {
        int i = this.M;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof i95;
    }

    public final void d() {
        hm.t1(this.a);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            mv3 mv3Var = this.d;
            if (mv3Var != null) {
                mv3Var.Q.j1();
            }
            lv3 lv3Var = this.a;
            if (lv3Var != null) {
                int currentTextColor = lv3Var.getCurrentTextColor();
                lv3Var.setTextColor(-1);
                lv3Var.setTextColor(currentTextColor);
            }
        }
    }

    public void f() {
        mv3 mv3Var = this.d;
        if (mv3Var != null && mv3Var.d1 != aec.t0) {
            this.f.removeView(mv3Var);
            mv3Var = null;
            this.d = null;
        }
        if (mv3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.M;
        mv3 mv3Var2 = new mv3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.N, this.T);
        this.d = mv3Var2;
        mv3Var2.c = this.V;
        mv3Var2.V0 = this.R;
        mv3Var2.setVisibility(8);
        this.S = 0.0f;
        if (hm.O1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new ov3(this));
        this.f.addView(this.d);
    }

    public gv3 getEditText() {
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

    public t34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        Point point = hm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? hm.n : 0);
        return this.y ? Math.min(hm.L(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int h() {
        return wm.f();
    }

    public final void j() {
        mv3 mv3Var;
        if (!this.e && (mv3Var = this.d) != null && mv3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.S = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            mv3 mv3Var2 = this.d;
            if (mv3Var2 != null) {
                mv3Var2.r(false);
            }
            y();
        }
    }

    public final void k(boolean z) {
        if (this.e) {
            x(0);
        }
        if (z) {
            mv3 mv3Var = this.d;
            if (mv3Var == null || mv3Var.getVisibility() != 0 || this.O) {
                j();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.S = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new cy0(this, measuredHeight, (byte) 1));
                this.P = true;
                ofFloat.addListener(new wh2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            mv3 mv3Var2 = this.d;
            if (mv3Var2 != null) {
                mv3Var2.r(false);
            }
            y();
        }
    }

    public final boolean l(View view) {
        return view == this.d;
    }

    public final boolean m() {
        mv3 mv3Var = this.d;
        return mv3Var != null && mv3Var.getVisibility() == 0;
    }

    public final int n() {
        return this.a.length();
    }

    public final void o() {
        this.E = true;
        mv3 mv3Var = this.d;
        if (mv3Var != null) {
            mv3Var.z();
        }
        rpa rpaVar = this.f;
        if (rpaVar != null) {
            rpaVar.r.remove(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    public final void r() {
        this.F = true;
        d();
    }

    public final void s() {
        this.F = false;
        if (this.G) {
            this.G = false;
            lv3 lv3Var = this.a;
            lv3Var.requestFocus();
            hm.E3(lv3Var);
            if (hm.D || this.w || hm.E || hm.O1()) {
                return;
            }
            this.O = true;
            u();
            p1 p1Var = this.Q;
            hm.r(p1Var);
            hm.d3(p1Var, 100L);
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.L = hbVar;
    }

    public void setEmojiViewCacheType(int i) {
        this.V = i;
        mv3 mv3Var = this.d;
        if (mv3Var != null) {
            mv3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        lv3 lv3Var = this.a;
        lv3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int L = hm.L(this.M == 0 ? 11.0f : 8.0f);
        if (z) {
            lv3Var.setPadding(nd6.a0 ? hm.L(40.0f) : 0, 0, nd6.a0 ? 0 : hm.L(40.0f), L);
        } else {
            lv3Var.setPadding(0, 0, 0, L);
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

    public void setSizeNotifierLayout(rpa rpaVar) {
        rpa rpaVar2 = this.f;
        if (rpaVar2 != null) {
            rpaVar2.r.remove(this);
        }
        this.f = rpaVar;
        rpaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        lv3 lv3Var = this.a;
        int inputType = lv3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (lv3Var.getInputType() != i) {
            lv3Var.setInputType(i);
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
        x((hm.D || this.F) ? 0 : 2);
        lv3 lv3Var = this.a;
        lv3Var.requestFocus();
        hm.E3(lv3Var);
        if (this.F) {
            this.G = true;
            return;
        }
        if (hm.D || this.w || hm.E || hm.O1()) {
            return;
        }
        this.O = true;
        p1 p1Var = this.Q;
        hm.r(p1Var);
        hm.d3(p1Var, 100L);
    }

    public final void w(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void x(int i) {
        qd9 qd9Var = this.c;
        if (i != 1) {
            if (this.b != null) {
                if (this.M == 0) {
                    qd9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    qd9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                p();
                if (hm.D || hm.E) {
                    this.d.setVisibility(8);
                    this.S = 0.0f;
                }
            }
            rpa rpaVar = this.f;
            if (rpaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.S = 0.0f;
                }
                rpaVar.requestLayout();
                this.f.getHeight();
                return;
            }
            return;
        }
        mv3 mv3Var = this.d;
        if (mv3Var != null) {
            mv3Var.getVisibility();
        }
        f();
        this.d.setVisibility(0);
        this.e = true;
        this.S = 1.0f;
        mv3 mv3Var2 = this.d;
        if (this.r <= 0) {
            if (hm.O1()) {
                this.r = hm.L(150.0f);
            } else {
                this.r = ye7.e1().getInt("kbd_height", hm.L(200.0f));
            }
        }
        int i2 = this.s;
        if (i2 <= 0) {
            if (hm.O1()) {
                i2 = hm.L(150.0f);
                this.s = i2;
            } else {
                i2 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                this.s = i2;
            }
        }
        Point point = hm.q;
        if (point.x <= point.y) {
            i2 = this.r;
        }
        int i3 = i2 + (this.K ? hm.n : 0);
        if (this.y) {
            i3 = Math.min(hm.L(200.0f) + i3, point.y);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mv3Var2.getLayoutParams();
        layoutParams.height = i3;
        mv3Var2.setLayoutParams(layoutParams);
        if (!hm.E && !hm.O1()) {
            hm.t1(this.a);
        }
        rpa rpaVar2 = this.f;
        if (rpaVar2 != null) {
            this.x = i3;
            rpaVar2.requestLayout();
            qd9Var.a(R.drawable.input_keyboard, true);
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

    public void setDelegate(pv3 pv3Var) {
    }

    public void g(Canvas canvas, mv3 mv3Var) {
    }

    public void i(ActionMode actionMode, Menu menu) {
    }

    public void q(int i, int i2) {
    }

    public qv3(Context context, iz0 iz0Var, ja2 ja2Var) {
        this(context, iz0Var, ja2Var, 0, false, null);
    }
}
