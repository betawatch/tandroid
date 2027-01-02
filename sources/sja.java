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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class sja extends FrameLayout implements s84, fq7, xue, o37, rv5 {
    public boolean A0;
    public boolean B0;
    public rm0 C0;
    public boolean D0;
    public bn0 E0;
    public l25 F0;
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
    public zja N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public zm0 S;
    public int S0;
    public zm0 T;
    public zm0 U;
    public zm0 V;
    public zm0 W;
    public final ave a;
    public boolean a0;
    public final pja b;
    public final un b0;
    public final rja c;
    public float c0;
    public yja d;
    public bn0 d0;
    public yja e;
    public en0 e0;
    public xo f;
    public rm0 f0;
    public bn0 g0;
    public xo h;
    public pjf h0;
    public bka i0;
    public t7 j0;
    public final wn0 k0;
    public final wn0 l0;
    public final wn0 m0;
    public vja n;
    public e6 n0;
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

    public sja(Context context, ave aveVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        q33 q33Var = q33.h;
        this.b0 = new un(this, 0L, 380L, q33Var);
        this.c0 = -1.0f;
        this.k0 = new wn0(0, this, q33Var, 380L, false);
        this.l0 = new wn0(1, this, q33Var, 380L, false);
        this.m0 = new wn0(2, this, q33Var, 250L, false);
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
        this.a = aveVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        rja rjaVar = new rja(this, context);
        this.c = rjaVar;
        addView(rjaVar, f2i.e(-1, -2, 51));
        pja pjaVar = new pja(this, context);
        this.b = pjaVar;
        pjaVar.setVisibility(8);
        pjaVar.setContentDescription(md6.M0(2131754874, null));
        pjaVar.setOnClickListener(new oja(this, (byte) 0));
        addView(pjaVar, f2i.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void a0(View view, float f) {
        view.setAlpha(f);
        view.setVisibility(f > 0.0f ? 0 : 4);
    }

    public static void e0(View view, int i, int i2, int i3) {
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
        return i >= 0 ? i : pm.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p7 getSearchListener() {
        zja zjaVar = this.N;
        if (zjaVar != null) {
            return zjaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return pm.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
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
        marginLayoutParams.rightMargin = pm.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.J || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = pm.M(6.0f);
        float M2 = pm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.I;
        if (view == null || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            ed9 ed9Var = (ed9) view;
            float M3 = pm.M(6.0f);
            rectF.set(M3, M3, ed9Var.getWidth() - r0, ed9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(pm.V1(rectF.left, f, actionModeFactor), pm.V1(rectF.top, rowHeight - M2, actionModeFactor), pm.V1(rectF.right, width, actionModeFactor), pm.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final yja B() {
        if (this.e == null) {
            yja yjaVar = new yja(getContext(), this, true);
            this.e = yjaVar;
            View view = this.b;
            addView(yjaVar, indexOfChild(view), f2i.e(-2, -2, 53));
            xo xoVar = new xo(getContext(), true, true, true);
            this.f = xoVar;
            xoVar.setTextSize(pm.M(18.0f));
            this.f.setTypeface(pm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, q33.h);
            addView(this.f, indexOfChild(view), f2i.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        bn0 bn0Var = this.g0;
        if (bn0Var == null) {
            bn0Var = this.d0;
        }
        if (bn0Var == null) {
            return;
        }
        rm0 rm0Var = this.f0;
        if (rm0Var == null) {
            rm0Var = this.e0;
        }
        zm0 zm0Var = null;
        zm0 c = bn0Var.c(this, null, false);
        c.q(rm0Var);
        qm8.s(c, pm.M(23.0f), 6.0f);
        this.S = c;
        zm0 c2 = bn0Var.c(this, null, false);
        c2.q(rm0Var);
        qm8.s(c2, pm.M(23.0f), 6.0f);
        this.T = c2;
        zm0 c3 = bn0Var.c(this, null, false);
        c3.q(rm0Var);
        qm8.s(c3, pm.M(23.0f), 6.0f);
        this.U = c3;
        zm0 c4 = bn0Var.c(this, null, false);
        c4.q(rm0Var);
        qm8.s(c4, pm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            zm0Var = bn0Var.c(this, null, false);
            zm0Var.q(rm0Var);
            qm8.s(zm0Var, pm.M(23.0f), 6.0f);
        }
        this.W = zm0Var;
        this.c0 = pm.M(23.0f);
        invalidate();
    }

    public final vja D(int i, String str, uja ujaVar, tja tjaVar) {
        sja sjaVar;
        if (this.n == null) {
            Context context = getContext();
            if (ujaVar == null) {
                ujaVar = (uja) oqg.h.a();
            }
            uja ujaVar2 = ujaVar;
            if (tjaVar == null) {
                tjaVar = (tja) oqg.i.a();
            }
            sjaVar = this;
            vja vjaVar = new vja(context, sjaVar, i, str, ujaVar2, tjaVar);
            sjaVar.n = vjaVar;
            sjaVar.addView(vjaVar, sjaVar.indexOfChild(sjaVar.b), f2i.e(-2, 46, 53));
            sjaVar.t();
        } else {
            sjaVar = this;
        }
        return sjaVar.n;
    }

    public final yja E() {
        if (this.d == null) {
            yja yjaVar = new yja(getContext(), this, false);
            this.d = yjaVar;
            addView(yjaVar, indexOfChild(this.b), f2i.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), f2i.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, f2i.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, f2i.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, pm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, f2i.o(-2, -1));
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
        this.s.setCursorSize(pm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new u6(this, (byte) 27));
        this.s.addTextChangedListener(new jx4(this, (byte) 28));
        this.y.addView(this.s, f2i.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(md6.M0(2131752022, null));
        this.w.setOnClickListener(new oja(this, b));
        this.r.addView(this.w, f2i.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(md6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new oja(this, (byte) 2));
        addView(this.H, f2i.e(46, 46, 53));
        j0();
        u();
        K(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        vja vjaVar = this.n;
        if (vjaVar == null) {
            return 0.0f;
        }
        if (vjaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        vja vjaVar2 = this.n;
        if (z) {
            actionModeFactor = vjaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * vjaVar2.getVisibleFactor();
        }
        return (pm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(nka nkaVar) {
        return (this.c.getX() + (nkaVar != null ? nkaVar.getTextStartX() : r1.getWidth() / 2.0f)) - pm.M(18.0f);
    }

    public final float J(nka nkaVar) {
        return this.c.getX() + (nkaVar != null ? nkaVar.getTextStartX() : r2.getWidth() / 2.0f) + (nkaVar != null ? nkaVar.getSideDrawablesSize() + nkaVar.getTextWidth() : 0) + pm.M(18.0f);
    }

    @Override // s84
    public void K(int i, float f, float f2, t84 t84Var) {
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

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ei4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        yja yjaVar = this.e;
        if (yjaVar == null || !this.R) {
            return;
        }
        this.R = false;
        yjaVar.f();
        this.l0.a(false, O());
        t();
        this.b.b(false, O());
        jq7.e().k(jq7.A4, new Object[0]);
    }

    public final boolean N() {
        return this.e != null && this.R;
    }

    public final boolean O() {
        return this.q0 && this.r0;
    }

    public final boolean P(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.H;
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
        pm.x1(this.s);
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
            ei4 ei4Var = (ei4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == ei4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                ei4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(ei4Var);
                s7Var2.setOnClickListener(new pr8(this, s7Var2, (byte) 14));
                this.L.addView(s7Var2, i, f2i.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(zja zjaVar, t7 t7Var) {
        bka menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.V(null, null);
            return;
        }
        if (menuOverlay.f(zjaVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.A();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.n();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = zjaVar;
        t7Var.a0 = false;
        menuOverlay.h(this, zjaVar, t7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        yja yjaVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((yjaVar = this.d) == null || yjaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        w();
        yja yjaVar2 = this.d;
        if (yjaVar2 != null) {
            yjaVar2.f();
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
            pm.J3(this.s);
        }
        yja yjaVar3 = this.d;
        boolean z4 = (yjaVar3 == null || yjaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        q33 q33Var = z4 ? q33.h : q33.f;
        wn0 wn0Var = this.k0;
        wn0Var.c = q33Var;
        t84 t84Var = wn0Var.h;
        if (t84Var != null) {
            t84Var.c = q33Var;
        }
        long j = z4 ? 380L : 220L;
        wn0Var.d = j;
        if (t84Var != null) {
            t84Var.d = j;
        }
        if (z2 && O()) {
            z3 = true;
        }
        wn0Var.a(true, z3);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ei4 ei4Var = (ei4) arrayList.get(size);
            if (ei4Var.h) {
                X(ei4Var);
                return;
            }
        }
    }

    public final void X(ei4 ei4Var) {
        if (ei4Var.h && this.M.remove(ei4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(ei4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        ave aveVar = this.a;
        if (!z) {
            this.s0 = eve.u0(eve.A6, aveVar);
        }
        if (!this.z0) {
            this.t0 = eve.u0(eve.s6, aveVar);
        }
        if (!this.A0) {
            this.u0 = eve.u0(eve.A6, aveVar);
        }
        this.v0 = eve.u0(eve.A6, aveVar);
        if (!this.B0) {
            this.w0 = eve.u0(eve.c6, aveVar);
        }
        this.x0 = eve.u0(eve.c6, aveVar);
    }

    public final void Z(int i, boolean z) {
        String E = md6.E(i, ' ');
        B();
        this.f.c(E, z && O() && this.R, true);
    }

    @Override // o37
    public final boolean a() {
        return false;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        this.i0 = bkaVar;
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

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = pm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = pm.M(23.0f);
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

    @Override // o37
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        bka bkaVar;
        float f3;
        vja vjaVar;
        this.q0 = this.r0;
        int M = pm.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            pja pjaVar = this.b;
            if (pjaVar.getVisibility() == 0 && pjaVar.getAlpha() > 0.0f) {
                float width = (pjaVar.getWidth() / 2.0f) + pjaVar.getX();
                float height = (pjaVar.getHeight() / 2.0f) + pjaVar.getY();
                float scaleX = pjaVar.getScaleX() * (pjaVar.getWidth() / 2.0f);
                float scaleY = pjaVar.getScaleY() * (pjaVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (pjaVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (vjaVar = this.n) != null && vjaVar.c == uja.a && vjaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        rja rjaVar = this.c;
        Runnable runnable = rjaVar.h;
        int[] iArr = rjaVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = rjaVar.getVisibility() == 0 ? rjaVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                nka nkaVar = rjaVar.a[i];
                if (nkaVar != null && nkaVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = nkaVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(nkaVar) * alpha2) + f6;
                        f7 = (J(nkaVar) * alpha2) + f7;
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
                zm0 zm0Var = this.W;
                bka bkaVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((bkaVar2 != null && this.j0 == null) && bkaVar2 != null && bkaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                zm0Var.setAlpha(i2);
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
                zm0 zm0Var2 = this.T;
                int i3 = (int) (z2 * f * this.J0);
                if (z && (bkaVar = this.i0) != null && bkaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                zm0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(jq7.d4);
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

    @Override // rv5
    public final void e(pv5 pv5Var) {
        vja vjaVar;
        if (this.S != null) {
            pja pjaVar = this.b;
            if (pjaVar.getVisibility() == 0 && pjaVar.getAlpha() > 0.0f) {
                r(pjaVar, pv5Var);
            }
        }
        if (this.U != null && (vjaVar = this.n) != null && vjaVar.c == uja.a && vjaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, pv5Var);
        }
        zm0 zm0Var = this.T;
        RectF rectF = this.L0;
        if (zm0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            pv5Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            pv5Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof zm0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((zm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                pv5Var.a(this.K0);
            }
        }
    }

    @Override // o37
    public final boolean f() {
        return true;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i, Runnable runnable) {
        rja rjaVar = this.c;
        rjaVar.h = runnable;
        invalidate();
        if (rjaVar.n == i && rjaVar.r[0] == i) {
            return;
        }
        rjaVar.n = i;
        rjaVar.a(0);
        rjaVar.requestLayout();
    }

    public e6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public yja getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public xo getActionModeTitle() {
        B();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // o37
    public int getButtonsGlassBackgroundColor() {
        rm0 rm0Var = this.f0;
        if (rm0Var == null) {
            rm0Var = this.e0;
        }
        if (rm0Var != null) {
            return rm0Var.m();
        }
        return 0;
    }

    @Override // o37
    public rm0 getButtonsGlassColorProvider() {
        rm0 rm0Var = this.f0;
        return rm0Var != null ? rm0Var : this.e0;
    }

    public vja getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public yja getMenu() {
        return this.d;
    }

    @Override // o37
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // o37
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public rm0 getMenuGlassColorProvider() {
        rm0 rm0Var = this.C0;
        return rm0Var != null ? rm0Var : this.e0;
    }

    @Override // o37
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public int getMenuMaxHeight() {
        return 0;
    }

    public bka getMenuOverlay() {
        pjf pjfVar = this.h0;
        if (pjfVar != null) {
            return (bka) pjfVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // o37
    public ave getMenuResourcesProvider() {
        return this.a;
    }

    @Override // o37
    public int getMenuRise() {
        return 0;
    }

    @Override // o37
    public int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public View getMenuView() {
        nka nkaVar;
        return (this.i0 == null || this.j0 != null || (nkaVar = this.c.a[0]) == null) ? this.d : nkaVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // o37
    public bka getOpenMenuOverlay() {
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

    public nka getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        nka nkaVar = this.c.a[0];
        CharSequence text = nkaVar != null ? nkaVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        rja rjaVar = this.c;
        rjaVar.c(0);
        return rjaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public nka getTitleTextView() {
        return this.c.a[0];
    }

    public nka getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // o37
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        yja yjaVar = this.d;
        if (yjaVar != null) {
            yjaVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            pm.x1(n7Var);
        }
        this.l0.a(true, O());
        t();
        this.b.b(true, O());
        jq7.e().k(jq7.A4, new Object[0]);
    }

    @Override // o37
    public final boolean i() {
        return false;
    }

    public final void i0() {
        zm0 zm0Var = this.S;
        if (zm0Var != null) {
            zm0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        zm0 zm0Var2 = this.W;
        if (zm0Var2 != null) {
            zm0Var2.updateColors();
        }
        invalidate();
        bka bkaVar = this.i0;
        if (bkaVar != null) {
            bkaVar.invalidate();
        }
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        n7 n7Var = this.s;
        int i = eve.A6;
        ave aveVar = this.a;
        n7Var.setTextColor(eve.u0(i, aveVar));
        this.x.setTextColor(eve.u0(i, aveVar));
        this.s.setHintTextColor(eve.u0(eve.B6, aveVar));
        this.s.setCursorColor(eve.u0(i, aveVar));
        this.s.setHighlightColor(eve.u0(eve.fg, aveVar));
        this.s.setHandlesColor(eve.u0(eve.gg, aveVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(eve.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(eve.d0(this.w0, 1, -1));
    }

    @Override // o37
    public final boolean k() {
        return false;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        bn0 bn0Var = this.E0;
        if (bn0Var == null) {
            bn0Var = this.d0;
        }
        if (bn0Var == null) {
            return null;
        }
        zm0 c = bn0Var.c(bkaVar, null, false);
        c.q(this.e0);
        qm8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        jq7.e().b(this, jq7.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        jq7.e().n(this, jq7.w4);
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
            if (!P(childAt) && childAt.getVisibility() != 8) {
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
                        h = qm8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (qm8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (qm8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        pja pjaVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) pjaVar.b) != null;
        int M = ((rowHeight - pm.M(46.0f)) / 2) + rowTop;
        e0(pjaVar, pm.M(6.0f), M, 0);
        yja yjaVar = this.d;
        int i11 = 8;
        float targetPillWidth = (yjaVar == null || yjaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float G = G(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i12);
            if (P(childAt)) {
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
                        iArr[i13] = tm6.g(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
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
        int max = Math.max(z ? pm.M(64.0f) : pm.M(18.0f), iArr4[i14]);
        int max2 = Math.max((targetPillWidth > 0.0f || G > 0.0f) ? ((int) (targetPillWidth + G)) + pm.M(18.0f) : pm.M(18.0f), iArr4[i15]);
        rja rjaVar = this.c;
        if (rjaVar.e != max || rjaVar.f != max2) {
            rjaVar.e = max;
            rjaVar.f = max2;
            rjaVar.requestLayout();
        }
        e0(rjaVar, i14, rowTop, i14);
        rjaVar.getLayoutParams().height = rowHeight;
        yja yjaVar2 = this.d;
        if (yjaVar2 != null) {
            e0(yjaVar2, i14, rowTop, pm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        yja yjaVar3 = this.e;
        if (yjaVar3 != null) {
            e0(yjaVar3, i14, rowTop, pm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            yja yjaVar4 = this.e;
            int M2 = pm.M(18.0f) + ((int) (yjaVar4 != null ? yjaVar4.getTargetPillWidth() : 0.0f));
            xo xoVar = this.h;
            int i16 = (xoVar == null || xoVar.getTag() == null) ? 0 : i15;
            xo xoVar2 = this.f;
            if (i16 != 0) {
                int i17 = (rowHeight / 2) + rowTop;
                e0(xoVar2, pm.M(66.0f), i17 - pm.M(22.0f), M2);
                this.f.getLayoutParams().height = pm.M(22.0f);
                e0(this.h, pm.M(66.0f), pm.M(1.0f) + i17, M2);
                this.h.getLayoutParams().height = pm.M(18.0f);
            } else {
                e0(xoVar2, pm.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            e0(frameLayout, (int) getSearchPillLeft(), M, pm.M(6.0f) + (this.J ? pm.M(52.0f) : 0));
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f = 6.0f;
            i3 = 0;
            e0(imageView, 0, M, pm.M(6.0f));
        } else {
            i3 = 0;
            f = 6.0f;
        }
        vja vjaVar = this.n;
        if (vjaVar != null) {
            e0(vjaVar, i3, M, pm.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, pv5 pv5Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        pv5Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        vja vjaVar = this.n;
        if (vjaVar.c == uja.a) {
            f = 0.6f;
        } else {
            visibleFactor = vjaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = pm.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            V1 *= pm.V1(1.0f, Math.min(1.0f, this.R0 / pm.M(46.0f)), this.Q0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(pm.V1(0.0f, this.S0 - ((getRowHeight() - r2) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(e6 e6Var) {
        this.n0 = e6Var;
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
        pja pjaVar = this.b;
        Drawable drawable = (Drawable) pjaVar.b;
        boolean z = drawable != null;
        t84 t84Var = (t84) pjaVar.f;
        if (drawable == null || !((sja) pjaVar.h).O()) {
            pjaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) pjaVar.b;
            pjaVar.c(mutate);
            pjaVar.c = drawable2;
            t84Var.c(0.0f);
            t84Var.a(1.0f);
        }
        if (z) {
            return;
        }
        t();
        requestLayout();
    }

    public void setButtonsGlass(bn0 bn0Var) {
        this.g0 = bn0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(rm0 rm0Var) {
        this.f0 = rm0Var;
        if (rm0Var == null) {
            rm0Var = this.e0;
        }
        zm0 zm0Var = this.S;
        if (zm0Var != null) {
            zm0Var.q(rm0Var);
            this.T.q(rm0Var);
            this.U.q(rm0Var);
            this.V.q(rm0Var);
        }
        zm0 zm0Var2 = this.W;
        if (zm0Var2 != null) {
            zm0Var2.q(rm0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        yja yjaVar = this.d;
        if (yjaVar != null) {
            yjaVar.setEnabled(z);
        }
        vja vjaVar = this.n;
        if (vjaVar != null) {
            vjaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(rm0 rm0Var) {
        this.C0 = rm0Var;
    }

    @Override // o37
    public void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = this.F0;
        if (l25Var != null) {
            l25Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(pjf pjfVar) {
        this.h0 = pjfVar;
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
        if (view != null && !(view instanceof ed9)) {
            ld6.l("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((ed9) view2).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(ei4 ei4Var) {
        F();
        this.M.add(ei4Var);
        T();
    }

    public void setSearchItem(zja zjaVar) {
        if (zjaVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = zjaVar;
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
        if (!O()) {
            setSubtitle(charSequence);
            return;
        }
        rja rjaVar = this.c;
        nka nkaVar = rjaVar.b;
        if (nkaVar == null || nkaVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(rjaVar.d, charSequence)) {
            if (TextUtils.equals(rjaVar.d, charSequence)) {
                return;
            }
            rjaVar.e(charSequence);
            return;
        }
        rjaVar.d = charSequence;
        nka nkaVar2 = rjaVar.c;
        if (nkaVar2 == null) {
            nkaVar2 = rjaVar.b();
            rjaVar.c = nkaVar2;
        }
        nka nkaVar3 = rjaVar.b;
        rjaVar.b = nkaVar2;
        rjaVar.c = nkaVar3;
        nkaVar2.animate().cancel();
        rjaVar.b.l(charSequence, false);
        rjaVar.b.setVisibility(0);
        rjaVar.b.setAlpha(0.0f);
        rjaVar.b.setTranslationY(pm.M(6.0f));
        ViewPropertyAnimator duration = rjaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        q33 q33Var = q33.h;
        duration.setInterpolator(q33Var).start();
        nkaVar3.animate().cancel();
        nkaVar3.animate().alpha(0.0f).translationY(-pm.M(6.0f)).setDuration(380L).setInterpolator(q33Var).withEndAction(new qja(nkaVar3, (byte) 0)).start();
        rjaVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        rja rjaVar = this.c;
        rjaVar.c(0);
        nka[] nkaVarArr = rjaVar.a;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null) {
            nkaVar.animate().cancel();
            nkaVarArr[1].setVisibility(8);
        }
        nkaVarArr[0].animate().cancel();
        nkaVarArr[0].setAlpha(1.0f);
        nkaVarArr[0].setTranslationY(0.0f);
        nkaVarArr[0].k(charSequence);
        nkaVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        rjaVar.requestLayout();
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

    public final void t() {
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f = 1.0f - actionModeFactor;
        float f2 = searchFactor * f;
        float f3 = (1.0f - searchFactor) * f;
        float f4 = this.P0 * f3;
        float V1 = pm.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        rja rjaVar = this.c;
        a0(rjaVar, f4);
        rjaVar.setScaleX(V1);
        rjaVar.setScaleY(V1);
        s();
        yja yjaVar = this.d;
        if (yjaVar != null) {
            yjaVar.setTranslationX(-G(false));
            a0(this.d, f3);
            float V12 = pm.V1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - pm.M(19.0f));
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
            if (!P(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    float f5 = this.J ? f2 : 0.0f;
                    ((ed9) childAt).setSearchCloseMorph(f5);
                    if (this.J) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        yja yjaVar2 = this.e;
        if (yjaVar2 != null) {
            a0(yjaVar2, actionModeFactor);
            float V13 = pm.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - pm.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        xo xoVar = this.f;
        if (xoVar != null) {
            a0(xoVar, actionModeFactor);
            this.f.setTranslationX((-pm.M(16.0f)) * f);
        }
        xo xoVar2 = this.h;
        if (xoVar2 != null) {
            a0(xoVar2, actionModeFactor);
            this.h.setTranslationX((-pm.M(16.0f)) * f);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            float f6 = this.J ? f2 : 0.0f;
            a0(imageView, f6);
            this.H.setScaleX(pm.V1(0.5f, 1.0f, f6));
            this.H.setScaleY(pm.V1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f2);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        pja pjaVar = this.b;
        if (((Drawable) pjaVar.b) != null) {
            pjaVar.setVisibility(0);
            pjaVar.setAlpha(1.0f);
            pjaVar.setScaleX(1.0f);
            pjaVar.setScaleY(1.0f);
        } else {
            pjaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            pjaVar.setAlpha(actionModeFactor);
            pjaVar.setScaleX(pm.V1(0.6f, 1.0f, actionModeFactor));
            pjaVar.setScaleY(pm.V1(0.6f, 1.0f, actionModeFactor));
        }
        pjaVar.invalidate();
        invalidate();
    }

    public final void u() {
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (Q() && (searchListener == null || searchListener.m())) || L() || (searchListener != null && searchListener.d());
        this.m0.a(z, O() && this.Q);
        this.w.setEnabled(z);
    }

    @Override // xue
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        yja yjaVar = this.d;
        if (yjaVar != null) {
            yjaVar.h();
        }
        yja yjaVar2 = this.e;
        if (yjaVar2 != null) {
            yjaVar2.h();
        }
        xo xoVar = this.f;
        if (xoVar != null) {
            xoVar.setTextColor(this.v0);
        }
        vja vjaVar = this.n;
        if (vjaVar != null) {
            vjaVar.d();
        }
        xo xoVar2 = this.h;
        if (xoVar2 != null) {
            xoVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            j0();
        }
        zm0 zm0Var = this.S;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        zm0 zm0Var2 = this.T;
        if (zm0Var2 != null) {
            zm0Var2.updateColors();
        }
        zm0 zm0Var3 = this.W;
        if (zm0Var3 != null) {
            zm0Var3.updateColors();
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
            if (((ei4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        bka bkaVar = this.i0;
        if (bkaVar != null) {
            bkaVar.a(z);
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
                    pm.x1(this.s);
                }
                yja yjaVar = this.d;
                boolean z2 = (yjaVar == null || yjaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                q33 q33Var = z2 ? q33.h : q33.f;
                wn0 wn0Var = this.k0;
                wn0Var.c = q33Var;
                t84 t84Var = wn0Var.h;
                if (t84Var != null) {
                    t84Var.c = q33Var;
                }
                long j = z2 ? 380L : 220L;
                wn0Var.d = j;
                if (t84Var != null) {
                    t84Var.d = j;
                }
                wn0Var.a(false, O());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((ei4) arrayList.get(i)).h) {
                            searchListener.j((ei4) arrayList.get(i));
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
        int M = pm.M(6.0f);
        float M2 = pm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        yja yjaVar = this.d;
        float pillWidth = (yjaVar == null || yjaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        yja yjaVar2 = this.e;
        float pillWidth2 = yjaVar2 != null ? yjaVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * pm.M(12.0f);
                float V1 = pm.V1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, ((getWidth() - M) - (this.J ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + V1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = pm.V1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float V12 = pm.V1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - G(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float t = s98.t(1.0f, V12, M2, (width - max) / 2.0f);
            float f11 = f10 - t;
            width = f10 + t;
            float f12 = M2 * V12;
            float f13 = rowHeight - f12;
            f3 = rowHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(pm.V1(max, getSearchPillLeft(), f5), pm.V1(f2, f8, f5), pm.V1(width, getWidth() - M, f5), pm.V1(f3, f9, f5));
        return pm.V1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    @Override // o37
    public View getMenuHostView() {
        return this;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
