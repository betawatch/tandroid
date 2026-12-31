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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class poa extends FrameLayout implements ka4, ss7, tue, y57, tx5 {
    public boolean A0;
    public boolean B0;
    public um0 C0;
    public boolean D0;
    public en0 E0;
    public h45 F0;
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
    public woa N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public cn0 S;
    public int S0;
    public cn0 T;
    public cn0 U;
    public cn0 V;
    public cn0 W;
    public final wue a;
    public boolean a0;
    public final moa b;
    public final un b0;
    public final ooa c;
    public float c0;
    public voa d;
    public en0 d0;
    public voa e;
    public hn0 e0;
    public xo f;
    public um0 f0;
    public en0 g0;
    public xo h;
    public qjf h0;
    public yoa i0;
    public t7 j0;
    public final zn0 k0;
    public final zn0 l0;
    public final zn0 m0;
    public soa n;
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

    public poa(Context context, wue wueVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        t43 t43Var = t43.h;
        this.b0 = new un(this, 0L, 380L, t43Var);
        this.c0 = -1.0f;
        this.k0 = new zn0(0, this, t43Var, 380L, false);
        this.l0 = new zn0(1, this, t43Var, 380L, false);
        this.m0 = new zn0(2, this, t43Var, 250L, false);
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
        this.a = wueVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        ooa ooaVar = new ooa(this, context);
        this.c = ooaVar;
        addView(ooaVar, g2i.e(-1, -2, 51));
        moa moaVar = new moa(this, context);
        this.b = moaVar;
        moaVar.setVisibility(8);
        moaVar.setContentDescription(rf6.M0(2131754874, null));
        moaVar.setOnClickListener(new koa(this, (byte) 0));
        addView(moaVar, g2i.e(46, 46, 51));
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
        woa woaVar = this.N;
        if (woaVar != null) {
            return woaVar.getSearchListener();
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
            xg9 xg9Var = (xg9) view;
            float M3 = pm.M(6.0f);
            rectF.set(M3, M3, xg9Var.getWidth() - r0, xg9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(pm.V1(rectF.left, f, actionModeFactor), pm.V1(rectF.top, rowHeight - M2, actionModeFactor), pm.V1(rectF.right, width, actionModeFactor), pm.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final voa B() {
        if (this.e == null) {
            voa voaVar = new voa(getContext(), this, true);
            this.e = voaVar;
            View view = this.b;
            addView(voaVar, indexOfChild(view), g2i.e(-2, -2, 53));
            xo xoVar = new xo(getContext(), true, true, true);
            this.f = xoVar;
            xoVar.setTextSize(pm.M(18.0f));
            this.f.setTypeface(pm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, t43.h);
            addView(this.f, indexOfChild(view), g2i.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        en0 en0Var = this.g0;
        if (en0Var == null) {
            en0Var = this.d0;
        }
        if (en0Var == null) {
            return;
        }
        um0 um0Var = this.f0;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        cn0 cn0Var = null;
        cn0 c = en0Var.c(this, null, false);
        c.q(um0Var);
        qp8.s(c, pm.M(23.0f), 6.0f);
        this.S = c;
        cn0 c2 = en0Var.c(this, null, false);
        c2.q(um0Var);
        qp8.s(c2, pm.M(23.0f), 6.0f);
        this.T = c2;
        cn0 c3 = en0Var.c(this, null, false);
        c3.q(um0Var);
        qp8.s(c3, pm.M(23.0f), 6.0f);
        this.U = c3;
        cn0 c4 = en0Var.c(this, null, false);
        c4.q(um0Var);
        qp8.s(c4, pm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            cn0Var = en0Var.c(this, null, false);
            cn0Var.q(um0Var);
            qp8.s(cn0Var, pm.M(23.0f), 6.0f);
        }
        this.W = cn0Var;
        this.c0 = pm.M(23.0f);
        invalidate();
    }

    public final soa D(int i, String str, roa roaVar, qoa qoaVar) {
        poa poaVar;
        if (this.n == null) {
            Context context = getContext();
            if (roaVar == null) {
                roaVar = (roa) vqg.h.a();
            }
            roa roaVar2 = roaVar;
            if (qoaVar == null) {
                qoaVar = (qoa) vqg.i.a();
            }
            poaVar = this;
            soa soaVar = new soa(context, poaVar, i, str, roaVar2, qoaVar);
            poaVar.n = soaVar;
            poaVar.addView(soaVar, poaVar.indexOfChild(poaVar.b), g2i.e(-2, 46, 53));
            poaVar.t();
        } else {
            poaVar = this;
        }
        return poaVar.n;
    }

    public final voa E() {
        if (this.d == null) {
            voa voaVar = new voa(getContext(), this, false);
            this.d = voaVar;
            addView(voaVar, indexOfChild(this.b), g2i.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), g2i.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, g2i.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, g2i.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, pm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, g2i.o(-2, -1));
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
        this.s.addTextChangedListener(new ez4(this, (byte) 28));
        this.y.addView(this.s, g2i.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(rf6.M0(2131752022, null));
        this.w.setOnClickListener(new koa(this, b));
        this.r.addView(this.w, g2i.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(rf6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new koa(this, (byte) 2));
        addView(this.H, g2i.e(46, 46, 53));
        i0();
        u();
        Q(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        soa soaVar = this.n;
        if (soaVar == null) {
            return 0.0f;
        }
        if (soaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        soa soaVar2 = this.n;
        if (z) {
            actionModeFactor = soaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * soaVar2.getVisibleFactor();
        }
        return (pm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(kpa kpaVar) {
        return (this.c.getX() + (kpaVar != null ? kpaVar.getTextStartX() : r1.getWidth() / 2.0f)) - pm.M(18.0f);
    }

    public final float J(kpa kpaVar) {
        return this.c.getX() + (kpaVar != null ? kpaVar.getTextStartX() : r2.getWidth() / 2.0f) + (kpaVar != null ? kpaVar.getSideDrawablesSize() + kpaVar.getTextWidth() : 0) + pm.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((yj4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        voa voaVar = this.e;
        if (voaVar == null || !this.R) {
            return;
        }
        this.R = false;
        voaVar.f();
        this.l0.a(false, N());
        t();
        this.b.b(false, N());
        ws7.e().k(ws7.A4, new Object[0]);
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

    public final boolean P() {
        TextView textView = this.x;
        return textView != null && textView.getVisibility() == 0;
    }

    @Override // ka4
    public void Q(int i, float f, float f2, la4 la4Var) {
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
            yj4 yj4Var = (yj4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == yj4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                yj4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(yj4Var);
                s7Var2.setOnClickListener(new su8(this, s7Var2, (byte) 14));
                this.L.addView(s7Var2, i, g2i.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(woa woaVar, t7 t7Var) {
        yoa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.V(null, null);
            return;
        }
        if (menuOverlay.f(woaVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.A();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.V();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = woaVar;
        t7Var.a0 = false;
        menuOverlay.h(this, woaVar, t7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        voa voaVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((voaVar = this.d) == null || voaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        w();
        voa voaVar2 = this.d;
        if (voaVar2 != null) {
            voaVar2.f();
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
        voa voaVar3 = this.d;
        boolean z4 = (voaVar3 == null || voaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        t43 t43Var = z4 ? t43.h : t43.f;
        zn0 zn0Var = this.k0;
        zn0Var.c = t43Var;
        la4 la4Var = zn0Var.h;
        if (la4Var != null) {
            la4Var.c = t43Var;
        }
        long j = z4 ? 380L : 220L;
        zn0Var.d = j;
        if (la4Var != null) {
            la4Var.d = j;
        }
        if (z2 && N()) {
            z3 = true;
        }
        zn0Var.a(true, z3);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yj4 yj4Var = (yj4) arrayList.get(size);
            if (yj4Var.h) {
                X(yj4Var);
                return;
            }
        }
    }

    public final void X(yj4 yj4Var) {
        if (yj4Var.h && this.M.remove(yj4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(yj4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        wue wueVar = this.a;
        if (!z) {
            this.s0 = ave.u0(ave.A6, wueVar);
        }
        if (!this.z0) {
            this.t0 = ave.u0(ave.s6, wueVar);
        }
        if (!this.A0) {
            this.u0 = ave.u0(ave.A6, wueVar);
        }
        this.v0 = ave.u0(ave.A6, wueVar);
        if (!this.B0) {
            this.w0 = ave.u0(ave.c6, wueVar);
        }
        this.x0 = ave.u0(ave.c6, wueVar);
    }

    public final void Z(int i, boolean z) {
        String E = rf6.E(i, ' ');
        B();
        this.f.c(E, z && N() && this.R, true);
    }

    @Override // y57
    public final boolean a() {
        return false;
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        this.i0 = yoaVar;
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

    @Override // y57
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

    @Override // y57
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        yoa yoaVar;
        float f3;
        soa soaVar;
        this.q0 = this.r0;
        int M = pm.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            moa moaVar = this.b;
            if (moaVar.getVisibility() == 0 && moaVar.getAlpha() > 0.0f) {
                float width = (moaVar.getWidth() / 2.0f) + moaVar.getX();
                float height = (moaVar.getHeight() / 2.0f) + moaVar.getY();
                float scaleX = moaVar.getScaleX() * (moaVar.getWidth() / 2.0f);
                float scaleY = moaVar.getScaleY() * (moaVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (moaVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (soaVar = this.n) != null && soaVar.c == roa.a && soaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        ooa ooaVar = this.c;
        Runnable runnable = ooaVar.h;
        int[] iArr = ooaVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = ooaVar.getVisibility() == 0 ? ooaVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                kpa kpaVar = ooaVar.a[i];
                if (kpaVar != null && kpaVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = kpaVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(kpaVar) * alpha2) + f6;
                        f7 = (J(kpaVar) * alpha2) + f7;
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
                cn0 cn0Var = this.W;
                yoa yoaVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((yoaVar2 != null && this.j0 == null) && yoaVar2 != null && yoaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                cn0Var.setAlpha(i2);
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
                cn0 cn0Var2 = this.T;
                int i3 = (int) (z2 * f * this.J0);
                if (z && (yoaVar = this.i0) != null && yoaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                cn0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(ws7.d4);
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

    @Override // tx5
    public final void e(rx5 rx5Var) {
        soa soaVar;
        if (this.S != null) {
            moa moaVar = this.b;
            if (moaVar.getVisibility() == 0 && moaVar.getAlpha() > 0.0f) {
                r(moaVar, rx5Var);
            }
        }
        if (this.U != null && (soaVar = this.n) != null && soaVar.c == roa.a && soaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, rx5Var);
        }
        cn0 cn0Var = this.T;
        RectF rectF = this.L0;
        if (cn0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rx5Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rx5Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof cn0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((cn0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                rx5Var.a(this.K0);
            }
        }
    }

    @Override // y57
    public final boolean f() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(int i, Runnable runnable) {
        ooa ooaVar = this.c;
        ooaVar.h = runnable;
        invalidate();
        if (ooaVar.n == i && ooaVar.r[0] == i) {
            return;
        }
        ooaVar.n = i;
        ooaVar.a(0);
        ooaVar.requestLayout();
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    public final void g0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            pm.x1(n7Var);
        }
        this.l0.a(true, N());
        t();
        this.b.b(true, N());
        ws7.e().k(ws7.A4, new Object[0]);
    }

    public e6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public voa getActionMode() {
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

    @Override // y57
    public int getButtonsGlassBackgroundColor() {
        um0 um0Var = this.f0;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        if (um0Var != null) {
            return um0Var.j();
        }
        return 0;
    }

    @Override // y57
    public um0 getButtonsGlassColorProvider() {
        um0 um0Var = this.f0;
        return um0Var != null ? um0Var : this.e0;
    }

    public soa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public voa getMenu() {
        return this.d;
    }

    @Override // y57
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // y57
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // y57
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public um0 getMenuGlassColorProvider() {
        um0 um0Var = this.C0;
        return um0Var != null ? um0Var : this.e0;
    }

    @Override // y57
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public int getMenuMaxHeight() {
        return 0;
    }

    public yoa getMenuOverlay() {
        qjf qjfVar = this.h0;
        if (qjfVar != null) {
            return (yoa) qjfVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // y57
    public wue getMenuResourcesProvider() {
        return this.a;
    }

    @Override // y57
    public int getMenuRise() {
        return 0;
    }

    @Override // y57
    public int getMenuShiftX() {
        return 0;
    }

    @Override // y57
    public int getMenuShiftY() {
        return 0;
    }

    @Override // y57
    public View getMenuView() {
        kpa kpaVar;
        return (this.i0 == null || this.j0 != null || (kpaVar = this.c.a[0]) == null) ? this.d : kpaVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // y57
    public yoa getOpenMenuOverlay() {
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

    public kpa getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        kpa kpaVar = this.c.a[0];
        CharSequence text = kpaVar != null ? kpaVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        ooa ooaVar = this.c;
        ooaVar.c(0);
        return ooaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public kpa getTitleTextView() {
        return this.c.a[0];
    }

    public kpa getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // y57
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        cn0 cn0Var2 = this.W;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        invalidate();
        yoa yoaVar = this.i0;
        if (yoaVar != null) {
            yoaVar.invalidate();
        }
    }

    @Override // y57
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = ave.A6;
        wue wueVar = this.a;
        n7Var.setTextColor(ave.u0(i, wueVar));
        this.x.setTextColor(ave.u0(i, wueVar));
        this.s.setHintTextColor(ave.u0(ave.B6, wueVar));
        this.s.setCursorColor(ave.u0(i, wueVar));
        this.s.setHighlightColor(ave.u0(ave.fg, wueVar));
        this.s.setHandlesColor(ave.u0(ave.gg, wueVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(ave.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(ave.d0(this.w0, 1, -1));
    }

    @Override // y57
    public final /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public final boolean k() {
        return false;
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        en0 en0Var = this.E0;
        if (en0Var == null) {
            en0Var = this.d0;
        }
        if (en0Var == null) {
            return null;
        }
        cn0 c = en0Var.c(yoaVar, null, false);
        c.q(this.e0);
        qp8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        ws7.e().b(this, ws7.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        ws7.e().n(this, ws7.w4);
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
                        h = qp8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (qp8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (qp8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        moa moaVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) moaVar.b) != null;
        int M = ((rowHeight - pm.M(46.0f)) / 2) + rowTop;
        e0(moaVar, pm.M(6.0f), M, 0);
        voa voaVar = this.d;
        int i11 = 8;
        float targetPillWidth = (voaVar == null || voaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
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
                        iArr[i13] = zo6.f(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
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
        ooa ooaVar = this.c;
        if (ooaVar.e != max || ooaVar.f != max2) {
            ooaVar.e = max;
            ooaVar.f = max2;
            ooaVar.requestLayout();
        }
        e0(ooaVar, i14, rowTop, i14);
        ooaVar.getLayoutParams().height = rowHeight;
        voa voaVar2 = this.d;
        if (voaVar2 != null) {
            e0(voaVar2, i14, rowTop, pm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        voa voaVar3 = this.e;
        if (voaVar3 != null) {
            e0(voaVar3, i14, rowTop, pm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            voa voaVar4 = this.e;
            int M2 = pm.M(18.0f) + ((int) (voaVar4 != null ? voaVar4.getTargetPillWidth() : 0.0f));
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
        soa soaVar = this.n;
        if (soaVar != null) {
            e0(soaVar, i3, M, pm.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, rx5 rx5Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        rx5Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        soa soaVar = this.n;
        if (soaVar.c == roa.a) {
            f = 0.6f;
        } else {
            visibleFactor = soaVar.getShownFactor() * actionModeFactor;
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
        moa moaVar = this.b;
        Drawable drawable = (Drawable) moaVar.b;
        boolean z = drawable != null;
        la4 la4Var = (la4) moaVar.f;
        if (drawable == null || !((poa) moaVar.h).N()) {
            moaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) moaVar.b;
            moaVar.c(mutate);
            moaVar.c = drawable2;
            la4Var.c(0.0f);
            la4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        t();
        requestLayout();
    }

    public void setButtonsGlass(en0 en0Var) {
        this.g0 = en0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(um0 um0Var) {
        this.f0 = um0Var;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.q(um0Var);
            this.T.q(um0Var);
            this.U.q(um0Var);
            this.V.q(um0Var);
        }
        cn0 cn0Var2 = this.W;
        if (cn0Var2 != null) {
            cn0Var2.q(um0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.setEnabled(z);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(um0 um0Var) {
        this.C0 = um0Var;
    }

    @Override // y57
    public void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.F0;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(qjf qjfVar) {
        this.h0 = qjfVar;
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
        if (view != null && !(view instanceof xg9)) {
            qf6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((xg9) view2).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(yj4 yj4Var) {
        F();
        this.M.add(yj4Var);
        T();
    }

    public void setSearchItem(woa woaVar) {
        if (woaVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = woaVar;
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
        ooa ooaVar = this.c;
        kpa kpaVar = ooaVar.b;
        if (kpaVar == null || kpaVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(ooaVar.d, charSequence)) {
            if (TextUtils.equals(ooaVar.d, charSequence)) {
                return;
            }
            ooaVar.e(charSequence);
            return;
        }
        ooaVar.d = charSequence;
        kpa kpaVar2 = ooaVar.c;
        if (kpaVar2 == null) {
            kpaVar2 = ooaVar.b();
            ooaVar.c = kpaVar2;
        }
        kpa kpaVar3 = ooaVar.b;
        ooaVar.b = kpaVar2;
        ooaVar.c = kpaVar3;
        kpaVar2.animate().cancel();
        ooaVar.b.l(charSequence, false);
        ooaVar.b.setVisibility(0);
        ooaVar.b.setAlpha(0.0f);
        ooaVar.b.setTranslationY(pm.M(6.0f));
        ViewPropertyAnimator duration = ooaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).start();
        kpaVar3.animate().cancel();
        kpaVar3.animate().alpha(0.0f).translationY(-pm.M(6.0f)).setDuration(380L).setInterpolator(t43Var).withEndAction(new noa(kpaVar3, (byte) 0)).start();
        ooaVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        ooa ooaVar = this.c;
        ooaVar.c(0);
        kpa[] kpaVarArr = ooaVar.a;
        kpa kpaVar = kpaVarArr[1];
        if (kpaVar != null) {
            kpaVar.animate().cancel();
            kpaVarArr[1].setVisibility(8);
        }
        kpaVarArr[0].animate().cancel();
        kpaVarArr[0].setAlpha(1.0f);
        kpaVarArr[0].setTranslationY(0.0f);
        kpaVarArr[0].k(charSequence);
        kpaVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        ooaVar.requestLayout();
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
        ooa ooaVar = this.c;
        a0(ooaVar, f4);
        ooaVar.setScaleX(V1);
        ooaVar.setScaleY(V1);
        s();
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.setTranslationX(-G(false));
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
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    float f5 = this.J ? f2 : 0.0f;
                    ((xg9) childAt).setSearchCloseMorph(f5);
                    if (this.J) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        voa voaVar2 = this.e;
        if (voaVar2 != null) {
            a0(voaVar2, actionModeFactor);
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
        moa moaVar = this.b;
        if (((Drawable) moaVar.b) != null) {
            moaVar.setVisibility(0);
            moaVar.setAlpha(1.0f);
            moaVar.setScaleX(1.0f);
            moaVar.setScaleY(1.0f);
        } else {
            moaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            moaVar.setAlpha(actionModeFactor);
            moaVar.setScaleX(pm.V1(0.6f, 1.0f, actionModeFactor));
            moaVar.setScaleY(pm.V1(0.6f, 1.0f, actionModeFactor));
        }
        moaVar.invalidate();
        invalidate();
    }

    public final void u() {
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (P() && (searchListener == null || searchListener.m())) || K() || (searchListener != null && searchListener.d());
        this.m0.a(z, N() && this.Q);
        this.w.setEnabled(z);
    }

    @Override // tue
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.h();
        }
        voa voaVar2 = this.e;
        if (voaVar2 != null) {
            voaVar2.h();
        }
        xo xoVar = this.f;
        if (xoVar != null) {
            xoVar.setTextColor(this.v0);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.d();
        }
        xo xoVar2 = this.h;
        if (xoVar2 != null) {
            xoVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            i0();
        }
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.T;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        cn0 cn0Var3 = this.W;
        if (cn0Var3 != null) {
            cn0Var3.updateColors();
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
            if (((yj4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        yoa yoaVar = this.i0;
        if (yoaVar != null) {
            yoaVar.a(z);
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
                voa voaVar = this.d;
                boolean z2 = (voaVar == null || voaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                t43 t43Var = z2 ? t43.h : t43.f;
                zn0 zn0Var = this.k0;
                zn0Var.c = t43Var;
                la4 la4Var = zn0Var.h;
                if (la4Var != null) {
                    la4Var.c = t43Var;
                }
                long j = z2 ? 380L : 220L;
                zn0Var.d = j;
                if (la4Var != null) {
                    la4Var.d = j;
                }
                zn0Var.a(false, N());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((yj4) arrayList.get(i)).h) {
                            searchListener.j((yj4) arrayList.get(i));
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
        voa voaVar = this.d;
        float pillWidth = (voaVar == null || voaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        voa voaVar2 = this.e;
        float pillWidth2 = voaVar2 != null ? voaVar2.getPillWidth() : 0.0f;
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
            float u = dd8.u(1.0f, V12, M2, (width - max) / 2.0f);
            float f11 = f10 - u;
            width = f10 + u;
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

    @Override // y57
    public View getMenuHostView() {
        return this;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
