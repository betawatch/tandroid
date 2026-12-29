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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ay3 extends FrameLayout implements ax7, twa {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final ule P;
    public boolean Q;
    public boolean R;
    public final ru3 S;
    public zx3 T;
    public tx3 U;
    public ViewTreeObserver V;
    public int W;
    public final ux3 a;
    public boolean a0;
    public final v51 b;
    public float b0;
    public final xk9 c;
    public final fd3 c0;
    public vx3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public uwa f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public ay3(Context context, uwa uwaVar, e eVar, int i, boolean z, ule uleVar) {
        super(context);
        this.I = true;
        this.S = new ru3(this, (byte) 2);
        this.c0 = new fd3((Object) this, (byte) 25);
        this.f0 = 2;
        this.M = z;
        this.P = uleVar;
        this.O = i;
        this.h = eVar;
        this.f = uwaVar;
        uwaVar.r.add(this);
        ux3 ux3Var = new ux3(this, context, uleVar, i);
        this.a = ux3Var;
        ux3Var.setImeOptions(TLObject.FLAG_28);
        ux3Var.setInputType(ux3Var.getInputType() | TLObject.FLAG_14);
        ux3Var.setFocusable(ux3Var.isEnabled());
        ux3Var.setCursorSize(nm.M(20.0f));
        ux3Var.setCursorWidth(1.5f);
        int i2 = yle.A6;
        ane.l(ux3Var, 30, i2, uleVar);
        if (i == 0) {
            ux3Var.setTextSize(1, 18.0f);
            ux3Var.setMaxLines(4);
            ux3Var.setGravity((fj6.a0 ? 5 : 3) | 16);
            ux3Var.setBackground(null);
            ane.F(ux3Var, yle.e6, yle.f6, yle.j7, uleVar);
            ane.D(ux3Var, yle.B6, uleVar);
            ane.X(ux3Var, i2, uleVar);
            ane.l(ux3Var, 36, yle.gg, uleVar);
            ux3Var.setPadding(fj6.a0 ? nm.M(40.0f) : 0, 0, fj6.a0 ? 0 : nm.M(40.0f), nm.M(11.0f));
            boolean z2 = fj6.a0;
            addView(ux3Var, euh.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            ux3Var.setTextSize(1, 16.0f);
            ux3Var.setMaxLines(8);
            ux3Var.setGravity(19);
            ux3Var.setAllowTextEntitiesIntersection(true);
            ux3Var.setHintTextColor(-1929379841);
            ux3Var.setTextColor(-1);
            ux3Var.setCursorColor(-1);
            ux3Var.setBackground(null);
            ux3Var.setClipToPadding(false);
            ux3Var.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
            ux3Var.setHandlesColor(-1);
            ux3Var.setHighlightColor(822083583);
            ux3Var.setLinkTextColor(-12147733);
            ux3Var.H = -1;
            ux3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(ux3Var, euh.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            ux3Var.setTextSize(1, 18.0f);
            ux3Var.setMaxLines(4);
            ux3Var.setGravity(19);
            ane.D(ux3Var, yle.n5, uleVar);
            ane.X(ux3Var, yle.d5, uleVar);
            ux3Var.setBackground(null);
            ux3Var.setPadding(0, nm.M(11.0f), 0, nm.M(12.0f));
            addView(ux3Var, euh.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            ux3Var.setTextSize(1, 18.0f);
            ux3Var.setMaxLines(4);
            ux3Var.setGravity(19);
            ane.D(ux3Var, yle.n5, uleVar);
            ane.X(ux3Var, yle.d5, uleVar);
            ux3Var.setBackground(null);
            ux3Var.setPadding(0, nm.M(11.0f), 0, nm.M(12.0f));
            addView(ux3Var, euh.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        v51 v51Var = new v51(this, context);
        this.b = v51Var;
        v51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xk9 xk9Var = new xk9(context);
        this.c = xk9Var;
        v51Var.setImageDrawable(xk9Var);
        if (i == 0) {
            ane.x(this, xk9Var, yle.Ie, uleVar, PorterDuff.Mode.MULTIPLY);
            xk9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(v51Var, euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            xk9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            xk9Var.a(R.drawable.input_smile, false);
            addView(v51Var, euh.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            ane.x(this, xk9Var, yle.Ie, uleVar, PorterDuff.Mode.MULTIPLY);
            xk9Var.a(R.drawable.input_smile, false);
            addView(v51Var, euh.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            ane.x(this, xk9Var, yle.Z6, uleVar, PorterDuff.Mode.MULTIPLY);
            xk9Var.a(R.drawable.input_smile, false);
            addView(v51Var, euh.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            ane.x(this, xk9Var, yle.Ie, uleVar, PorterDuff.Mode.MULTIPLY);
            xk9Var.a(R.drawable.input_smile, false);
            addView(v51Var, euh.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M = ane.M(i3);
        v51Var.setBackground(d0);
        ane.j(v51Var, d0, null, M, uleVar);
        v51Var.setOnClickListener(new b0(this, uwaVar, uleVar, (byte) 28));
        v51Var.setContentDescription(fj6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [tx3] */
    public final void B(int i) {
        int i2;
        xk9 xk9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    xk9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    xk9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (nm.D || nm.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            uwa uwaVar = this.f;
            if (uwaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                uwaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        vx3 vx3Var = this.d;
        if (vx3Var != null) {
            vx3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        vx3 vx3Var2 = this.d;
        zx3 zx3Var = this.T;
        if (zx3Var != null) {
            i2 = ((kq6) zx3Var).q(this.y);
        } else {
            if (this.r <= 0) {
                if (nm.S1()) {
                    this.r = nm.M(150.0f);
                } else {
                    this.r = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (nm.S1()) {
                    i3 = nm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? nm.n : 0);
            if (this.y) {
                i2 = Math.min(nm.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vx3Var2.getLayoutParams();
        layoutParams.height = i2;
        vx3Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: tx3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    ay3 ay3Var = ay3.this;
                    tx3 tx3Var = ay3Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (tx3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = ay3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!ay3Var.e) {
                            ay3Var.d();
                            return true;
                        }
                        vx3 vx3Var3 = ay3Var.d;
                        if (vx3Var3 == null || !vx3Var3.isLaidOut() || ay3Var.d.getHeight() <= 0) {
                            int i4 = ay3Var.W + 1;
                            ay3Var.W = i4;
                        }
                        ay3Var.d();
                        ay3Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!nm.E && !nm.S1())) {
            d();
            l();
        }
        uwa uwaVar2 = this.f;
        if (uwaVar2 != null) {
            this.x = i2;
            uwaVar2.requestLayout();
            xk9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        zx3 zx3Var2 = this.T;
        vx3 vx3Var3 = this.d;
        if (zx3Var2 != null) {
            vx3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            vx3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // twa
    public final void R(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > nm.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !nm.E && !nm.S1())) {
            if (z) {
                this.s = i;
                mk7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                mk7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            zx3 zx3Var = this.T;
            if (zx3Var != null) {
                i2 = ((kq6) zx3Var).q(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? nm.n : 0);
                if (this.y) {
                    i2 = Math.min(nm.M(200.0f) + i2, nm.q.y);
                }
            }
            int i4 = this.T != null ? -1 : nm.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                uwa uwaVar = this.f;
                if (uwaVar != null) {
                    this.x = layoutParams.height;
                    uwaVar.requestLayout();
                    y();
                    if (this.e0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.e0 = this.y;
        if (this.T != null) {
            y();
            return;
        }
        int i5 = this.K;
        ux3 ux3Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (ux3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.K = i;
        this.L = z;
        boolean z4 = this.w;
        boolean z5 = ux3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.Q) {
            this.Q = false;
            nm.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof ef5;
    }

    public final void d() {
        if (this.U != null) {
            ViewTreeObserver viewTreeObserver = this.V;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.V.removeOnPreDrawListener(this.U);
            }
            this.U = null;
            this.V = null;
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            vx3 vx3Var = this.d;
            if (vx3Var != null) {
                vx3Var.T.n1();
            }
            ux3 ux3Var = this.a;
            if (ux3Var != null) {
                int currentTextColor = ux3Var.getCurrentTextColor();
                ux3Var.setTextColor(-1);
                ux3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        nm.r(this.c0);
        nm.r(this.S);
    }

    public void g() {
        vx3 vx3Var = this.d;
        if (vx3Var != null && vx3Var.g1 != t9f.w0) {
            this.f.removeView(vx3Var);
            vx3Var = null;
            this.d = null;
        }
        if (vx3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        vx3 vx3Var2 = new vx3(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = vx3Var2;
        vx3Var2.c = this.f0;
        vx3Var2.Y0 = this.a0;
        vx3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (nm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new xx3(this));
        this.f.addView(this.d);
    }

    public ox3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.b0;
    }

    public u54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        zx3 zx3Var = this.T;
        if (zx3Var != null) {
            return ((kq6) zx3Var).q(this.y);
        }
        Point point = nm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? nm.n : 0);
        return this.y ? Math.min(nm.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return cn.f();
    }

    public final void k() {
        vx3 vx3Var;
        if (!this.e && (vx3Var = this.d) != null && vx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            vx3 vx3Var2 = this.d;
            if (vx3Var2 != null) {
                vx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        zx3 zx3Var = this.T;
        ux3 ux3Var = this.a;
        if (zx3Var != null) {
            ((w22) ((kq6) zx3Var).b).j(ux3Var);
        } else {
            nm.x1(ux3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            vx3 vx3Var = this.d;
            if (vx3Var == null || vx3Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ty0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new dh2((Object) this, (byte) 18));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            vx3 vx3Var2 = this.d;
            if (vx3Var2 != null) {
                vx3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        vx3 vx3Var = this.d;
        return vx3Var != null && vx3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ex7.e().n(this, ex7.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        vx3 vx3Var = this.d;
        if (vx3Var != null) {
            vx3Var.z();
        }
        uwa uwaVar = this.f;
        if (uwaVar != null) {
            uwaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        if (this.T != null) {
            boolean z3 = this.w;
            boolean z4 = this.a.isFocused() && z;
            this.w = z4;
            if (z4 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z2 = this.w) && z2 != z3 && !this.e) {
                this.x = 0;
                uwa uwaVar = this.f;
                if (uwaVar != null) {
                    uwaVar.requestLayout();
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
        this.f0 = i;
        vx3 vx3Var = this.d;
        if (vx3Var != null) {
            vx3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        ux3 ux3Var = this.a;
        ux3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = nm.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            ux3Var.setPadding(fj6.a0 ? nm.M(40.0f) : 0, 0, fj6.a0 ? 0 : nm.M(40.0f), M);
        } else {
            ux3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(zx3 zx3Var) {
        this.T = zx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(uwa uwaVar) {
        uwa uwaVar2 = this.f;
        if (uwaVar2 != null) {
            uwaVar2.r.remove(this);
        }
        this.f = uwaVar;
        uwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        ux3 ux3Var = this.a;
        int inputType = ux3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (ux3Var.getInputType() != i) {
            ux3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.I = true;
        l();
    }

    public final void v() {
        this.I = false;
        if (this.J) {
            this.J = false;
            ux3 ux3Var = this.a;
            ux3Var.requestFocus();
            zx3 zx3Var = this.T;
            if (zx3Var != null) {
                ((w22) ((kq6) zx3Var).b).v(ux3Var);
            } else {
                nm.J3(ux3Var);
            }
            if (nm.D || this.w || nm.E || nm.S1()) {
                return;
            }
            this.Q = true;
            x();
            ru3 ru3Var = this.S;
            nm.r(ru3Var);
            nm.i3(ru3Var, 100L);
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
        B((nm.D || this.I) ? 0 : 2);
        ux3 ux3Var = this.a;
        ux3Var.requestFocus();
        zx3 zx3Var = this.T;
        if (zx3Var != null) {
            ((w22) ((kq6) zx3Var).b).v(ux3Var);
        } else {
            nm.J3(ux3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        zx3 zx3Var2 = this.T;
        ru3 ru3Var = this.S;
        if (zx3Var2 == null) {
            if (nm.D || this.w || nm.E || nm.S1()) {
                return;
            }
            this.Q = true;
            nm.r(ru3Var);
            nm.i3(ru3Var, 100L);
            return;
        }
        if (ux3Var.isFocused() && ((w22) ((kq6) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (nm.D || z) {
            return;
        }
        this.Q = true;
        fd3 fd3Var = this.c0;
        nm.r(fd3Var);
        nm.i3(fd3Var, 1500L);
        if (nm.E || nm.S1()) {
            return;
        }
        nm.r(ru3Var);
        nm.i3(ru3Var, 100L);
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

    public void setDelegate(yx3 yx3Var) {
    }

    public void h(Canvas canvas, vx3 vx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public ay3(Context context, zz0 zz0Var, bb2 bb2Var) {
        this(context, zz0Var, bb2Var, 0, false, null);
    }
}
