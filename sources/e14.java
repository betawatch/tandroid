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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class e14 extends FrameLayout implements r28, i5b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final z6c P;
    public boolean Q;
    public boolean R;
    public final x04 S;
    public d14 T;
    public w04 U;
    public ViewTreeObserver V;
    public int W;
    public final y04 a;
    public boolean a0;
    public final b71 b;
    public float b0;
    public final pr9 c;
    public final hg3 c0;
    public z04 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public j5b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public e14(Context context, j5b j5bVar, e eVar, int i, boolean z, z6c z6cVar) {
        super(context);
        this.I = true;
        this.S = new x04(this, (byte) 0);
        this.c0 = new hg3((Object) this, (byte) 25);
        this.f0 = 2;
        this.M = z;
        this.P = z6cVar;
        this.O = i;
        this.h = eVar;
        this.f = j5bVar;
        j5bVar.r.add(this);
        y04 y04Var = new y04(this, context, z6cVar, i);
        this.a = y04Var;
        y04Var.setImeOptions(TLObject.FLAG_28);
        y04Var.setInputType(y04Var.getInputType() | TLObject.FLAG_14);
        y04Var.setFocusable(y04Var.isEnabled());
        y04Var.setCursorSize(cn.M(20.0f));
        y04Var.setCursorWidth(1.5f);
        int i2 = d7c.A6;
        f8c.l(y04Var, 30, i2, z6cVar);
        if (i == 0) {
            y04Var.setTextSize(1, 18.0f);
            y04Var.setMaxLines(4);
            y04Var.setGravity((uo6.a0 ? 5 : 3) | 16);
            y04Var.setBackground(null);
            f8c.F(y04Var, d7c.e6, d7c.f6, d7c.j7, z6cVar);
            f8c.D(y04Var, d7c.B6, z6cVar);
            f8c.X(y04Var, i2, z6cVar);
            f8c.l(y04Var, 36, d7c.gg, z6cVar);
            y04Var.setPadding(uo6.a0 ? cn.M(40.0f) : 0, 0, uo6.a0 ? 0 : cn.M(40.0f), cn.M(11.0f));
            boolean z2 = uo6.a0;
            addView(y04Var, eff.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            y04Var.setTextSize(1, 16.0f);
            y04Var.setMaxLines(8);
            y04Var.setGravity(19);
            y04Var.setAllowTextEntitiesIntersection(true);
            y04Var.setHintTextColor(-1929379841);
            y04Var.setTextColor(-1);
            y04Var.setCursorColor(-1);
            y04Var.setBackground(null);
            y04Var.setClipToPadding(false);
            y04Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
            y04Var.setHandlesColor(-1);
            y04Var.setHighlightColor(822083583);
            y04Var.setLinkTextColor(-12147733);
            y04Var.H = -1;
            y04Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(y04Var, eff.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            y04Var.setTextSize(1, 18.0f);
            y04Var.setMaxLines(4);
            y04Var.setGravity(19);
            f8c.D(y04Var, d7c.n5, z6cVar);
            f8c.X(y04Var, d7c.d5, z6cVar);
            y04Var.setBackground(null);
            y04Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
            addView(y04Var, eff.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            y04Var.setTextSize(1, 18.0f);
            y04Var.setMaxLines(4);
            y04Var.setGravity(19);
            f8c.D(y04Var, d7c.n5, z6cVar);
            f8c.X(y04Var, d7c.d5, z6cVar);
            y04Var.setBackground(null);
            y04Var.setPadding(0, cn.M(11.0f), 0, cn.M(12.0f));
            addView(y04Var, eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        b71 b71Var = new b71(this, context);
        this.b = b71Var;
        b71Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        pr9 pr9Var = new pr9(context);
        this.c = pr9Var;
        b71Var.setImageDrawable(pr9Var);
        if (i == 0) {
            f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
            pr9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(b71Var, eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            pr9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            pr9Var.a(R.drawable.input_smile, false);
            addView(b71Var, eff.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
            pr9Var.a(R.drawable.input_smile, false);
            addView(b71Var, eff.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            f8c.x(this, pr9Var, d7c.Z6, z6cVar, PorterDuff.Mode.MULTIPLY);
            pr9Var.a(R.drawable.input_smile, false);
            addView(b71Var, eff.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            f8c.x(this, pr9Var, d7c.Ie, z6cVar, PorterDuff.Mode.MULTIPLY);
            pr9Var.a(R.drawable.input_smile, false);
            addView(b71Var, eff.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M = f8c.M(i3);
        b71Var.setBackground(d0);
        f8c.j(b71Var, d0, null, M, z6cVar);
        b71Var.setOnClickListener(new b0(this, j5bVar, z6cVar, (byte) 28));
        b71Var.setContentDescription(uo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [w04] */
    public final void B(int i) {
        int i2;
        pr9 pr9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    pr9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    pr9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (cn.D || cn.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            j5b j5bVar = this.f;
            if (j5bVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                j5bVar.requestLayout();
                y();
                return;
            }
            return;
        }
        z04 z04Var = this.d;
        if (z04Var != null) {
            z04Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        z04 z04Var2 = this.d;
        d14 d14Var = this.T;
        if (d14Var != null) {
            i2 = ((wvd) d14Var).p(this.y);
        } else {
            if (this.r <= 0) {
                if (cn.S1()) {
                    this.r = cn.M(150.0f);
                } else {
                    this.r = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (cn.S1()) {
                    i3 = cn.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = cn.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? cn.n : 0);
            if (this.y) {
                i2 = Math.min(cn.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z04Var2.getLayoutParams();
        layoutParams.height = i2;
        z04Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: w04
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    e14 e14Var = e14.this;
                    w04 w04Var = e14Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (w04Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = e14Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!e14Var.e) {
                            e14Var.d();
                            return true;
                        }
                        z04 z04Var3 = e14Var.d;
                        if (z04Var3 == null || !z04Var3.isLaidOut() || e14Var.d.getHeight() <= 0) {
                            int i4 = e14Var.W + 1;
                            e14Var.W = i4;
                        }
                        e14Var.d();
                        e14Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!cn.E && !cn.S1())) {
            d();
            l();
        }
        j5b j5bVar2 = this.f;
        if (j5bVar2 != null) {
            this.x = i2;
            j5bVar2.requestLayout();
            pr9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        d14 d14Var2 = this.T;
        z04 z04Var3 = this.d;
        if (d14Var2 != null) {
            z04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            z04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // i5b
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > cn.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !cn.E && !cn.S1())) {
            if (z) {
                this.s = i;
                cq7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                cq7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            d14 d14Var = this.T;
            if (d14Var != null) {
                i2 = ((wvd) d14Var).p(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? cn.n : 0);
                if (this.y) {
                    i2 = Math.min(cn.M(200.0f) + i2, cn.q.y);
                }
            }
            int i4 = this.T != null ? -1 : cn.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                j5b j5bVar = this.f;
                if (j5bVar != null) {
                    this.x = layoutParams.height;
                    j5bVar.requestLayout();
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
        y04 y04Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (y04Var.isFocused() && i > 0) {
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
        boolean z5 = y04Var.isFocused() && i > 0;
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
            cn.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof zj5;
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            z04 z04Var = this.d;
            if (z04Var != null) {
                z04Var.T.n1();
            }
            y04 y04Var = this.a;
            if (y04Var != null) {
                int currentTextColor = y04Var.getCurrentTextColor();
                y04Var.setTextColor(-1);
                y04Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        cn.r(this.c0);
        cn.r(this.S);
    }

    public void g() {
        z04 z04Var = this.d;
        if (z04Var != null && z04Var.g1 != yuc.w0) {
            this.f.removeView(z04Var);
            z04Var = null;
            this.d = null;
        }
        if (z04Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        z04 z04Var2 = new z04(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = z04Var2;
        z04Var2.c = this.f0;
        z04Var2.Y0 = this.a0;
        z04Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (cn.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new b14(this));
        this.f.addView(this.d);
    }

    public r04 getEditText() {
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

    public n94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        d14 d14Var = this.T;
        if (d14Var != null) {
            return ((wvd) d14Var).p(this.y);
        }
        Point point = cn.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? cn.n : 0);
        return this.y ? Math.min(cn.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return rn.f();
    }

    public final void k() {
        z04 z04Var;
        if (!this.e && (z04Var = this.d) != null && z04Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            z04 z04Var2 = this.d;
            if (z04Var2 != null) {
                z04Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        d14 d14Var = this.T;
        y04 y04Var = this.a;
        if (d14Var != null) {
            ((y42) ((wvd) d14Var).b).j(y04Var);
        } else {
            cn.x1(y04Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            z04 z04Var = this.d;
            if (z04Var == null || z04Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new xz0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new xi2((Object) this, (byte) 19));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            z04 z04Var2 = this.d;
            if (z04Var2 != null) {
                z04Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        z04 z04Var = this.d;
        return z04Var != null && z04Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        v28.e().n(this, v28.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        z04 z04Var = this.d;
        if (z04Var != null) {
            z04Var.A();
        }
        j5b j5bVar = this.f;
        if (j5bVar != null) {
            j5bVar.r.remove(this);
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
                j5b j5bVar = this.f;
                if (j5bVar != null) {
                    j5bVar.requestLayout();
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
        z04 z04Var = this.d;
        if (z04Var != null) {
            z04Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        y04 y04Var = this.a;
        y04Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = cn.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            y04Var.setPadding(uo6.a0 ? cn.M(40.0f) : 0, 0, uo6.a0 ? 0 : cn.M(40.0f), M);
        } else {
            y04Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(d14 d14Var) {
        this.T = d14Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(j5b j5bVar) {
        j5b j5bVar2 = this.f;
        if (j5bVar2 != null) {
            j5bVar2.r.remove(this);
        }
        this.f = j5bVar;
        j5bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        y04 y04Var = this.a;
        int inputType = y04Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (y04Var.getInputType() != i) {
            y04Var.setInputType(i);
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
            y04 y04Var = this.a;
            y04Var.requestFocus();
            d14 d14Var = this.T;
            if (d14Var != null) {
                ((y42) ((wvd) d14Var).b).v(y04Var);
            } else {
                cn.I3(y04Var);
            }
            if (cn.D || this.w || cn.E || cn.S1()) {
                return;
            }
            this.Q = true;
            x();
            x04 x04Var = this.S;
            cn.r(x04Var);
            cn.h3(x04Var, 100L);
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
        B((cn.D || this.I) ? 0 : 2);
        y04 y04Var = this.a;
        y04Var.requestFocus();
        d14 d14Var = this.T;
        if (d14Var != null) {
            ((y42) ((wvd) d14Var).b).v(y04Var);
        } else {
            cn.I3(y04Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        d14 d14Var2 = this.T;
        x04 x04Var = this.S;
        if (d14Var2 == null) {
            if (cn.D || this.w || cn.E || cn.S1()) {
                return;
            }
            this.Q = true;
            cn.r(x04Var);
            cn.h3(x04Var, 100L);
            return;
        }
        if (y04Var.isFocused() && ((y42) ((wvd) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (cn.D || z) {
            return;
        }
        this.Q = true;
        hg3 hg3Var = this.c0;
        cn.r(hg3Var);
        cn.h3(hg3Var, 1500L);
        if (cn.E || cn.S1()) {
            return;
        }
        cn.r(x04Var);
        cn.h3(x04Var, 100L);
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

    public void setDelegate(c14 c14Var) {
    }

    public void h(Canvas canvas, z04 z04Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public e14(Context context, e11 e11Var, id2 id2Var) {
        this(context, e11Var, id2Var, 0, false, null);
    }
}
