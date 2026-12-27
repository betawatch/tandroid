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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class a14 extends FrameLayout implements m28, b5b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final bqd P;
    public boolean Q;
    public boolean R;
    public final t04 S;
    public z04 T;
    public s04 U;
    public ViewTreeObserver V;
    public int W;
    public final u04 a;
    public boolean a0;
    public final w61 b;
    public float b0;
    public final kr9 c;
    public final ag3 c0;
    public v04 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public c5b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public a14(Context context, c5b c5bVar, e eVar, int i, boolean z, bqd bqdVar) {
        super(context);
        this.I = true;
        this.S = new t04(this, (byte) 0);
        this.c0 = new ag3((Object) this, (byte) 23);
        this.f0 = 2;
        this.M = z;
        this.P = bqdVar;
        this.O = i;
        this.h = eVar;
        this.f = c5bVar;
        c5bVar.r.add(this);
        u04 u04Var = new u04(this, context, bqdVar, i);
        this.a = u04Var;
        u04Var.setImeOptions(TLObject.FLAG_28);
        u04Var.setInputType(u04Var.getInputType() | TLObject.FLAG_14);
        u04Var.setFocusable(u04Var.isEnabled());
        u04Var.setCursorSize(an.M(20.0f));
        u04Var.setCursorWidth(1.5f);
        int i2 = fqd.A6;
        hrd.l(u04Var, 30, i2, bqdVar);
        if (i == 0) {
            u04Var.setTextSize(1, 18.0f);
            u04Var.setMaxLines(4);
            u04Var.setGravity((oo6.a0 ? 5 : 3) | 16);
            u04Var.setBackground(null);
            hrd.F(u04Var, fqd.e6, fqd.f6, fqd.j7, bqdVar);
            hrd.D(u04Var, fqd.B6, bqdVar);
            hrd.X(u04Var, i2, bqdVar);
            hrd.l(u04Var, 36, fqd.gg, bqdVar);
            u04Var.setPadding(oo6.a0 ? an.M(40.0f) : 0, 0, oo6.a0 ? 0 : an.M(40.0f), an.M(11.0f));
            boolean z2 = oo6.a0;
            addView(u04Var, hyg.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            u04Var.setTextSize(1, 16.0f);
            u04Var.setMaxLines(8);
            u04Var.setGravity(19);
            u04Var.setAllowTextEntitiesIntersection(true);
            u04Var.setHintTextColor(-1929379841);
            u04Var.setTextColor(-1);
            u04Var.setCursorColor(-1);
            u04Var.setBackground(null);
            u04Var.setClipToPadding(false);
            u04Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
            u04Var.setHandlesColor(-1);
            u04Var.setHighlightColor(822083583);
            u04Var.setLinkTextColor(-12147733);
            u04Var.H = -1;
            u04Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(u04Var, hyg.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            u04Var.setTextSize(1, 18.0f);
            u04Var.setMaxLines(4);
            u04Var.setGravity(19);
            hrd.D(u04Var, fqd.n5, bqdVar);
            hrd.X(u04Var, fqd.d5, bqdVar);
            u04Var.setBackground(null);
            u04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
            addView(u04Var, hyg.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            u04Var.setTextSize(1, 18.0f);
            u04Var.setMaxLines(4);
            u04Var.setGravity(19);
            hrd.D(u04Var, fqd.n5, bqdVar);
            hrd.X(u04Var, fqd.d5, bqdVar);
            u04Var.setBackground(null);
            u04Var.setPadding(0, an.M(11.0f), 0, an.M(12.0f));
            addView(u04Var, hyg.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        w61 w61Var = new w61(this, context);
        this.b = w61Var;
        w61Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        kr9 kr9Var = new kr9(context);
        this.c = kr9Var;
        w61Var.setImageDrawable(kr9Var);
        if (i == 0) {
            hrd.x(this, kr9Var, fqd.Ie, bqdVar, PorterDuff.Mode.MULTIPLY);
            kr9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(w61Var, hyg.d(48, 48.0f, (oo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            kr9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            kr9Var.a(R.drawable.input_smile, false);
            addView(w61Var, hyg.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            hrd.x(this, kr9Var, fqd.Ie, bqdVar, PorterDuff.Mode.MULTIPLY);
            kr9Var.a(R.drawable.input_smile, false);
            addView(w61Var, hyg.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            hrd.x(this, kr9Var, fqd.Z6, bqdVar, PorterDuff.Mode.MULTIPLY);
            kr9Var.a(R.drawable.input_smile, false);
            addView(w61Var, hyg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            hrd.x(this, kr9Var, fqd.Ie, bqdVar, PorterDuff.Mode.MULTIPLY);
            kr9Var.a(R.drawable.input_smile, false);
            addView(w61Var, hyg.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, -1);
        drd M = hrd.M(i3);
        w61Var.setBackground(d0);
        hrd.j(w61Var, d0, null, M, bqdVar);
        w61Var.setOnClickListener(new b0(this, c5bVar, bqdVar, (byte) 28));
        w61Var.setContentDescription(oo6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [s04] */
    public final void B(int i) {
        int i2;
        kr9 kr9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    kr9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    kr9Var.a(R.drawable.input_smile, true);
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
            c5b c5bVar = this.f;
            if (c5bVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                c5bVar.requestLayout();
                y();
                return;
            }
            return;
        }
        v04 v04Var = this.d;
        if (v04Var != null) {
            v04Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        v04 v04Var2 = this.d;
        z04 z04Var = this.T;
        if (z04Var != null) {
            i2 = ((xef) z04Var).G0(this.y);
        } else {
            if (this.r <= 0) {
                if (an.S1()) {
                    this.r = an.M(150.0f);
                } else {
                    this.r = wp7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (an.S1()) {
                    i3 = an.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = wp7.f1().getInt("kbd_height_land3", an.M(200.0f));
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
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v04Var2.getLayoutParams();
        layoutParams.height = i2;
        v04Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: s04
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    a14 a14Var = a14.this;
                    s04 s04Var = a14Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (s04Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = a14Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!a14Var.e) {
                            a14Var.d();
                            return true;
                        }
                        v04 v04Var3 = a14Var.d;
                        if (v04Var3 == null || !v04Var3.isLaidOut() || a14Var.d.getHeight() <= 0) {
                            int i4 = a14Var.W + 1;
                            a14Var.W = i4;
                        }
                        a14Var.d();
                        a14Var.l();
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
        c5b c5bVar2 = this.f;
        if (c5bVar2 != null) {
            this.x = i2;
            c5bVar2.requestLayout();
            kr9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        z04 z04Var2 = this.T;
        v04 v04Var3 = this.d;
        if (z04Var2 != null) {
            v04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            v04Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > an.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !an.E && !an.S1())) {
            if (z) {
                this.s = i;
                wp7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                wp7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            z04 z04Var = this.T;
            if (z04Var != null) {
                i2 = ((xef) z04Var).G0(this.y);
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
                c5b c5bVar = this.f;
                if (c5bVar != null) {
                    this.x = layoutParams.height;
                    c5bVar.requestLayout();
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
        u04 u04Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (u04Var.isFocused() && i > 0) {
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
        boolean z5 = u04Var.isFocused() && i > 0;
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
        return this instanceof sj5;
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            v04 v04Var = this.d;
            if (v04Var != null) {
                v04Var.T.n1();
            }
            u04 u04Var = this.a;
            if (u04Var != null) {
                int currentTextColor = u04Var.getCurrentTextColor();
                u04Var.setTextColor(-1);
                u04Var.setTextColor(currentTextColor);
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
        v04 v04Var = this.d;
        if (v04Var != null && v04Var.g1 != aee.w0) {
            this.f.removeView(v04Var);
            v04Var = null;
            this.d = null;
        }
        if (v04Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        v04 v04Var2 = new v04(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = v04Var2;
        v04Var2.c = this.f0;
        v04Var2.Y0 = this.a0;
        v04Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (an.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new x04(this));
        this.f.addView(this.d);
    }

    public n04 getEditText() {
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

    public i94 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        z04 z04Var = this.T;
        if (z04Var != null) {
            return ((xef) z04Var).G0(this.y);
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
        v04 v04Var;
        if (!this.e && (v04Var = this.d) != null && v04Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            v04 v04Var2 = this.d;
            if (v04Var2 != null) {
                v04Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        z04 z04Var = this.T;
        u04 u04Var = this.a;
        if (z04Var != null) {
            ((s42) ((xef) z04Var).b).j(u04Var);
        } else {
            an.x1(u04Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            v04 v04Var = this.d;
            if (v04Var == null || v04Var.getVisibility() != 0 || this.Q) {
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
                ofFloat.addListener(new pi2((Object) this, (byte) 19));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            v04 v04Var2 = this.d;
            if (v04Var2 != null) {
                v04Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        v04 v04Var = this.d;
        return v04Var != null && v04Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        q28.e().n(this, q28.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        v04 v04Var = this.d;
        if (v04Var != null) {
            v04Var.z();
        }
        c5b c5bVar = this.f;
        if (c5bVar != null) {
            c5bVar.r.remove(this);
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
                c5b c5bVar = this.f;
                if (c5bVar != null) {
                    c5bVar.requestLayout();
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
        v04 v04Var = this.d;
        if (v04Var != null) {
            v04Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        u04 u04Var = this.a;
        u04Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = an.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            u04Var.setPadding(oo6.a0 ? an.M(40.0f) : 0, 0, oo6.a0 ? 0 : an.M(40.0f), M);
        } else {
            u04Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(z04 z04Var) {
        this.T = z04Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(c5b c5bVar) {
        c5b c5bVar2 = this.f;
        if (c5bVar2 != null) {
            c5bVar2.r.remove(this);
        }
        this.f = c5bVar;
        c5bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        u04 u04Var = this.a;
        int inputType = u04Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (u04Var.getInputType() != i) {
            u04Var.setInputType(i);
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
            u04 u04Var = this.a;
            u04Var.requestFocus();
            z04 z04Var = this.T;
            if (z04Var != null) {
                ((s42) ((xef) z04Var).b).v(u04Var);
            } else {
                an.J3(u04Var);
            }
            if (an.D || this.w || an.E || an.S1()) {
                return;
            }
            this.Q = true;
            x();
            t04 t04Var = this.S;
            an.r(t04Var);
            an.i3(t04Var, 100L);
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
        u04 u04Var = this.a;
        u04Var.requestFocus();
        z04 z04Var = this.T;
        if (z04Var != null) {
            ((s42) ((xef) z04Var).b).v(u04Var);
        } else {
            an.J3(u04Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        z04 z04Var2 = this.T;
        t04 t04Var = this.S;
        if (z04Var2 == null) {
            if (an.D || this.w || an.E || an.S1()) {
                return;
            }
            this.Q = true;
            an.r(t04Var);
            an.i3(t04Var, 100L);
            return;
        }
        if (u04Var.isFocused() && ((s42) ((xef) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (an.D || z) {
            return;
        }
        this.Q = true;
        ag3 ag3Var = this.c0;
        an.r(ag3Var);
        an.i3(ag3Var, 1500L);
        if (an.E || an.S1()) {
            return;
        }
        an.r(t04Var);
        an.i3(t04Var, 100L);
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

    public void setDelegate(y04 y04Var) {
    }

    public void h(Canvas canvas, v04 v04Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public a14(Context context, z01 z01Var, bd2 bd2Var) {
        this(context, z01Var, bd2Var, 0, false, null);
    }
}
