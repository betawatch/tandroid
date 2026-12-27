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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class b14 extends FrameLayout implements a38, a6b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final krd P;
    public boolean Q;
    public boolean R;
    public final u04 S;
    public a14 T;
    public t04 U;
    public ViewTreeObserver V;
    public int W;
    public final v04 a;
    public boolean a0;
    public final x61 b;
    public float b0;
    public final js9 c;
    public final bg3 c0;
    public w04 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public b6b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public b14(Context context, b6b b6bVar, e eVar, int i, boolean z, krd krdVar) {
        super(context);
        this.I = true;
        this.S = new u04(this, (byte) 0);
        this.c0 = new bg3((Object) this, (byte) 23);
        this.f0 = 2;
        this.M = z;
        this.P = krdVar;
        this.O = i;
        this.h = eVar;
        this.f = b6bVar;
        b6bVar.r.add(this);
        v04 v04Var = new v04(this, context, krdVar, i);
        this.a = v04Var;
        v04Var.setImeOptions(TLObject.FLAG_28);
        v04Var.setInputType(v04Var.getInputType() | TLObject.FLAG_14);
        v04Var.setFocusable(v04Var.isEnabled());
        v04Var.setCursorSize(an.M(20.0f));
        v04Var.setCursorWidth(1.5f);
        int i2 = ord.A6;
        qsd.l(v04Var, 30, i2, krdVar);
        if (i == 0) {
            v04Var.setTextSize(1, 18.0f);
            v04Var.setMaxLines(4);
            v04Var.setGravity((qo6.a0 ? 5 : 3) | 16);
            v04Var.setBackground(null);
            qsd.F(v04Var, ord.e6, ord.f6, ord.j7, krdVar);
            qsd.D(v04Var, ord.B6, krdVar);
            qsd.X(v04Var, i2, krdVar);
            qsd.l(v04Var, 36, ord.gg, krdVar);
            v04Var.setPadding(qo6.a0 ? an.M(40.0f) : 0, 0, qo6.a0 ? 0 : an.M(40.0f), an.M(11.0f));
            boolean z2 = qo6.a0;
            addView(v04Var, tzg.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            v04Var.setTextSize(1, 16.0f);
            v04Var.setMaxLines(8);
            v04Var.setGravity(19);
            v04Var.setAllowTextEntitiesIntersection(true);
            v04Var.setHintTextColor(-1929379841);
            v04Var.setTextColor(-1);
            v04Var.setCursorColor(-1);
            v04Var.setBackground(null);
            v04Var.setClipToPadding(false);
            v04Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
            v04Var.setHandlesColor(-1);
            v04Var.setHighlightColor(822083583);
            v04Var.setLinkTextColor(-12147733);
            v04Var.H = -1;
            v04Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(v04Var, tzg.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            v04Var.setTextSize(1, 18.0f);
            v04Var.setMaxLines(4);
            v04Var.setGravity(19);
            qsd.D(v04Var, ord.n5, krdVar);
            qsd.X(v04Var, ord.d5, krdVar);
            v04Var.setBackground(null);
            v04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
            addView(v04Var, tzg.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            v04Var.setTextSize(1, 18.0f);
            v04Var.setMaxLines(4);
            v04Var.setGravity(19);
            qsd.D(v04Var, ord.n5, krdVar);
            qsd.X(v04Var, ord.d5, krdVar);
            v04Var.setBackground(null);
            v04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
            addView(v04Var, tzg.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        x61 x61Var = new x61(this, context);
        this.b = x61Var;
        x61Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        js9 js9Var = new js9(context);
        this.c = js9Var;
        x61Var.setImageDrawable(js9Var);
        if (i == 0) {
            qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
            js9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(x61Var, tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            js9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            js9Var.a(R.drawable.input_smile, false);
            addView(x61Var, tzg.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
            js9Var.a(R.drawable.input_smile, false);
            addView(x61Var, tzg.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            qsd.x(this, js9Var, ord.Z6, krdVar, PorterDuff.Mode.MULTIPLY);
            js9Var.a(R.drawable.input_smile, false);
            addView(x61Var, tzg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            qsd.x(this, js9Var, ord.Ie, krdVar, PorterDuff.Mode.MULTIPLY);
            js9Var.a(R.drawable.input_smile, false);
            addView(x61Var, tzg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, -1);
        msd M = qsd.M(i3);
        x61Var.setBackground(d0);
        qsd.j(x61Var, d0, null, M, krdVar);
        x61Var.setOnClickListener(new b0(this, b6bVar, krdVar, (byte) 28));
        x61Var.setContentDescription(qo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [t04] */
    public final void B(int i) {
        int i2;
        js9 js9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    js9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    js9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (an.D || an.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            b6b b6bVar = this.f;
            if (b6bVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                b6bVar.requestLayout();
                y();
                return;
            }
            return;
        }
        w04 w04Var = this.d;
        if (w04Var != null) {
            w04Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        w04 w04Var2 = this.d;
        a14 a14Var = this.T;
        if (a14Var != null) {
            i2 = ((mgf) a14Var).H0(this.y);
        } else {
            if (this.r <= 0) {
                if (an.S1()) {
                    this.r = an.M(150.0f);
                } else {
                    this.r = kq7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (an.S1()) {
                    i3 = an.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? an.n : 0);
            if (this.y) {
                i2 = Math.min(an.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w04Var2.getLayoutParams();
        layoutParams.height = i2;
        w04Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: t04
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    b14 b14Var = b14.this;
                    t04 t04Var = b14Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (t04Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = b14Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!b14Var.e) {
                            b14Var.d();
                            return true;
                        }
                        w04 w04Var3 = b14Var.d;
                        if (w04Var3 == null || !w04Var3.isLaidOut() || b14Var.d.getHeight() <= 0) {
                            int i4 = b14Var.W + 1;
                            b14Var.W = i4;
                        }
                        b14Var.d();
                        b14Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!an.E && !an.S1())) {
            d();
            l();
        }
        b6b b6bVar2 = this.f;
        if (b6bVar2 != null) {
            this.x = i2;
            b6bVar2.requestLayout();
            js9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        a14 a14Var2 = this.T;
        w04 w04Var3 = this.d;
        if (a14Var2 != null) {
            w04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            w04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // a6b
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > an.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !an.E && !an.S1())) {
            if (z) {
                this.s = i;
                kq7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                kq7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            a14 a14Var = this.T;
            if (a14Var != null) {
                i2 = ((mgf) a14Var).H0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? an.n : 0);
                if (this.y) {
                    i2 = Math.min(an.M(200.0f) + i2, an.q.y);
                }
            }
            int i4 = this.T != null ? -1 : an.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                b6b b6bVar = this.f;
                if (b6bVar != null) {
                    this.x = layoutParams.height;
                    b6bVar.requestLayout();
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
        v04 v04Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (v04Var.isFocused() && i > 0) {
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
        boolean z5 = v04Var.isFocused() && i > 0;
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
            an.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof uj5;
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            w04 w04Var = this.d;
            if (w04Var != null) {
                w04Var.T.n1();
            }
            v04 v04Var = this.a;
            if (v04Var != null) {
                int currentTextColor = v04Var.getCurrentTextColor();
                v04Var.setTextColor(-1);
                v04Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        an.r(this.c0);
        an.r(this.S);
    }

    public void g() {
        w04 w04Var = this.d;
        if (w04Var != null && w04Var.g1 != mfe.w0) {
            this.f.removeView(w04Var);
            w04Var = null;
            this.d = null;
        }
        if (w04Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        w04 w04Var2 = new w04(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = w04Var2;
        w04Var2.c = this.f0;
        w04Var2.Y0 = this.a0;
        w04Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (an.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new y04(this));
        this.f.addView(this.d);
    }

    public o04 getEditText() {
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

    public j94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        a14 a14Var = this.T;
        if (a14Var != null) {
            return ((mgf) a14Var).H0(this.y);
        }
        Point point = an.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? an.n : 0);
        return this.y ? Math.min(an.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return pn.f();
    }

    public final void k() {
        w04 w04Var;
        if (!this.e && (w04Var = this.d) != null && w04Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            w04 w04Var2 = this.d;
            if (w04Var2 != null) {
                w04Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        a14 a14Var = this.T;
        v04 v04Var = this.a;
        if (a14Var != null) {
            ((t42) ((mgf) a14Var).b).j(v04Var);
        } else {
            an.x1(v04Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            w04 w04Var = this.d;
            if (w04Var == null || w04Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new tz0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new qi2((Object) this, (byte) 19));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            w04 w04Var2 = this.d;
            if (w04Var2 != null) {
                w04Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        w04 w04Var = this.d;
        return w04Var != null && w04Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        e38.e().n(this, e38.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        w04 w04Var = this.d;
        if (w04Var != null) {
            w04Var.z();
        }
        b6b b6bVar = this.f;
        if (b6bVar != null) {
            b6bVar.r.remove(this);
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
                b6b b6bVar = this.f;
                if (b6bVar != null) {
                    b6bVar.requestLayout();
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
        w04 w04Var = this.d;
        if (w04Var != null) {
            w04Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        v04 v04Var = this.a;
        v04Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = an.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            v04Var.setPadding(qo6.a0 ? an.M(40.0f) : 0, 0, qo6.a0 ? 0 : an.M(40.0f), M);
        } else {
            v04Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(a14 a14Var) {
        this.T = a14Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(b6b b6bVar) {
        b6b b6bVar2 = this.f;
        if (b6bVar2 != null) {
            b6bVar2.r.remove(this);
        }
        this.f = b6bVar;
        b6bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        v04 v04Var = this.a;
        int inputType = v04Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (v04Var.getInputType() != i) {
            v04Var.setInputType(i);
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
            v04 v04Var = this.a;
            v04Var.requestFocus();
            a14 a14Var = this.T;
            if (a14Var != null) {
                ((t42) ((mgf) a14Var).b).v(v04Var);
            } else {
                an.J3(v04Var);
            }
            if (an.D || this.w || an.E || an.S1()) {
                return;
            }
            this.Q = true;
            x();
            u04 u04Var = this.S;
            an.r(u04Var);
            an.i3(u04Var, 100L);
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
        B((an.D || this.I) ? 0 : 2);
        v04 v04Var = this.a;
        v04Var.requestFocus();
        a14 a14Var = this.T;
        if (a14Var != null) {
            ((t42) ((mgf) a14Var).b).v(v04Var);
        } else {
            an.J3(v04Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        a14 a14Var2 = this.T;
        u04 u04Var = this.S;
        if (a14Var2 == null) {
            if (an.D || this.w || an.E || an.S1()) {
                return;
            }
            this.Q = true;
            an.r(u04Var);
            an.i3(u04Var, 100L);
            return;
        }
        if (v04Var.isFocused() && ((t42) ((mgf) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (an.D || z) {
            return;
        }
        this.Q = true;
        bg3 bg3Var = this.c0;
        an.r(bg3Var);
        an.i3(bg3Var, 1500L);
        if (an.E || an.S1()) {
            return;
        }
        an.r(u04Var);
        an.i3(u04Var, 100L);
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

    public void setDelegate(z04 z04Var) {
    }

    public void h(Canvas canvas, w04 w04Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public b14(Context context, z01 z01Var, cd2 cd2Var) {
        this(context, z01Var, cd2Var, 0, false, null);
    }
}
