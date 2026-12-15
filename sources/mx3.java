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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class mx3 extends FrameLayout implements ov7, mwa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final ayb M;
    public boolean N;
    public boolean O;
    public final ex3 P;
    public lx3 Q;
    public dx3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final xf3 W;
    public final fx3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final yj9 c;
    public int c0;
    public gx3 d;
    public boolean e;
    public nwa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public mx3(Context context, nwa nwaVar, e eVar, int i, boolean z, ayb aybVar) {
        super(context);
        this.F = true;
        this.P = new ex3(this, (byte) 0);
        this.W = new xf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = aybVar;
        this.L = i;
        this.h = eVar;
        this.f = nwaVar;
        nwaVar.r.add(this);
        fx3 fx3Var = new fx3(this, context, aybVar, i);
        this.a = fx3Var;
        fx3Var.setImeOptions(TLObject.FLAG_28);
        fx3Var.setInputType(fx3Var.getInputType() | TLObject.FLAG_14);
        fx3Var.setFocusable(fx3Var.isEnabled());
        fx3Var.setCursorSize(bm.M(20.0f));
        fx3Var.setCursorWidth(1.5f);
        int i2 = eyb.A6;
        gzb.l(fx3Var, 30, i2, aybVar);
        if (i == 0) {
            fx3Var.setTextSize(1, 18.0f);
            fx3Var.setMaxLines(4);
            fx3Var.setGravity((ii6.a0 ? 5 : 3) | 16);
            fx3Var.setBackground(null);
            gzb.F(fx3Var, eyb.e6, eyb.f6, eyb.j7, aybVar);
            gzb.D(fx3Var, eyb.B6, aybVar);
            gzb.X(fx3Var, i2, aybVar);
            gzb.l(fx3Var, 36, eyb.gg, aybVar);
            fx3Var.setPadding(ii6.a0 ? bm.M(40.0f) : 0, 0, ii6.a0 ? 0 : bm.M(40.0f), bm.M(11.0f));
            boolean z2 = ii6.a0;
            addView(fx3Var, j3f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            fx3Var.setTextSize(1, 16.0f);
            fx3Var.setMaxLines(8);
            fx3Var.setGravity(19);
            fx3Var.setAllowTextEntitiesIntersection(true);
            fx3Var.setHintTextColor(-1929379841);
            fx3Var.setTextColor(-1);
            fx3Var.setCursorColor(-1);
            fx3Var.setBackground(null);
            fx3Var.setClipToPadding(false);
            fx3Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            fx3Var.setHandlesColor(-1);
            fx3Var.setHighlightColor(822083583);
            fx3Var.setLinkTextColor(-12147733);
            fx3Var.E = -1;
            fx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(fx3Var, j3f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            fx3Var.setTextSize(1, 18.0f);
            fx3Var.setMaxLines(4);
            fx3Var.setGravity(19);
            gzb.D(fx3Var, eyb.n5, aybVar);
            gzb.X(fx3Var, eyb.d5, aybVar);
            fx3Var.setBackground(null);
            fx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(fx3Var, j3f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            fx3Var.setTextSize(1, 18.0f);
            fx3Var.setMaxLines(4);
            fx3Var.setGravity(19);
            gzb.D(fx3Var, eyb.n5, aybVar);
            gzb.X(fx3Var, eyb.d5, aybVar);
            fx3Var.setBackground(null);
            fx3Var.setPadding(0, bm.M(11.0f), 0, bm.M(12.0f));
            addView(fx3Var, j3f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        yj9 yj9Var = new yj9(context);
        this.c = yj9Var;
        m51Var.setImageDrawable(yj9Var);
        if (i == 0) {
            gzb.x(this, yj9Var, eyb.Ie, aybVar, PorterDuff.Mode.MULTIPLY);
            yj9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(m51Var, j3f.d(48, 48.0f, (ii6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            yj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            yj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, j3f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            gzb.x(this, yj9Var, eyb.Ie, aybVar, PorterDuff.Mode.MULTIPLY);
            yj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, j3f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            gzb.x(this, yj9Var, eyb.Z6, aybVar, PorterDuff.Mode.MULTIPLY);
            yj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, j3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            gzb.x(this, yj9Var, eyb.Ie, aybVar, PorterDuff.Mode.MULTIPLY);
            yj9Var.a(R.drawable.input_smile, false);
            addView(m51Var, j3f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i3, aybVar), 1, -1);
        czb M = gzb.M(i3);
        m51Var.setBackground(c0);
        gzb.j(m51Var, c0, null, M, aybVar);
        m51Var.setOnClickListener(new c0(this, nwaVar, aybVar, (byte) 28));
        m51Var.setContentDescription(ii6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [dx3] */
    public final void B(int i) {
        int i2;
        yj9 yj9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    yj9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    yj9Var.a(R.drawable.input_smile, true);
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
            nwa nwaVar = this.f;
            if (nwaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                nwaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        gx3 gx3Var = this.d;
        if (gx3Var != null) {
            gx3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        gx3 gx3Var2 = this.d;
        lx3 lx3Var = this.Q;
        if (lx3Var != null) {
            i2 = ((ckd) lx3Var).I2(this.y);
        } else {
            if (this.r <= 0) {
                if (bm.R1()) {
                    this.r = bm.M(150.0f);
                } else {
                    this.r = mj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (bm.R1()) {
                    i3 = bm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = mj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gx3Var2.getLayoutParams();
        layoutParams.height = i2;
        gx3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: dx3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    mx3 mx3Var = mx3.this;
                    dx3 dx3Var = mx3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (dx3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = mx3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!mx3Var.e) {
                            mx3Var.d();
                            return true;
                        }
                        gx3 gx3Var3 = mx3Var.d;
                        if (gx3Var3 == null || !gx3Var3.isLaidOut() || mx3Var.d.getHeight() <= 0) {
                            int i4 = mx3Var.T + 1;
                            mx3Var.T = i4;
                        }
                        mx3Var.d();
                        mx3Var.l();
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
        nwa nwaVar2 = this.f;
        if (nwaVar2 != null) {
            this.x = i2;
            nwaVar2.requestLayout();
            yj9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        lx3 lx3Var2 = this.Q;
        gx3 gx3Var3 = this.d;
        if (lx3Var2 != null) {
            gx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            gx3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // mwa
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > bm.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !bm.E && !bm.R1())) {
            if (z) {
                this.s = i;
                mj7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                mj7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            lx3 lx3Var = this.Q;
            if (lx3Var != null) {
                i2 = ((ckd) lx3Var).I2(this.y);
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
                nwa nwaVar = this.f;
                if (nwaVar != null) {
                    this.x = layoutParams.height;
                    nwaVar.requestLayout();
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
        fx3 fx3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (fx3Var.isFocused() && i > 0) {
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
        boolean z5 = fx3Var.isFocused() && i > 0;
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
        return this instanceof be5;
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

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.n4) {
            gx3 gx3Var = this.d;
            if (gx3Var != null) {
                gx3Var.Q.m1();
            }
            fx3 fx3Var = this.a;
            if (fx3Var != null) {
                int currentTextColor = fx3Var.getCurrentTextColor();
                fx3Var.setTextColor(-1);
                fx3Var.setTextColor(currentTextColor);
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
        gx3 gx3Var = this.d;
        if (gx3Var != null && gx3Var.d1 != glc.t0) {
            this.f.removeView(gx3Var);
            gx3Var = null;
            this.d = null;
        }
        if (gx3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        gx3 gx3Var2 = new gx3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = gx3Var2;
        gx3Var2.c = this.c0;
        gx3Var2.V0 = this.U;
        gx3Var2.setVisibility(8);
        this.V = 0.0f;
        if (bm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new jx3(this));
        this.f.addView(this.d);
    }

    public yw3 getEditText() {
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

    public p54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        lx3 lx3Var = this.Q;
        if (lx3Var != null) {
            return ((ckd) lx3Var).I2(this.y);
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
        gx3 gx3Var;
        if (!this.e && (gx3Var = this.d) != null && gx3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            gx3 gx3Var2 = this.d;
            if (gx3Var2 != null) {
                gx3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        lx3 lx3Var = this.Q;
        fx3 fx3Var = this.a;
        if (lx3Var != null) {
            ((b32) ((ckd) lx3Var).a).j(fx3Var);
        } else {
            bm.w1(fx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            gx3 gx3Var = this.d;
            if (gx3Var == null || gx3Var.getVisibility() != 0 || this.N) {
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
            gx3 gx3Var2 = this.d;
            if (gx3Var2 != null) {
                gx3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        gx3 gx3Var = this.d;
        return gx3Var != null && gx3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.e().b(this, sv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        sv7.e().n(this, sv7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        gx3 gx3Var = this.d;
        if (gx3Var != null) {
            gx3Var.A();
        }
        nwa nwaVar = this.f;
        if (nwaVar != null) {
            nwaVar.r.remove(this);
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
                nwa nwaVar = this.f;
                if (nwaVar != null) {
                    nwaVar.requestLayout();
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
        gx3 gx3Var = this.d;
        if (gx3Var != null) {
            gx3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        fx3 fx3Var = this.a;
        fx3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = bm.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            fx3Var.setPadding(ii6.a0 ? bm.M(40.0f) : 0, 0, ii6.a0 ? 0 : bm.M(40.0f), M);
        } else {
            fx3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(lx3 lx3Var) {
        this.Q = lx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(nwa nwaVar) {
        nwa nwaVar2 = this.f;
        if (nwaVar2 != null) {
            nwaVar2.r.remove(this);
        }
        this.f = nwaVar;
        nwaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        fx3 fx3Var = this.a;
        int inputType = fx3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (fx3Var.getInputType() != i) {
            fx3Var.setInputType(i);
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
            fx3 fx3Var = this.a;
            fx3Var.requestFocus();
            lx3 lx3Var = this.Q;
            if (lx3Var != null) {
                ((b32) ((ckd) lx3Var).a).w(fx3Var);
            } else {
                bm.H3(fx3Var);
            }
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            x();
            ex3 ex3Var = this.P;
            bm.r(ex3Var);
            bm.g3(ex3Var, 100L);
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
        fx3 fx3Var = this.a;
        fx3Var.requestFocus();
        lx3 lx3Var = this.Q;
        if (lx3Var != null) {
            ((b32) ((ckd) lx3Var).a).w(fx3Var);
        } else {
            bm.H3(fx3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        lx3 lx3Var2 = this.Q;
        ex3 ex3Var = this.P;
        if (lx3Var2 == null) {
            if (bm.D || this.w || bm.E || bm.R1()) {
                return;
            }
            this.N = true;
            bm.r(ex3Var);
            bm.g3(ex3Var, 100L);
            return;
        }
        if (fx3Var.isFocused() && ((b32) ((ckd) this.Q).a).G) {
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
        bm.r(ex3Var);
        bm.g3(ex3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(kx3 kx3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, gx3 gx3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public mx3(Context context, rz0 rz0Var, fb2 fb2Var) {
        this(context, rz0Var, fb2Var, 0, false, null);
    }
}
