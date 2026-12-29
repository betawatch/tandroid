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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class gva extends FrameLayout implements lc4, ax7, rle, y97, e16 {
    public boolean A0;
    public boolean B0;
    public an0 C0;
    public boolean D0;
    public kn0 E0;
    public b75 F0;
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
    public nva N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public in0 S;
    public int S0;
    public in0 T;
    public in0 U;
    public in0 V;
    public in0 W;
    public final ule a;
    public boolean a0;
    public final cva b;
    public final sn b0;
    public final fva c;
    public float c0;
    public mva d;
    public kn0 d0;
    public mva e;
    public nn0 e0;
    public vo f;
    public an0 f0;
    public kn0 g0;
    public vo h;
    public mbf h0;
    public pva i0;
    public r7 j0;
    public final fo0 k0;
    public final fo0 l0;
    public final fo0 m0;
    public jva n;
    public c6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public l7 s;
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

    public gva(Context context, ule uleVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        i63 i63Var = i63.h;
        this.b0 = new sn(this, 0L, 380L, i63Var);
        this.c0 = -1.0f;
        this.k0 = new fo0(0, this, i63Var, 380L, false);
        this.l0 = new fo0(1, this, i63Var, 380L, false);
        this.m0 = new fo0(2, this, i63Var, 250L, false);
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
        this.a = uleVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Z();
        fva fvaVar = new fva(this, context);
        this.c = fvaVar;
        addView(fvaVar, euh.e(-1, -2, 51));
        cva cvaVar = new cva(this, context);
        this.b = cvaVar;
        cvaVar.setVisibility(8);
        cvaVar.setContentDescription(fj6.M0(2131754874, null));
        cvaVar.setOnClickListener(new bva(this, (byte) 0));
        addView(cvaVar, euh.e(46, 46, 51));
    }

    public static float I(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void b0(View view, float f) {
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
        return i >= 0 ? i : nm.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n7 getSearchListener() {
        nva nvaVar = this.N;
        if (nvaVar != null) {
            return nvaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return nm.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillLeft() {
        return J(this.c.a[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillRight() {
        return K(this.c.a[0]);
    }

    private void setSearchCloseCircle(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = nm.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.J || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = nm.M(6.0f);
        float M2 = nm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.I;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            jm9 jm9Var = (jm9) ((dva) view);
            float M3 = nm.M(6.0f);
            rectF.set(M3, M3, jm9Var.getWidth() - r0, jm9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(nm.V1(rectF.left, f, actionModeFactor), nm.V1(rectF.top, rowHeight - M2, actionModeFactor), nm.V1(rectF.right, width, actionModeFactor), nm.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final mva B() {
        if (this.e == null) {
            mva mvaVar = new mva(getContext(), this, true);
            this.e = mvaVar;
            View view = this.b;
            addView(mvaVar, indexOfChild(view), euh.e(-2, -2, 53));
            vo voVar = new vo(getContext(), true, true, true);
            this.f = voVar;
            voVar.setTextSize(nm.M(18.0f));
            this.f.setTypeface(nm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, i63.h);
            addView(this.f, indexOfChild(view), euh.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        kn0 kn0Var = this.g0;
        if (kn0Var == null) {
            kn0Var = this.d0;
        }
        if (kn0Var == null) {
            return;
        }
        an0 an0Var = this.f0;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        in0 in0Var = null;
        in0 c = kn0Var.c(this, null, false);
        c.q(an0Var);
        nu8.s(c, nm.M(23.0f), 6.0f);
        this.S = c;
        in0 c2 = kn0Var.c(this, null, false);
        c2.q(an0Var);
        nu8.s(c2, nm.M(23.0f), 6.0f);
        this.T = c2;
        in0 c3 = kn0Var.c(this, null, false);
        c3.q(an0Var);
        nu8.s(c3, nm.M(23.0f), 6.0f);
        this.U = c3;
        in0 c4 = kn0Var.c(this, null, false);
        c4.q(an0Var);
        nu8.s(c4, nm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            in0Var = kn0Var.c(this, null, false);
            in0Var.q(an0Var);
            nu8.s(in0Var, nm.M(23.0f), 6.0f);
        }
        this.W = in0Var;
        this.c0 = nm.M(23.0f);
        invalidate();
    }

    public final jva D(int i, String str, iva ivaVar, hva hvaVar) {
        gva gvaVar;
        if (this.n == null) {
            Context context = getContext();
            if (ivaVar == null) {
                ivaVar = (iva) djg.h.a();
            }
            iva ivaVar2 = ivaVar;
            if (hvaVar == null) {
                hvaVar = (hva) djg.i.a();
            }
            gvaVar = this;
            jva jvaVar = new jva(context, gvaVar, i, str, ivaVar2, hvaVar);
            gvaVar.n = jvaVar;
            gvaVar.addView(jvaVar, gvaVar.indexOfChild(gvaVar.b), euh.e(-2, 46, 53));
            gvaVar.t();
        } else {
            gvaVar = this;
        }
        return gvaVar.n;
    }

    public final mva E() {
        if (this.d == null) {
            mva mvaVar = new mva(getContext(), this, false);
            this.d = mvaVar;
            addView(mvaVar, indexOfChild(this.b), euh.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), euh.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, euh.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, euh.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, nm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, euh.o(-2, -1));
        l7 l7Var = new l7((byte) 7, context, this);
        this.s = l7Var;
        l7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        l7 l7Var2 = this.s;
        l7Var2.setInputType(l7Var2.getInputType() | TLObject.FLAG_19);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(nm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new s6(this, (byte) 27));
        this.s.addTextChangedListener(new i25(this, (byte) 23));
        this.y.addView(this.s, euh.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(fj6.M0(2131752022, null));
        this.w.setOnClickListener(new bva(this, b));
        this.r.addView(this.w, euh.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(fj6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new bva(this, (byte) 2));
        addView(this.H, euh.e(46, 46, 53));
        j0();
        u();
        G(2, this.m0.e, 0.0f, null);
    }

    public void G(int i, float f, float f2, mc4 mc4Var) {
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

    public final float H(boolean z) {
        float actionModeFactor;
        jva jvaVar = this.n;
        if (jvaVar == null) {
            return 0.0f;
        }
        if (jvaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        jva jvaVar2 = this.n;
        if (z) {
            actionModeFactor = jvaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * jvaVar2.getVisibleFactor();
        }
        return (nm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float J(bwa bwaVar) {
        return (this.c.getX() + (bwaVar != null ? bwaVar.getTextStartX() : r1.getWidth() / 2.0f)) - nm.M(18.0f);
    }

    public final float K(bwa bwaVar) {
        return this.c.getX() + (bwaVar != null ? bwaVar.getTextStartX() : r2.getWidth() / 2.0f) + (bwaVar != null ? bwaVar.getSideDrawablesSize() + bwaVar.getTextWidth() : 0) + nm.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((lm4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        mva mvaVar = this.e;
        if (mvaVar == null || !this.R) {
            return;
        }
        this.R = false;
        mvaVar.f();
        this.l0.a(false, O());
        t();
        this.b.b(false, O());
        ex7.e().k(ex7.A4, new Object[0]);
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
        nm.x1(this.s);
        n7 searchListener = getSearchListener();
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
        q7 q7Var;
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
            if (!arrayList.contains(((q7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            lm4 lm4Var = (lm4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    q7Var = null;
                    break;
                }
                q7Var = (q7) this.L.getChildAt(i2);
                if (q7Var.getFilter() == lm4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (q7Var == null) {
                lm4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(lm4Var);
                q7Var2.setOnClickListener(new rz8(this, q7Var2, (byte) 15));
                this.L.addView(q7Var2, i, euh.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((q7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(nva nvaVar, r7 r7Var) {
        pva menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.V(null, null);
            return;
        }
        if (menuOverlay.f(nvaVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        r7Var.A();
        o7 o7Var = r7Var.U;
        if (o7Var != null) {
            o7Var.O();
        }
        r7Var.A0 = menuOverlay;
        r7Var.B0 = nvaVar;
        r7Var.a0 = false;
        menuOverlay.h(this, nvaVar, r7Var.getPopupLayout());
    }

    public final boolean W(boolean z, boolean z2) {
        n7 searchListener;
        mva mvaVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((mvaVar = this.d) == null || mvaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        w();
        mva mvaVar2 = this.d;
        if (mvaVar2 != null) {
            mvaVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            nm.J3(this.s);
        }
        mva mvaVar3 = this.d;
        boolean z4 = (mvaVar3 == null || mvaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        i63 i63Var = z4 ? i63.h : i63.f;
        fo0 fo0Var = this.k0;
        fo0Var.c = i63Var;
        mc4 mc4Var = fo0Var.h;
        if (mc4Var != null) {
            mc4Var.c = i63Var;
        }
        long j = z4 ? 380L : 220L;
        fo0Var.d = j;
        if (mc4Var != null) {
            mc4Var.d = j;
        }
        if (z2 && O()) {
            z3 = true;
        }
        fo0Var.a(true, z3);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void X() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            lm4 lm4Var = (lm4) arrayList.get(size);
            if (lm4Var.h) {
                Y(lm4Var);
                return;
            }
        }
    }

    public final void Y(lm4 lm4Var) {
        if (lm4Var.h && this.M.remove(lm4Var)) {
            T();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(lm4Var);
            searchListener.l(this.s);
        }
    }

    public final void Z() {
        boolean z = this.y0;
        ule uleVar = this.a;
        if (!z) {
            this.s0 = yle.u0(yle.A6, uleVar);
        }
        if (!this.z0) {
            this.t0 = yle.u0(yle.s6, uleVar);
        }
        if (!this.A0) {
            this.u0 = yle.u0(yle.A6, uleVar);
        }
        this.v0 = yle.u0(yle.A6, uleVar);
        if (!this.B0) {
            this.w0 = yle.u0(yle.c6, uleVar);
        }
        this.x0 = yle.u0(yle.c6, uleVar);
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    public final void a0(int i, boolean z) {
        String E = fj6.E(i, ' ');
        B();
        this.f.c(E, z && O() && this.R, true);
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        this.i0 = pvaVar;
        this.j0 = r7Var;
        invalidate();
    }

    @Override // y97
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = nm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = nm.M(23.0f);
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        s();
        invalidate();
    }

    @Override // y97
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        pva pvaVar;
        float f3;
        jva jvaVar;
        this.q0 = this.r0;
        int M = nm.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            cva cvaVar = this.b;
            if (cvaVar.getVisibility() == 0 && cvaVar.getAlpha() > 0.0f) {
                float width = (cvaVar.getWidth() / 2.0f) + cvaVar.getX();
                float height = (cvaVar.getHeight() / 2.0f) + cvaVar.getY();
                float scaleX = cvaVar.getScaleX() * (cvaVar.getWidth() / 2.0f);
                float scaleY = cvaVar.getScaleY() * (cvaVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (cvaVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (jvaVar = this.n) != null && jvaVar.c == iva.a && jvaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        fva fvaVar = this.c;
        Runnable runnable = fvaVar.h;
        int[] iArr = fvaVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = fvaVar.getVisibility() == 0 ? fvaVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                bwa bwaVar = fvaVar.a[i];
                if (bwaVar != null && bwaVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = bwaVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (J(bwaVar) * alpha2) + f6;
                        f7 = (K(bwaVar) * alpha2) + f7;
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
                in0 in0Var = this.W;
                pva pvaVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((pvaVar2 != null && this.j0 == null) && pvaVar2 != null && pvaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                in0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float z2 = z(rectF2);
            r7 r7Var = this.j0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z = true;
            }
            if (z2 > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                in0 in0Var2 = this.T;
                int i3 = (int) (z2 * f * this.J0);
                if (z && (pvaVar = this.i0) != null && pvaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                in0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(ex7.d4);
                this.V.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r7 r7Var;
        if (view == this.d && (r7Var = this.j0) != null && r7Var.getParent() == this.d) {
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

    @Override // e16
    public final void e(c16 c16Var) {
        jva jvaVar;
        if (this.S != null) {
            cva cvaVar = this.b;
            if (cvaVar.getVisibility() == 0 && cvaVar.getAlpha() > 0.0f) {
                r(cvaVar, c16Var);
            }
        }
        if (this.U != null && (jvaVar = this.n) != null && jvaVar.c == iva.a && jvaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, c16Var);
        }
        in0 in0Var = this.T;
        RectF rectF = this.L0;
        if (in0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            c16Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            c16Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof in0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((in0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                c16Var.a(this.K0);
            }
        }
    }

    public final void e0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // y97
    public final boolean f() {
        return true;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return r7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i, Runnable runnable) {
        fva fvaVar = this.c;
        fvaVar.h = runnable;
        invalidate();
        if (fvaVar.n == i && fvaVar.r[0] == i) {
            return;
        }
        fvaVar.n = i;
        fvaVar.a(0);
        fvaVar.requestLayout();
    }

    public c6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public mva getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public vo getActionModeTitle() {
        B();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // y97
    public int getButtonsGlassBackgroundColor() {
        an0 an0Var = this.f0;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        if (an0Var != null) {
            return an0Var.l();
        }
        return 0;
    }

    @Override // y97
    public an0 getButtonsGlassColorProvider() {
        an0 an0Var = this.f0;
        return an0Var != null ? an0Var : this.e0;
    }

    public jva getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public mva getMenu() {
        return this.d;
    }

    @Override // y97
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // y97
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // y97
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public an0 getMenuGlassColorProvider() {
        an0 an0Var = this.C0;
        return an0Var != null ? an0Var : this.e0;
    }

    @Override // y97
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y97
    public View getMenuLiftedView() {
        return null;
    }

    @Override // y97
    public int getMenuMaxHeight() {
        return 0;
    }

    public pva getMenuOverlay() {
        mbf mbfVar = this.h0;
        if (mbfVar != null) {
            return (pva) mbfVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // y97
    public ule getMenuResourcesProvider() {
        return this.a;
    }

    @Override // y97
    public int getMenuRise() {
        return 0;
    }

    @Override // y97
    public int getMenuShiftX() {
        return 0;
    }

    @Override // y97
    public int getMenuShiftY() {
        return 0;
    }

    @Override // y97
    public View getMenuView() {
        bwa bwaVar;
        return (this.i0 == null || this.j0 != null || (bwaVar = this.c.a[0]) == null) ? this.d : bwaVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // y97
    public pva getOpenMenuOverlay() {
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

    public bwa getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        bwa bwaVar = this.c.a[0];
        CharSequence text = bwaVar != null ? bwaVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        fva fvaVar = this.c;
        fvaVar.c(0);
        return fvaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public bwa getTitleTextView() {
        return this.c.a[0];
    }

    public bwa getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // y97
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        mva mvaVar = this.d;
        if (mvaVar != null) {
            mvaVar.f();
        }
        l7 l7Var = this.s;
        if (l7Var != null && this.Q) {
            nm.x1(l7Var);
        }
        this.l0.a(true, O());
        t();
        this.b.b(true, O());
        ex7.e().k(ex7.A4, new Object[0]);
    }

    @Override // y97
    public final boolean i() {
        return false;
    }

    public final void i0() {
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        in0 in0Var2 = this.W;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        invalidate();
        pva pvaVar = this.i0;
        if (pvaVar != null) {
            pvaVar.invalidate();
        }
    }

    @Override // y97
    public final /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        l7 l7Var = this.s;
        int i = yle.A6;
        ule uleVar = this.a;
        l7Var.setTextColor(yle.u0(i, uleVar));
        this.x.setTextColor(yle.u0(i, uleVar));
        this.s.setHintTextColor(yle.u0(yle.B6, uleVar));
        this.s.setCursorColor(yle.u0(i, uleVar));
        this.s.setHighlightColor(yle.u0(yle.fg, uleVar));
        this.s.setHandlesColor(yle.u0(yle.gg, uleVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(yle.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(yle.d0(this.w0, 1, -1));
    }

    @Override // y97
    public final boolean k() {
        return false;
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return (r7Var == null && this.W == null) ? false : true;
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        kn0 kn0Var = this.E0;
        if (kn0Var == null) {
            kn0Var = this.d0;
        }
        if (kn0Var == null) {
            return null;
        }
        in0 c = kn0Var.c(pvaVar, null, false);
        c.q(this.e0);
        nu8.s(c, nm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        ex7.e().b(this, ex7.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        ex7.e().n(this, ex7.w4);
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
                        h = nu8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (nu8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (nu8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        cva cvaVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) cvaVar.b) != null;
        int M = ((rowHeight - nm.M(46.0f)) / 2) + rowTop;
        f0(cvaVar, nm.M(6.0f), M, 0);
        mva mvaVar = this.d;
        int i11 = 8;
        float targetPillWidth = (mvaVar == null || mvaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float H = H(true);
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
                        iArr[i13] = zt6.e(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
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
        int max = Math.max(z ? nm.M(64.0f) : nm.M(18.0f), iArr4[i14]);
        int max2 = Math.max((targetPillWidth > 0.0f || H > 0.0f) ? ((int) (targetPillWidth + H)) + nm.M(18.0f) : nm.M(18.0f), iArr4[i15]);
        fva fvaVar = this.c;
        if (fvaVar.e != max || fvaVar.f != max2) {
            fvaVar.e = max;
            fvaVar.f = max2;
            fvaVar.requestLayout();
        }
        f0(fvaVar, i14, rowTop, i14);
        fvaVar.getLayoutParams().height = rowHeight;
        mva mvaVar2 = this.d;
        if (mvaVar2 != null) {
            f0(mvaVar2, i14, rowTop, nm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        mva mvaVar3 = this.e;
        if (mvaVar3 != null) {
            f0(mvaVar3, i14, rowTop, nm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            mva mvaVar4 = this.e;
            int M2 = nm.M(18.0f) + ((int) (mvaVar4 != null ? mvaVar4.getTargetPillWidth() : 0.0f));
            vo voVar = this.h;
            int i16 = (voVar == null || voVar.getTag() == null) ? 0 : i15;
            vo voVar2 = this.f;
            if (i16 != 0) {
                int i17 = (rowHeight / 2) + rowTop;
                f0(voVar2, nm.M(66.0f), i17 - nm.M(22.0f), M2);
                this.f.getLayoutParams().height = nm.M(22.0f);
                f0(this.h, nm.M(66.0f), nm.M(1.0f) + i17, M2);
                this.h.getLayoutParams().height = nm.M(18.0f);
            } else {
                f0(voVar2, nm.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            f0(frameLayout, (int) getSearchPillLeft(), M, nm.M(6.0f) + (this.J ? nm.M(52.0f) : 0));
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f = 6.0f;
            i3 = 0;
            f0(imageView, 0, M, nm.M(6.0f));
        } else {
            i3 = 0;
            f = 6.0f;
        }
        jva jvaVar = this.n;
        if (jvaVar != null) {
            f0(jvaVar, i3, M, nm.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, c16 c16Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        c16Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        b0(this.n, visibleFactor);
        jva jvaVar = this.n;
        if (jvaVar.c == iva.a) {
            f = 0.6f;
        } else {
            visibleFactor = jvaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = nm.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            V1 *= nm.V1(1.0f, Math.min(1.0f, this.R0 / nm.M(46.0f)), this.Q0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(nm.V1(0.0f, this.S0 - ((getRowHeight() - r2) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(c6 c6Var) {
        this.n0 = c6Var;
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
        cva cvaVar = this.b;
        Drawable drawable = (Drawable) cvaVar.b;
        boolean z = drawable != null;
        mc4 mc4Var = (mc4) cvaVar.f;
        if (drawable == null || !((gva) cvaVar.h).O()) {
            cvaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) cvaVar.b;
            cvaVar.c(mutate);
            cvaVar.c = drawable2;
            mc4Var.c(0.0f);
            mc4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        t();
        requestLayout();
    }

    public void setButtonsGlass(kn0 kn0Var) {
        this.g0 = kn0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(an0 an0Var) {
        this.f0 = an0Var;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.q(an0Var);
            this.T.q(an0Var);
            this.U.q(an0Var);
            this.V.q(an0Var);
        }
        in0 in0Var2 = this.W;
        if (in0Var2 != null) {
            in0Var2.q(an0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        mva mvaVar = this.d;
        if (mvaVar != null) {
            mvaVar.setEnabled(z);
        }
        jva jvaVar = this.n;
        if (jvaVar != null) {
            jvaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(an0 an0Var) {
        this.C0 = an0Var;
    }

    @Override // y97
    public void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = this.F0;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(mbf mbfVar) {
        this.h0 = mbfVar;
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
        if (view != null && !(view instanceof dva)) {
            ej6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.I;
        if (callback != null && callback != view) {
            ((jm9) ((dva) callback)).setSearchCloseMorph(0.0f);
            b0(this.I, 1.0f);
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
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.P = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchFilter(lm4 lm4Var) {
        F();
        this.M.add(lm4Var);
        T();
    }

    public void setSearchItem(nva nvaVar) {
        if (nvaVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = nvaVar;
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
        fva fvaVar = this.c;
        bwa bwaVar = fvaVar.b;
        if (bwaVar == null || bwaVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(fvaVar.d, charSequence)) {
            if (TextUtils.equals(fvaVar.d, charSequence)) {
                return;
            }
            fvaVar.e(charSequence);
            return;
        }
        fvaVar.d = charSequence;
        bwa bwaVar2 = fvaVar.c;
        if (bwaVar2 == null) {
            bwaVar2 = fvaVar.b();
            fvaVar.c = bwaVar2;
        }
        bwa bwaVar3 = fvaVar.b;
        fvaVar.b = bwaVar2;
        fvaVar.c = bwaVar3;
        bwaVar2.animate().cancel();
        fvaVar.b.l(charSequence, false);
        fvaVar.b.setVisibility(0);
        fvaVar.b.setAlpha(0.0f);
        fvaVar.b.setTranslationY(nm.M(6.0f));
        ViewPropertyAnimator duration = fvaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        i63 i63Var = i63.h;
        duration.setInterpolator(i63Var).start();
        bwaVar3.animate().cancel();
        bwaVar3.animate().alpha(0.0f).translationY(-nm.M(6.0f)).setDuration(380L).setInterpolator(i63Var).withEndAction(new eva(bwaVar3, (byte) 0)).start();
        fvaVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        fva fvaVar = this.c;
        fvaVar.c(0);
        bwa[] bwaVarArr = fvaVar.a;
        bwa bwaVar = bwaVarArr[1];
        if (bwaVar != null) {
            bwaVar.animate().cancel();
            bwaVarArr[1].setVisibility(8);
        }
        bwaVarArr[0].animate().cancel();
        bwaVarArr[0].setAlpha(1.0f);
        bwaVarArr[0].setTranslationY(0.0f);
        bwaVarArr[0].k(charSequence);
        bwaVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        fvaVar.requestLayout();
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
        float V1 = nm.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        fva fvaVar = this.c;
        b0(fvaVar, f4);
        fvaVar.setScaleX(V1);
        fvaVar.setScaleY(V1);
        s();
        mva mvaVar = this.d;
        if (mvaVar != null) {
            mvaVar.setTranslationX(-H(false));
            b0(this.d, f3);
            float V12 = nm.V1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - nm.M(19.0f));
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
                    ((jm9) ((dva) childAt)).setSearchCloseMorph(f5);
                    if (this.J) {
                        b0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                b0(childAt, f3);
            }
            i++;
        }
        mva mvaVar2 = this.e;
        if (mvaVar2 != null) {
            b0(mvaVar2, actionModeFactor);
            float V13 = nm.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - nm.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        vo voVar = this.f;
        if (voVar != null) {
            b0(voVar, actionModeFactor);
            this.f.setTranslationX((-nm.M(16.0f)) * f);
        }
        vo voVar2 = this.h;
        if (voVar2 != null) {
            b0(voVar2, actionModeFactor);
            this.h.setTranslationX((-nm.M(16.0f)) * f);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            float f6 = this.J ? f2 : 0.0f;
            b0(imageView, f6);
            this.H.setScaleX(nm.V1(0.5f, 1.0f, f6));
            this.H.setScaleY(nm.V1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            b0(frameLayout, f2);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        cva cvaVar = this.b;
        if (((Drawable) cvaVar.b) != null) {
            cvaVar.setVisibility(0);
            cvaVar.setAlpha(1.0f);
            cvaVar.setScaleX(1.0f);
            cvaVar.setScaleY(1.0f);
        } else {
            cvaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            cvaVar.setAlpha(actionModeFactor);
            cvaVar.setScaleX(nm.V1(0.6f, 1.0f, actionModeFactor));
            cvaVar.setScaleY(nm.V1(0.6f, 1.0f, actionModeFactor));
        }
        cvaVar.invalidate();
        invalidate();
    }

    public final void u() {
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (Q() && (searchListener == null || searchListener.m())) || L() || (searchListener != null && searchListener.d());
        this.m0.a(z, O() && this.Q);
        this.w.setEnabled(z);
    }

    @Override // rle
    public final void updateColors() {
        Z();
        this.c.g();
        this.b.d();
        mva mvaVar = this.d;
        if (mvaVar != null) {
            mvaVar.h();
        }
        mva mvaVar2 = this.e;
        if (mvaVar2 != null) {
            mvaVar2.h();
        }
        vo voVar = this.f;
        if (voVar != null) {
            voVar.setTextColor(this.v0);
        }
        jva jvaVar = this.n;
        if (jvaVar != null) {
            jvaVar.d();
        }
        vo voVar2 = this.h;
        if (voVar2 != null) {
            voVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            j0();
        }
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.T;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        in0 in0Var3 = this.W;
        if (in0Var3 != null) {
            in0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        n7 searchListener = getSearchListener();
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
            if (((lm4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        pva pvaVar = this.i0;
        if (pvaVar != null) {
            pvaVar.a(z);
        }
    }

    public final void y(boolean z) {
        if (this.Q) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    nm.x1(this.s);
                }
                mva mvaVar = this.d;
                boolean z2 = (mvaVar == null || mvaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                i63 i63Var = z2 ? i63.h : i63.f;
                fo0 fo0Var = this.k0;
                fo0Var.c = i63Var;
                mc4 mc4Var = fo0Var.h;
                if (mc4Var != null) {
                    mc4Var.c = i63Var;
                }
                long j = z2 ? 380L : 220L;
                fo0Var.d = j;
                if (mc4Var != null) {
                    mc4Var.d = j;
                }
                fo0Var.a(false, O());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((lm4) arrayList.get(i)).h) {
                            searchListener.j((lm4) arrayList.get(i));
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
        int M = nm.M(6.0f);
        float M2 = nm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        mva mvaVar = this.d;
        float pillWidth = (mvaVar == null || mvaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        mva mvaVar2 = this.e;
        float pillWidth2 = mvaVar2 != null ? mvaVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * nm.M(12.0f);
                float V1 = nm.V1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, ((getWidth() - M) - (this.J ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + V1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = nm.V1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float V12 = nm.V1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - H(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float d = y69.d(1.0f, V12, M2, (width - max) / 2.0f);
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
        rectF.set(nm.V1(max, getSearchPillLeft(), f5), nm.V1(f2, f8, f5), nm.V1(width, getWidth() - M, f5), nm.V1(f3, f9, f5));
        return nm.V1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    @Override // y97
    public View getMenuHostView() {
        return this;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
