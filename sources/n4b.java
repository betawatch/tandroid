// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class n4b extends FrameLayout implements ag4, a38, hrd, qf7, v66 {
    public boolean A0;
    public boolean B0;
    public wn0 C0;
    public boolean D0;
    public go0 E0;
    public cb5 F0;
    public int G0;
    public ImageView H;
    public final RectF H0;
    public View I;
    public final RectF I0;
    public boolean J;
    public float J0;
    public final RectF K;
    private final Path K0;
    public LinearLayout L;
    public final RectF L0;
    public final ArrayList M;
    public int M0;
    public u4b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public eo0 S;
    public int S0;
    public eo0 T;
    public eo0 U;
    public eo0 V;
    public eo0 W;
    public final krd a;
    public boolean a0;
    public final j4b b;
    public final go b0;
    public final m4b c;
    public float c0;
    public t4b d;
    public go0 d0;
    public t4b e;
    public jo0 e0;
    public ip f;
    public wn0 f0;
    public go0 g0;
    public ip h;
    public ihe h0;
    public w4b i0;
    public t7 j0;
    public final bp0 k0;
    public final bp0 l0;
    public final bp0 m0;
    public q4b n;
    public d6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public ImageView w;
    public int w0;
    public TextView x;
    public int x0;
    public LinearLayout y;
    public boolean y0;
    public boolean z0;

    public n4b(Context context, krd krdVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        d93 d93Var = d93.h;
        this.b0 = new go(this, 0L, 380L, d93Var);
        this.c0 = -1.0f;
        this.k0 = new bp0(0, this, d93Var, 380L, false);
        this.l0 = new bp0(1, this, d93Var, 380L, false);
        this.m0 = new bp0(2, this, d93Var, 250L, false);
        this.o0 = true;
        this.D0 = true;
        this.G0 = -1;
        this.H0 = new RectF();
        this.I0 = new RectF();
        this.J0 = 1.0f;
        this.K0 = new Path();
        this.L0 = new RectF();
        this.M0 = -1;
        this.N0 = new int[2];
        this.P0 = 1.0f;
        this.a = krdVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        m4b m4bVar = new m4b(this, context);
        this.c = m4bVar;
        addView(m4bVar, tzg.e(-1, -2, 51));
        j4b j4bVar = new j4b(this, context);
        this.b = j4bVar;
        j4bVar.setVisibility(8);
        j4bVar.setContentDescription(qo6.M0(2131754874, null));
        j4bVar.setOnClickListener(new i4b(this, (byte) 0));
        addView(j4bVar, tzg.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void a0(View view, float f) {
        view.setAlpha(f);
        view.setVisibility(f > 0.0f ? 0 : 4);
    }

    public static void f0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.G0;
        return i >= 0 ? i : a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (!this.o0) {
            return 0;
        }
        int i = this.M0;
        return i >= 0 ? i : an.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p7 getSearchListener() {
        u4b u4bVar = this.N;
        if (u4bVar != null) {
            return u4bVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return an.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    private void setSearchCloseCircle(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = an.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.J || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = an.M(6.0f);
        float M2 = an.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.I;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            wt9 wt9Var = (wt9) ((k4b) view);
            float M3 = an.M(6.0f);
            rectF.set(M3, M3, wt9Var.getWidth() - r0, wt9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(an.V1(rectF.left, f, actionModeFactor), an.V1(rectF.top, rowHeight - M2, actionModeFactor), an.V1(rectF.right, width, actionModeFactor), an.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final t4b B() {
        if (this.e == null) {
            t4b t4bVar = new t4b(getContext(), this, true);
            this.e = t4bVar;
            View view = this.b;
            addView(t4bVar, indexOfChild(view), tzg.e(-2, -2, 53));
            ip ipVar = new ip(getContext(), true, true, true);
            this.f = ipVar;
            ipVar.setTextSize(an.M(18.0f));
            this.f.setTypeface(an.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, d93.h);
            addView(this.f, indexOfChild(view), tzg.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        go0 go0Var = this.g0;
        if (go0Var == null) {
            go0Var = this.d0;
        }
        if (go0Var == null) {
            return;
        }
        wn0 wn0Var = this.f0;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        eo0 eo0Var = null;
        eo0 c = go0Var.c(this, null, false);
        c.q(wn0Var);
        g19.s(c, an.M(23.0f), 6.0f);
        this.S = c;
        eo0 c2 = go0Var.c(this, null, false);
        c2.q(wn0Var);
        g19.s(c2, an.M(23.0f), 6.0f);
        this.T = c2;
        eo0 c3 = go0Var.c(this, null, false);
        c3.q(wn0Var);
        g19.s(c3, an.M(23.0f), 6.0f);
        this.U = c3;
        eo0 c4 = go0Var.c(this, null, false);
        c4.q(wn0Var);
        g19.s(c4, an.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            eo0Var = go0Var.c(this, null, false);
            eo0Var.q(wn0Var);
            g19.s(eo0Var, an.M(23.0f), 6.0f);
        }
        this.W = eo0Var;
        this.c0 = an.M(23.0f);
        invalidate();
    }

    public final q4b D(int i, String str, p4b p4bVar, o4b o4bVar) {
        n4b n4bVar;
        if (this.n == null) {
            Context context = getContext();
            if (p4bVar == null) {
                p4bVar = (p4b) dpf.h.a();
            }
            p4b p4bVar2 = p4bVar;
            if (o4bVar == null) {
                o4bVar = (o4b) dpf.i.a();
            }
            n4bVar = this;
            q4b q4bVar = new q4b(context, n4bVar, i, str, p4bVar2, o4bVar);
            n4bVar.n = q4bVar;
            n4bVar.addView(q4bVar, n4bVar.indexOfChild(n4bVar.b), tzg.e(-2, 46, 53));
            n4bVar.t();
        } else {
            n4bVar = this;
        }
        return n4bVar.n;
    }

    public final t4b E() {
        if (this.d == null) {
            t4b t4bVar = new t4b(getContext(), this, false);
            this.d = t4bVar;
            addView(t4bVar, indexOfChild(this.b), tzg.e(-2, -2, 53));
            t();
        }
        return this.d;
    }

    public final void F() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), tzg.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, tzg.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, tzg.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, an.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, tzg.o(-2, -1));
        n7 n7Var = new n7((byte) 7, context, this);
        this.s = n7Var;
        n7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        n7 n7Var2 = this.s;
        n7Var2.setInputType(n7Var2.getInputType() | TLObject.FLAG_19);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(an.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new is6(this, (byte) 18));
        this.y.addView(this.s, tzg.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(qo6.M0(2131752022, null));
        this.w.setOnClickListener(new i4b(this, b));
        this.r.addView(this.w, tzg.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(qo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new i4b(this, (byte) 2));
        addView(this.H, tzg.e(46, 46, 53));
        j0();
        u();
        P(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        q4b q4bVar = this.n;
        if (q4bVar == null) {
            return 0.0f;
        }
        if (q4bVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        q4b q4bVar2 = this.n;
        if (z) {
            actionModeFactor = q4bVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * q4bVar2.getVisibleFactor();
        }
        return (an.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(i5b i5bVar) {
        return (this.c.getX() + (i5bVar != null ? i5bVar.getTextStartX() : r1.getWidth() / 2.0f)) - an.M(18.0f);
    }

    public final float J(i5b i5bVar) {
        return this.c.getX() + (i5bVar != null ? i5bVar.getTextStartX() : r2.getWidth() / 2.0f) + (i5bVar != null ? i5bVar.getSideDrawablesSize() + i5bVar.getTextWidth() : 0) + an.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((eq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        t4b t4bVar = this.e;
        if (t4bVar == null || !this.R) {
            return;
        }
        this.R = false;
        t4bVar.f();
        this.l0.a(false, N());
        t();
        this.b.b(false, N());
        e38.e().k(e38.A4, new Object[0]);
    }

    public final boolean M() {
        return this.e != null && this.R;
    }

    public final boolean N() {
        return this.q0 && this.r0;
    }

    public final boolean O(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.H;
    }

    public void P(int i, float f, float f2, bg4 bg4Var) {
        if (i != 2) {
            t();
            return;
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.setAlpha(f);
            float f3 = (f * 0.5f) + 0.5f;
            this.w.setScaleX(f3);
            this.w.setScaleY(f3);
            this.w.setVisibility(this.J ? 8 : f > 0.0f ? 0 : 4);
        }
    }

    public final boolean Q() {
        TextView textView = this.x;
        return textView != null && textView.getVisibility() == 0;
    }

    public final /* synthetic */ void R(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent == null) {
                return;
            }
            if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                return;
            }
        }
        an.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
        if (this.i0 != null) {
            x(true);
            return true;
        }
        if (this.R || !this.Q) {
            return false;
        }
        y(true);
        return true;
    }

    public final void T() {
        ArrayList arrayList;
        s7 s7Var;
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.M;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            eq4 eq4Var = (eq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == eq4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                eq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(eq4Var);
                s7Var2.setOnClickListener(new n69(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, tzg.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(u4b u4bVar, t7 t7Var) {
        w4b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
            return;
        }
        if (menuOverlay.f(u4bVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.z();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.f();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = u4bVar;
        t7Var.a0 = false;
        menuOverlay.h(this, u4bVar, t7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        t4b t4bVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((t4bVar = this.d) == null || t4bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        w();
        t4b t4bVar2 = this.d;
        if (t4bVar2 != null) {
            t4bVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            an.J3(this.s);
        }
        t4b t4bVar3 = this.d;
        boolean z4 = (t4bVar3 == null || t4bVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        d93 d93Var = z4 ? d93.h : d93.f;
        bp0 bp0Var = this.k0;
        bp0Var.c = d93Var;
        bg4 bg4Var = bp0Var.h;
        if (bg4Var != null) {
            bg4Var.c = d93Var;
        }
        long j = z4 ? 380L : 220L;
        bp0Var.d = j;
        if (bg4Var != null) {
            bg4Var.d = j;
        }
        if (z2 && N()) {
            z3 = true;
        }
        bp0Var.a(true, z3);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eq4 eq4Var = (eq4) arrayList.get(size);
            if (eq4Var.h) {
                X(eq4Var);
                return;
            }
        }
    }

    public final void X(eq4 eq4Var) {
        if (eq4Var.h && this.M.remove(eq4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(eq4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        krd krdVar = this.a;
        if (!z) {
            this.s0 = ord.u0(ord.A6, krdVar);
        }
        if (!this.z0) {
            this.t0 = ord.u0(ord.s6, krdVar);
        }
        if (!this.A0) {
            this.u0 = ord.u0(ord.A6, krdVar);
        }
        this.v0 = ord.u0(ord.A6, krdVar);
        if (!this.B0) {
            this.w0 = ord.u0(ord.c6, krdVar);
        }
        this.x0 = ord.u0(ord.c6, krdVar);
    }

    public final void Z(int i, boolean z) {
        String E = qo6.E(i, ' ');
        B();
        this.f.c(E, z && N() && this.R, true);
    }

    @Override // qf7
    public final boolean a() {
        return false;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        this.i0 = w4bVar;
        this.j0 = t7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        s();
        invalidate();
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = an.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = an.M(23.0f);
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        w4b w4bVar;
        float f3;
        q4b q4bVar;
        this.q0 = this.r0;
        int M = an.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            j4b j4bVar = this.b;
            if (j4bVar.getVisibility() == 0 && j4bVar.getAlpha() > 0.0f) {
                float width = (j4bVar.getWidth() / 2.0f) + j4bVar.getX();
                float height = (j4bVar.getHeight() / 2.0f) + j4bVar.getY();
                float scaleX = j4bVar.getScaleX() * (j4bVar.getWidth() / 2.0f);
                float scaleY = j4bVar.getScaleY() * (j4bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (j4bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (q4bVar = this.n) != null && q4bVar.c == p4b.a && q4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        m4b m4bVar = this.c;
        Runnable runnable = m4bVar.h;
        int[] iArr = m4bVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = m4bVar.getVisibility() == 0 ? m4bVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                i5b i5bVar = m4bVar.a[i];
                if (i5bVar != null && i5bVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = i5bVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(i5bVar) * alpha2) + f6;
                        f7 = (J(i5bVar) * alpha2) + f7;
                    }
                    i++;
                    f4 = f3;
                }
                f3 = f4;
                i++;
                f4 = f3;
            }
            f2 = f4;
            float min = Math.min(1.0f, f5) * alpha;
            if (f5 > 0.0f && min > 0.0f) {
                RectF rectF = this.I0;
                c(null, rectF);
                float f8 = f6 / f5;
                rectF.left = f8;
                float f9 = f7 / f5;
                rectF.right = f9;
                this.W.setBounds(((int) f8) - M, ((int) rectF.top) - M, ((int) f9) + M, ((int) rectF.bottom) + M);
                eo0 eo0Var = this.W;
                w4b w4bVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((w4bVar2 != null && this.j0 == null) && w4bVar2 != null && w4bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                eo0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float z2 = z(rectF2);
            t7 t7Var = this.j0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z = true;
            }
            if (z2 > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                eo0 eo0Var2 = this.T;
                int i3 = (int) (z2 * f * this.J0);
                if (z && (w4bVar = this.i0) != null && w4bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                eo0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(e38.d4);
                this.V.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view == this.d && (t7Var = this.j0) != null && t7Var.getParent() == this.d) {
            return false;
        }
        if (view == this.c && this.i0 != null && this.j0 == null) {
            return false;
        }
        if (view != this.r || getSearchFactor() >= 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        RectF rectF = this.H0;
        z(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // v66
    public final void e(t66 t66Var) {
        q4b q4bVar;
        if (this.S != null) {
            j4b j4bVar = this.b;
            if (j4bVar.getVisibility() == 0 && j4bVar.getAlpha() > 0.0f) {
                r(j4bVar, t66Var);
            }
        }
        if (this.U != null && (q4bVar = this.n) != null && q4bVar.c == p4b.a && q4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, t66Var);
        }
        eo0 eo0Var = this.T;
        RectF rectF = this.L0;
        if (eo0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t66Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t66Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof eo0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((eo0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                t66Var.a(this.K0);
            }
        }
    }

    @Override // qf7
    public final boolean f() {
        return true;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i, Runnable runnable) {
        m4b m4bVar = this.c;
        m4bVar.h = runnable;
        invalidate();
        if (m4bVar.n == i && m4bVar.r[0] == i) {
            return;
        }
        m4bVar.n = i;
        m4bVar.a(0);
        m4bVar.requestLayout();
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public t4b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public ip getActionModeTitle() {
        B();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // qf7
    public int getButtonsGlassBackgroundColor() {
        wn0 wn0Var = this.f0;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        if (wn0Var != null) {
            return wn0Var.l();
        }
        return 0;
    }

    @Override // qf7
    public wn0 getButtonsGlassColorProvider() {
        wn0 wn0Var = this.f0;
        return wn0Var != null ? wn0Var : this.e0;
    }

    public q4b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public t4b getMenu() {
        return this.d;
    }

    @Override // qf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public wn0 getMenuGlassColorProvider() {
        wn0 wn0Var = this.C0;
        return wn0Var != null ? wn0Var : this.e0;
    }

    @Override // qf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public int getMenuMaxHeight() {
        return 0;
    }

    public w4b getMenuOverlay() {
        ihe iheVar = this.h0;
        if (iheVar != null) {
            return (w4b) iheVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // qf7
    public krd getMenuResourcesProvider() {
        return this.a;
    }

    @Override // qf7
    public int getMenuRise() {
        return 0;
    }

    @Override // qf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public View getMenuView() {
        i5b i5bVar;
        return (this.i0 == null || this.j0 != null || (i5bVar = this.c.a[0]) == null) ? this.d : i5bVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // qf7
    public w4b getOpenMenuOverlay() {
        return this.i0;
    }

    public float getSearchFactor() {
        return this.k0.e;
    }

    public EditTextBoldCursor getSearchField() {
        F();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public i5b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        i5b i5bVar = this.c.a[0];
        CharSequence text = i5bVar != null ? i5bVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        m4b m4bVar = this.c;
        m4bVar.c(0);
        return m4bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public i5b getTitleTextView() {
        return this.c.a[0];
    }

    public i5b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // qf7
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            an.x1(n7Var);
        }
        this.l0.a(true, N());
        t();
        this.b.b(true, N());
        e38.e().k(e38.A4, new Object[0]);
    }

    @Override // qf7
    public final boolean i() {
        return false;
    }

    public final void i0() {
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        eo0 eo0Var2 = this.W;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        invalidate();
        w4b w4bVar = this.i0;
        if (w4bVar != null) {
            w4bVar.invalidate();
        }
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        n7 n7Var = this.s;
        int i = ord.A6;
        krd krdVar = this.a;
        n7Var.setTextColor(ord.u0(i, krdVar));
        this.x.setTextColor(ord.u0(i, krdVar));
        this.s.setHintTextColor(ord.u0(ord.B6, krdVar));
        this.s.setCursorColor(ord.u0(i, krdVar));
        this.s.setHighlightColor(ord.u0(ord.fg, krdVar));
        this.s.setHandlesColor(ord.u0(ord.gg, krdVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(ord.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(ord.d0(this.w0, 1, -1));
    }

    @Override // qf7
    public final boolean k() {
        return false;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        go0 go0Var = this.E0;
        if (go0Var == null) {
            go0Var = this.d0;
        }
        if (go0Var == null) {
            return null;
        }
        eo0 c = go0Var.c(w4bVar, null, false);
        c.q(this.e0);
        g19.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        e38.e().b(this, e38.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        e38.e().n(this, e38.w4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int h;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Q0 > 0.0f) {
            s();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    h = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        h = g19.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (g19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (g19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, h22, measuredWidth + i5, measuredHeight + h22);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i8 = rowTop + rowHeight + this.p0;
        j4b j4bVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) j4bVar.b) != null;
        int M = ((rowHeight - an.M(46.0f)) / 2) + rowTop;
        f0(j4bVar, an.M(6.0f), M, 0);
        t4b t4bVar = this.d;
        int i11 = 8;
        float targetPillWidth = (t4bVar == null || t4bVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float G = G(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i12);
            if (O(childAt)) {
                i4 = childCount;
                i5 = i12;
                iArr = iArr3;
                i6 = i9;
                i7 = i10;
            } else {
                i7 = i10;
                if (childAt.getVisibility() == i11) {
                    i4 = childCount;
                    i5 = i12;
                    iArr = iArr3;
                    i6 = i9;
                } else {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    i6 = i9;
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                    if (layoutParams.width == -1 || !(absoluteGravity == 3 || absoluteGravity == 5)) {
                        i4 = childCount;
                        i5 = i12;
                        iArr = iArr3;
                    } else {
                        i4 = childCount;
                        iArr = iArr3;
                        i5 = i12;
                        measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), 0);
                        int i13 = absoluteGravity == 3 ? i6 : i7;
                        iArr[i13] = qz6.d(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
                    }
                }
            }
            i12 = i5 + 1;
            i10 = i7;
            childCount = i4;
            i9 = i6;
            iArr2 = iArr;
            i11 = 8;
        }
        int[] iArr4 = iArr2;
        int i14 = i9;
        int i15 = i10;
        int max = Math.max(z ? an.M(64.0f) : an.M(18.0f), iArr4[i14]);
        int max2 = Math.max((targetPillWidth > 0.0f || G > 0.0f) ? ((int) (targetPillWidth + G)) + an.M(18.0f) : an.M(18.0f), iArr4[i15]);
        m4b m4bVar = this.c;
        if (m4bVar.e != max || m4bVar.f != max2) {
            m4bVar.e = max;
            m4bVar.f = max2;
            m4bVar.requestLayout();
        }
        f0(m4bVar, i14, rowTop, i14);
        m4bVar.getLayoutParams().height = rowHeight;
        t4b t4bVar2 = this.d;
        if (t4bVar2 != null) {
            f0(t4bVar2, i14, rowTop, an.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        t4b t4bVar3 = this.e;
        if (t4bVar3 != null) {
            f0(t4bVar3, i14, rowTop, an.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            t4b t4bVar4 = this.e;
            int M2 = an.M(18.0f) + ((int) (t4bVar4 != null ? t4bVar4.getTargetPillWidth() : 0.0f));
            ip ipVar = this.h;
            int i16 = (ipVar == null || ipVar.getTag() == null) ? 0 : i15;
            ip ipVar2 = this.f;
            if (i16 != 0) {
                int i17 = (rowHeight / 2) + rowTop;
                f0(ipVar2, an.M(66.0f), i17 - an.M(22.0f), M2);
                this.f.getLayoutParams().height = an.M(22.0f);
                f0(this.h, an.M(66.0f), an.M(1.0f) + i17, M2);
                this.h.getLayoutParams().height = an.M(18.0f);
            } else {
                f0(ipVar2, an.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            f0(frameLayout, (int) getSearchPillLeft(), M, an.M(6.0f) + (this.J ? an.M(52.0f) : 0));
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f = 6.0f;
            i3 = 0;
            f0(imageView, 0, M, an.M(6.0f));
        } else {
            i3 = 0;
            f = 6.0f;
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            f0(q4bVar, i3, M, an.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, t66 t66Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        t66Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        q4b q4bVar = this.n;
        if (q4bVar.c == p4b.a) {
            f = 0.6f;
        } else {
            visibleFactor = q4bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = an.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            V1 *= an.V1(1.0f, Math.min(1.0f, this.R0 / an.M(46.0f)), this.Q0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(an.V1(0.0f, this.S0 - ((getRowHeight() - r2) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.n0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        t();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        setBackButtonDrawable(i != 0 ? getContext().getDrawable(i).mutate() : null);
    }

    public void setBackButtonImageAnimated(int i) {
        Drawable mutate = getContext().getDrawable(i).mutate();
        j4b j4bVar = this.b;
        Drawable drawable = (Drawable) j4bVar.b;
        boolean z = drawable != null;
        bg4 bg4Var = (bg4) j4bVar.f;
        if (drawable == null || !((n4b) j4bVar.h).N()) {
            j4bVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) j4bVar.b;
            j4bVar.c(mutate);
            j4bVar.c = drawable2;
            bg4Var.c(0.0f);
            bg4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        t();
        requestLayout();
    }

    public void setButtonsGlass(go0 go0Var) {
        this.g0 = go0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(wn0 wn0Var) {
        this.f0 = wn0Var;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.q(wn0Var);
            this.T.q(wn0Var);
            this.U.q(wn0Var);
            this.V.q(wn0Var);
        }
        eo0 eo0Var2 = this.W;
        if (eo0Var2 != null) {
            eo0Var2.q(wn0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.setEnabled(z);
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            q4bVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.p0 != i) {
            this.p0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O0 = z;
    }

    public void setMenuGlassColorProvider(wn0 wn0Var) {
        this.C0 = wn0Var;
    }

    @Override // qf7
    public void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.F0;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(ihe iheVar) {
        this.h0 = iheVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.J0 == f) {
            return;
        }
        this.J0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.G0 != i) {
            this.G0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof k4b)) {
            po6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.I;
        if (callback != null && callback != view) {
            ((wt9) ((k4b) callback)).setSearchCloseMorph(0.0f);
            a0(this.I, 1.0f);
        }
        this.I = view;
        t();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        F();
        this.x.setText(charSequence);
        this.x.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        u();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.O = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.P = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchFilter(eq4 eq4Var) {
        F();
        this.M.add(eq4Var);
        T();
    }

    public void setSearchItem(u4b u4bVar) {
        if (u4bVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = u4bVar;
    }

    public void setStatusBarInset(int i) {
        if (this.M0 != i) {
            this.M0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.e(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        m4b m4bVar = this.c;
        i5b i5bVar = m4bVar.b;
        if (i5bVar == null || i5bVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(m4bVar.d, charSequence)) {
            if (TextUtils.equals(m4bVar.d, charSequence)) {
                return;
            }
            m4bVar.e(charSequence);
            return;
        }
        m4bVar.d = charSequence;
        i5b i5bVar2 = m4bVar.c;
        if (i5bVar2 == null) {
            i5bVar2 = m4bVar.b();
            m4bVar.c = i5bVar2;
        }
        i5b i5bVar3 = m4bVar.b;
        m4bVar.b = i5bVar2;
        m4bVar.c = i5bVar3;
        i5bVar2.animate().cancel();
        m4bVar.b.l(charSequence, false);
        m4bVar.b.setVisibility(0);
        m4bVar.b.setAlpha(0.0f);
        m4bVar.b.setTranslationY(an.M(6.0f));
        ViewPropertyAnimator duration = m4bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        d93 d93Var = d93.h;
        duration.setInterpolator(d93Var).start();
        i5bVar3.animate().cancel();
        i5bVar3.animate().alpha(0.0f).translationY(-an.M(6.0f)).setDuration(380L).setInterpolator(d93Var).withEndAction(new l4b(i5bVar3, (byte) 0)).start();
        m4bVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        m4b m4bVar = this.c;
        m4bVar.c(0);
        i5b[] i5bVarArr = m4bVar.a;
        i5b i5bVar = i5bVarArr[1];
        if (i5bVar != null) {
            i5bVar.animate().cancel();
            i5bVarArr[1].setVisibility(8);
        }
        i5bVarArr[0].animate().cancel();
        i5bVarArr[0].setAlpha(1.0f);
        i5bVarArr[0].setTranslationY(0.0f);
        i5bVarArr[0].k(charSequence);
        i5bVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        m4bVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.y0 = true;
        this.s0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            C();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.P0 != f) {
            this.P0 = f;
            t();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f = 1.0f - actionModeFactor;
        float f2 = searchFactor * f;
        float f3 = (1.0f - searchFactor) * f;
        float f4 = this.P0 * f3;
        float V1 = an.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        m4b m4bVar = this.c;
        a0(m4bVar, f4);
        m4bVar.setScaleX(V1);
        m4bVar.setScaleY(V1);
        s();
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.setTranslationX(-G(false));
            a0(this.d, f3);
            float V12 = an.V1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - an.M(19.0f));
            this.d.setPivotY(r10.getHeight() / 2.0f);
            this.d.setScaleX(V12);
            this.d.setScaleY(V12);
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    float f5 = this.J ? f2 : 0.0f;
                    ((wt9) ((k4b) childAt)).setSearchCloseMorph(f5);
                    if (this.J) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        t4b t4bVar2 = this.e;
        if (t4bVar2 != null) {
            a0(t4bVar2, actionModeFactor);
            float V13 = an.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - an.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        ip ipVar = this.f;
        if (ipVar != null) {
            a0(ipVar, actionModeFactor);
            this.f.setTranslationX((-an.M(16.0f)) * f);
        }
        ip ipVar2 = this.h;
        if (ipVar2 != null) {
            a0(ipVar2, actionModeFactor);
            this.h.setTranslationX((-an.M(16.0f)) * f);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            float f6 = this.J ? f2 : 0.0f;
            a0(imageView, f6);
            this.H.setScaleX(an.V1(0.5f, 1.0f, f6));
            this.H.setScaleY(an.V1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f2);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        j4b j4bVar = this.b;
        if (((Drawable) j4bVar.b) != null) {
            j4bVar.setVisibility(0);
            j4bVar.setAlpha(1.0f);
            j4bVar.setScaleX(1.0f);
            j4bVar.setScaleY(1.0f);
        } else {
            j4bVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            j4bVar.setAlpha(actionModeFactor);
            j4bVar.setScaleX(an.V1(0.6f, 1.0f, actionModeFactor));
            j4bVar.setScaleY(an.V1(0.6f, 1.0f, actionModeFactor));
        }
        j4bVar.invalidate();
        invalidate();
    }

    public final void u() {
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (Q() && (searchListener == null || searchListener.m())) || K() || (searchListener != null && searchListener.d());
        this.m0.a(z, N() && this.Q);
        this.w.setEnabled(z);
    }

    @Override // hrd
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.h();
        }
        t4b t4bVar2 = this.e;
        if (t4bVar2 != null) {
            t4bVar2.h();
        }
        ip ipVar = this.f;
        if (ipVar != null) {
            ipVar.setTextColor(this.v0);
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            q4bVar.d();
        }
        ip ipVar2 = this.h;
        if (ipVar2 != null) {
            ipVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            j0();
        }
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.T;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.W;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            u();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void w() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((eq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        w4b w4bVar = this.i0;
        if (w4bVar != null) {
            w4bVar.a(z);
        }
    }

    public final void y(boolean z) {
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    an.x1(this.s);
                }
                t4b t4bVar = this.d;
                boolean z2 = (t4bVar == null || t4bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                d93 d93Var = z2 ? d93.h : d93.f;
                bp0 bp0Var = this.k0;
                bp0Var.c = d93Var;
                bg4 bg4Var = bp0Var.h;
                if (bg4Var != null) {
                    bg4Var.c = d93Var;
                }
                long j = z2 ? 380L : 220L;
                bp0Var.d = j;
                if (bg4Var != null) {
                    bg4Var.d = j;
                }
                bp0Var.a(false, N());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((eq4) arrayList.get(i)).h) {
                            searchListener.j((eq4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                w();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float z(RectF rectF) {
        float f;
        float f2;
        float f3;
        int M = an.M(6.0f);
        float M2 = an.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        t4b t4bVar = this.d;
        float pillWidth = (t4bVar == null || t4bVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        t4b t4bVar2 = this.e;
        float pillWidth2 = t4bVar2 != null ? t4bVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * an.M(12.0f);
                float V1 = an.V1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, ((getWidth() - M) - (this.J ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + V1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = an.V1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float V12 = an.V1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - G(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float d = de9.d(1.0f, V12, M2, (width - max) / 2.0f);
            float f11 = f10 - d;
            width = f10 + d;
            float f12 = M2 * V12;
            float f13 = rowHeight - f12;
            f3 = rowHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(an.V1(max, getSearchPillLeft(), f5), an.V1(f2, f8, f5), an.V1(width, getWidth() - M, f5), an.V1(f3, f9, f5));
        return an.V1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    @Override // qf7
    public View getMenuHostView() {
        return this;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
