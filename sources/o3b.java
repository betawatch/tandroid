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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class o3b extends FrameLayout implements zf4, m28, ypd, cf7, t66 {
    public boolean A0;
    public boolean B0;
    public wn0 C0;
    public boolean D0;
    public go0 E0;
    public bb5 F0;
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
    public v3b N;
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
    public final bqd a;
    public boolean a0;
    public final k3b b;
    public final go b0;
    public final n3b c;
    public float c0;
    public u3b d;
    public go0 d0;
    public u3b e;
    public jo0 e0;
    public ip f;
    public wn0 f0;
    public go0 g0;
    public ip h;
    public wfe h0;
    public x3b i0;
    public t7 j0;
    public final bp0 k0;
    public final bp0 l0;
    public final bp0 m0;
    public r3b n;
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

    public o3b(Context context, bqd bqdVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        c93 c93Var = c93.h;
        this.b0 = new go(this, 0L, 380L, c93Var);
        this.c0 = -1.0f;
        this.k0 = new bp0(0, this, c93Var, 380L, false);
        this.l0 = new bp0(1, this, c93Var, 380L, false);
        this.m0 = new bp0(2, this, c93Var, 250L, false);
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
        this.a = bqdVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        n3b n3bVar = new n3b(this, context);
        this.c = n3bVar;
        addView(n3bVar, hyg.e(-1, -2, 51));
        k3b k3bVar = new k3b(this, context);
        this.b = k3bVar;
        k3bVar.setVisibility(8);
        k3bVar.setContentDescription(oo6.M0(2131754874, null));
        k3bVar.setOnClickListener(new j3b(this, (byte) 0));
        addView(k3bVar, hyg.e(46, 46, 51));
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
        v3b v3bVar = this.N;
        if (v3bVar != null) {
            return v3bVar.getSearchListener();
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
            xs9 xs9Var = (xs9) ((l3b) view);
            float M3 = an.M(6.0f);
            rectF.set(M3, M3, xs9Var.getWidth() - r0, xs9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(an.V1(rectF.left, f, actionModeFactor), an.V1(rectF.top, rowHeight - M2, actionModeFactor), an.V1(rectF.right, width, actionModeFactor), an.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final u3b B() {
        if (this.e == null) {
            u3b u3bVar = new u3b(getContext(), this, true);
            this.e = u3bVar;
            View view = this.b;
            addView(u3bVar, indexOfChild(view), hyg.e(-2, -2, 53));
            ip ipVar = new ip(getContext(), true, true, true);
            this.f = ipVar;
            ipVar.setTextSize(an.M(18.0f));
            this.f.setTypeface(an.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, c93.h);
            addView(this.f, indexOfChild(view), hyg.e(-1, -2, 51));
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
        g09.s(c, an.M(23.0f), 6.0f);
        this.S = c;
        eo0 c2 = go0Var.c(this, null, false);
        c2.q(wn0Var);
        g09.s(c2, an.M(23.0f), 6.0f);
        this.T = c2;
        eo0 c3 = go0Var.c(this, null, false);
        c3.q(wn0Var);
        g09.s(c3, an.M(23.0f), 6.0f);
        this.U = c3;
        eo0 c4 = go0Var.c(this, null, false);
        c4.q(wn0Var);
        g09.s(c4, an.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            eo0Var = go0Var.c(this, null, false);
            eo0Var.q(wn0Var);
            g09.s(eo0Var, an.M(23.0f), 6.0f);
        }
        this.W = eo0Var;
        this.c0 = an.M(23.0f);
        invalidate();
    }

    public final r3b D(int i, String str, q3b q3bVar, p3b p3bVar) {
        o3b o3bVar;
        if (this.n == null) {
            Context context = getContext();
            if (q3bVar == null) {
                q3bVar = (q3b) pnf.h.a();
            }
            q3b q3bVar2 = q3bVar;
            if (p3bVar == null) {
                p3bVar = (p3b) pnf.i.a();
            }
            o3bVar = this;
            r3b r3bVar = new r3b(context, o3bVar, i, str, q3bVar2, p3bVar);
            o3bVar.n = r3bVar;
            o3bVar.addView(r3bVar, o3bVar.indexOfChild(o3bVar.b), hyg.e(-2, 46, 53));
            o3bVar.t();
        } else {
            o3bVar = this;
        }
        return o3bVar.n;
    }

    public final u3b E() {
        if (this.d == null) {
            u3b u3bVar = new u3b(getContext(), this, false);
            this.d = u3bVar;
            addView(u3bVar, indexOfChild(this.b), hyg.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), hyg.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, hyg.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, hyg.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, an.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, hyg.o(-2, -1));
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
        this.s.addTextChangedListener(new gs6(this, (byte) 18));
        this.y.addView(this.s, hyg.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(oo6.M0(2131752022, null));
        this.w.setOnClickListener(new j3b(this, b));
        this.r.addView(this.w, hyg.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(oo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new j3b(this, (byte) 2));
        addView(this.H, hyg.e(46, 46, 53));
        j0();
        u();
        P(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        r3b r3bVar = this.n;
        if (r3bVar == null) {
            return 0.0f;
        }
        if (r3bVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        r3b r3bVar2 = this.n;
        if (z) {
            actionModeFactor = r3bVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * r3bVar2.getVisibleFactor();
        }
        return (an.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(j4b j4bVar) {
        return (this.c.getX() + (j4bVar != null ? j4bVar.getTextStartX() : r1.getWidth() / 2.0f)) - an.M(18.0f);
    }

    public final float J(j4b j4bVar) {
        return this.c.getX() + (j4bVar != null ? j4bVar.getTextStartX() : r2.getWidth() / 2.0f) + (j4bVar != null ? j4bVar.getSideDrawablesSize() + j4bVar.getTextWidth() : 0) + an.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((dq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        u3b u3bVar = this.e;
        if (u3bVar == null || !this.R) {
            return;
        }
        this.R = false;
        u3bVar.f();
        this.l0.a(false, N());
        t();
        this.b.b(false, N());
        q28.e().k(q28.A4, new Object[0]);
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

    public void P(int i, float f, float f2, ag4 ag4Var) {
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
            dq4 dq4Var = (dq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == dq4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                dq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(dq4Var);
                s7Var2.setOnClickListener(new o59(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, hyg.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(v3b v3bVar, t7 t7Var) {
        x3b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
            return;
        }
        if (menuOverlay.f(v3bVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.z();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.f();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = v3bVar;
        t7Var.a0 = false;
        menuOverlay.h(this, v3bVar, t7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        u3b u3bVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((u3bVar = this.d) == null || u3bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        w();
        u3b u3bVar2 = this.d;
        if (u3bVar2 != null) {
            u3bVar2.f();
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
        u3b u3bVar3 = this.d;
        boolean z4 = (u3bVar3 == null || u3bVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        c93 c93Var = z4 ? c93.h : c93.f;
        bp0 bp0Var = this.k0;
        bp0Var.c = c93Var;
        ag4 ag4Var = bp0Var.h;
        if (ag4Var != null) {
            ag4Var.c = c93Var;
        }
        long j = z4 ? 380L : 220L;
        bp0Var.d = j;
        if (ag4Var != null) {
            ag4Var.d = j;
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
            dq4 dq4Var = (dq4) arrayList.get(size);
            if (dq4Var.h) {
                X(dq4Var);
                return;
            }
        }
    }

    public final void X(dq4 dq4Var) {
        if (dq4Var.h && this.M.remove(dq4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(dq4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        bqd bqdVar = this.a;
        if (!z) {
            this.s0 = fqd.u0(fqd.A6, bqdVar);
        }
        if (!this.z0) {
            this.t0 = fqd.u0(fqd.s6, bqdVar);
        }
        if (!this.A0) {
            this.u0 = fqd.u0(fqd.A6, bqdVar);
        }
        this.v0 = fqd.u0(fqd.A6, bqdVar);
        if (!this.B0) {
            this.w0 = fqd.u0(fqd.c6, bqdVar);
        }
        this.x0 = fqd.u0(fqd.c6, bqdVar);
    }

    public final void Z(int i, boolean z) {
        String E = oo6.E(i, ' ');
        B();
        this.f.c(E, z && N() && this.R, true);
    }

    @Override // cf7
    public final boolean a() {
        return false;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        this.i0 = x3bVar;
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

    @Override // cf7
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

    @Override // cf7
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        x3b x3bVar;
        float f3;
        r3b r3bVar;
        this.q0 = this.r0;
        int M = an.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            k3b k3bVar = this.b;
            if (k3bVar.getVisibility() == 0 && k3bVar.getAlpha() > 0.0f) {
                float width = (k3bVar.getWidth() / 2.0f) + k3bVar.getX();
                float height = (k3bVar.getHeight() / 2.0f) + k3bVar.getY();
                float scaleX = k3bVar.getScaleX() * (k3bVar.getWidth() / 2.0f);
                float scaleY = k3bVar.getScaleY() * (k3bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (k3bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (r3bVar = this.n) != null && r3bVar.c == q3b.a && r3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        n3b n3bVar = this.c;
        Runnable runnable = n3bVar.h;
        int[] iArr = n3bVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = n3bVar.getVisibility() == 0 ? n3bVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                j4b j4bVar = n3bVar.a[i];
                if (j4bVar != null && j4bVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = j4bVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(j4bVar) * alpha2) + f6;
                        f7 = (J(j4bVar) * alpha2) + f7;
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
                x3b x3bVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((x3bVar2 != null && this.j0 == null) && x3bVar2 != null && x3bVar2.getGlassAlpha() >= 1.0f) {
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
                if (z && (x3bVar = this.i0) != null && x3bVar.getGlassAlpha() >= 1.0f) {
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
                this.V.setAlpha(q28.d4);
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

    @Override // t66
    public final void e(r66 r66Var) {
        r3b r3bVar;
        if (this.S != null) {
            k3b k3bVar = this.b;
            if (k3bVar.getVisibility() == 0 && k3bVar.getAlpha() > 0.0f) {
                r(k3bVar, r66Var);
            }
        }
        if (this.U != null && (r3bVar = this.n) != null && r3bVar.c == q3b.a && r3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, r66Var);
        }
        eo0 eo0Var = this.T;
        RectF rectF = this.L0;
        if (eo0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            r66Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            r66Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof eo0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((eo0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                r66Var.a(this.K0);
            }
        }
    }

    @Override // cf7
    public final boolean f() {
        return true;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i, Runnable runnable) {
        n3b n3bVar = this.c;
        n3bVar.h = runnable;
        invalidate();
        if (n3bVar.n == i && n3bVar.r[0] == i) {
            return;
        }
        n3bVar.n = i;
        n3bVar.a(0);
        n3bVar.requestLayout();
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public u3b getActionMode() {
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

    @Override // cf7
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

    @Override // cf7
    public wn0 getButtonsGlassColorProvider() {
        wn0 wn0Var = this.f0;
        return wn0Var != null ? wn0Var : this.e0;
    }

    public r3b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public u3b getMenu() {
        return this.d;
    }

    @Override // cf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // cf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // cf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public wn0 getMenuGlassColorProvider() {
        wn0 wn0Var = this.C0;
        return wn0Var != null ? wn0Var : this.e0;
    }

    @Override // cf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // cf7
    public int getMenuMaxHeight() {
        return 0;
    }

    public x3b getMenuOverlay() {
        wfe wfeVar = this.h0;
        if (wfeVar != null) {
            return (x3b) wfeVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // cf7
    public bqd getMenuResourcesProvider() {
        return this.a;
    }

    @Override // cf7
    public int getMenuRise() {
        return 0;
    }

    @Override // cf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // cf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // cf7
    public View getMenuView() {
        j4b j4bVar;
        return (this.i0 == null || this.j0 != null || (j4bVar = this.c.a[0]) == null) ? this.d : j4bVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // cf7
    public x3b getOpenMenuOverlay() {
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

    public j4b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        j4b j4bVar = this.c.a[0];
        CharSequence text = j4bVar != null ? j4bVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        n3b n3bVar = this.c;
        n3bVar.c(0);
        return n3bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public j4b getTitleTextView() {
        return this.c.a[0];
    }

    public j4b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // cf7
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        u3b u3bVar = this.d;
        if (u3bVar != null) {
            u3bVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            an.x1(n7Var);
        }
        this.l0.a(true, N());
        t();
        this.b.b(true, N());
        q28.e().k(q28.A4, new Object[0]);
    }

    @Override // cf7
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
        x3b x3bVar = this.i0;
        if (x3bVar != null) {
            x3bVar.invalidate();
        }
    }

    @Override // cf7
    public final /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        n7 n7Var = this.s;
        int i = fqd.A6;
        bqd bqdVar = this.a;
        n7Var.setTextColor(fqd.u0(i, bqdVar));
        this.x.setTextColor(fqd.u0(i, bqdVar));
        this.s.setHintTextColor(fqd.u0(fqd.B6, bqdVar));
        this.s.setCursorColor(fqd.u0(i, bqdVar));
        this.s.setHighlightColor(fqd.u0(fqd.fg, bqdVar));
        this.s.setHandlesColor(fqd.u0(fqd.gg, bqdVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(fqd.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(fqd.d0(this.w0, 1, -1));
    }

    @Override // cf7
    public final boolean k() {
        return false;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        go0 go0Var = this.E0;
        if (go0Var == null) {
            go0Var = this.d0;
        }
        if (go0Var == null) {
            return null;
        }
        eo0 c = go0Var.c(x3bVar, null, false);
        c.q(this.e0);
        g09.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        q28.e().b(this, q28.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        q28.e().n(this, q28.w4);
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
                        h = g09.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (g09.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (g09.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        k3b k3bVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) k3bVar.b) != null;
        int M = ((rowHeight - an.M(46.0f)) / 2) + rowTop;
        f0(k3bVar, an.M(6.0f), M, 0);
        u3b u3bVar = this.d;
        int i11 = 8;
        float targetPillWidth = (u3bVar == null || u3bVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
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
                        iArr[i13] = cz6.d(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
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
        n3b n3bVar = this.c;
        if (n3bVar.e != max || n3bVar.f != max2) {
            n3bVar.e = max;
            n3bVar.f = max2;
            n3bVar.requestLayout();
        }
        f0(n3bVar, i14, rowTop, i14);
        n3bVar.getLayoutParams().height = rowHeight;
        u3b u3bVar2 = this.d;
        if (u3bVar2 != null) {
            f0(u3bVar2, i14, rowTop, an.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        u3b u3bVar3 = this.e;
        if (u3bVar3 != null) {
            f0(u3bVar3, i14, rowTop, an.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            u3b u3bVar4 = this.e;
            int M2 = an.M(18.0f) + ((int) (u3bVar4 != null ? u3bVar4.getTargetPillWidth() : 0.0f));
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
        r3b r3bVar = this.n;
        if (r3bVar != null) {
            f0(r3bVar, i3, M, an.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, r66 r66Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        r66Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        r3b r3bVar = this.n;
        if (r3bVar.c == q3b.a) {
            f = 0.6f;
        } else {
            visibleFactor = r3bVar.getShownFactor() * actionModeFactor;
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
        k3b k3bVar = this.b;
        Drawable drawable = (Drawable) k3bVar.b;
        boolean z = drawable != null;
        ag4 ag4Var = (ag4) k3bVar.f;
        if (drawable == null || !((o3b) k3bVar.h).N()) {
            k3bVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) k3bVar.b;
            k3bVar.c(mutate);
            k3bVar.c = drawable2;
            ag4Var.c(0.0f);
            ag4Var.a(1.0f);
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
        u3b u3bVar = this.d;
        if (u3bVar != null) {
            u3bVar.setEnabled(z);
        }
        r3b r3bVar = this.n;
        if (r3bVar != null) {
            r3bVar.setEnabled(z);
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

    @Override // cf7
    public void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = this.F0;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(wfe wfeVar) {
        this.h0 = wfeVar;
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
        if (view != null && !(view instanceof l3b)) {
            no6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.I;
        if (callback != null && callback != view) {
            ((xs9) ((l3b) callback)).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(dq4 dq4Var) {
        F();
        this.M.add(dq4Var);
        T();
    }

    public void setSearchItem(v3b v3bVar) {
        if (v3bVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = v3bVar;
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
        n3b n3bVar = this.c;
        j4b j4bVar = n3bVar.b;
        if (j4bVar == null || j4bVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(n3bVar.d, charSequence)) {
            if (TextUtils.equals(n3bVar.d, charSequence)) {
                return;
            }
            n3bVar.e(charSequence);
            return;
        }
        n3bVar.d = charSequence;
        j4b j4bVar2 = n3bVar.c;
        if (j4bVar2 == null) {
            j4bVar2 = n3bVar.b();
            n3bVar.c = j4bVar2;
        }
        j4b j4bVar3 = n3bVar.b;
        n3bVar.b = j4bVar2;
        n3bVar.c = j4bVar3;
        j4bVar2.animate().cancel();
        n3bVar.b.l(charSequence, false);
        n3bVar.b.setVisibility(0);
        n3bVar.b.setAlpha(0.0f);
        n3bVar.b.setTranslationY(an.M(6.0f));
        ViewPropertyAnimator duration = n3bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        c93 c93Var = c93.h;
        duration.setInterpolator(c93Var).start();
        j4bVar3.animate().cancel();
        j4bVar3.animate().alpha(0.0f).translationY(-an.M(6.0f)).setDuration(380L).setInterpolator(c93Var).withEndAction(new m3b(j4bVar3, (byte) 0)).start();
        n3bVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        n3b n3bVar = this.c;
        n3bVar.c(0);
        j4b[] j4bVarArr = n3bVar.a;
        j4b j4bVar = j4bVarArr[1];
        if (j4bVar != null) {
            j4bVar.animate().cancel();
            j4bVarArr[1].setVisibility(8);
        }
        j4bVarArr[0].animate().cancel();
        j4bVarArr[0].setAlpha(1.0f);
        j4bVarArr[0].setTranslationY(0.0f);
        j4bVarArr[0].k(charSequence);
        j4bVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        n3bVar.requestLayout();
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
        n3b n3bVar = this.c;
        a0(n3bVar, f4);
        n3bVar.setScaleX(V1);
        n3bVar.setScaleY(V1);
        s();
        u3b u3bVar = this.d;
        if (u3bVar != null) {
            u3bVar.setTranslationX(-G(false));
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
                    ((xs9) ((l3b) childAt)).setSearchCloseMorph(f5);
                    if (this.J) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        u3b u3bVar2 = this.e;
        if (u3bVar2 != null) {
            a0(u3bVar2, actionModeFactor);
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
        k3b k3bVar = this.b;
        if (((Drawable) k3bVar.b) != null) {
            k3bVar.setVisibility(0);
            k3bVar.setAlpha(1.0f);
            k3bVar.setScaleX(1.0f);
            k3bVar.setScaleY(1.0f);
        } else {
            k3bVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            k3bVar.setAlpha(actionModeFactor);
            k3bVar.setScaleX(an.V1(0.6f, 1.0f, actionModeFactor));
            k3bVar.setScaleY(an.V1(0.6f, 1.0f, actionModeFactor));
        }
        k3bVar.invalidate();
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

    @Override // ypd
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        u3b u3bVar = this.d;
        if (u3bVar != null) {
            u3bVar.h();
        }
        u3b u3bVar2 = this.e;
        if (u3bVar2 != null) {
            u3bVar2.h();
        }
        ip ipVar = this.f;
        if (ipVar != null) {
            ipVar.setTextColor(this.v0);
        }
        r3b r3bVar = this.n;
        if (r3bVar != null) {
            r3bVar.d();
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
            if (((dq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        x3b x3bVar = this.i0;
        if (x3bVar != null) {
            x3bVar.a(z);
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
                u3b u3bVar = this.d;
                boolean z2 = (u3bVar == null || u3bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                c93 c93Var = z2 ? c93.h : c93.f;
                bp0 bp0Var = this.k0;
                bp0Var.c = c93Var;
                ag4 ag4Var = bp0Var.h;
                if (ag4Var != null) {
                    ag4Var.c = c93Var;
                }
                long j = z2 ? 380L : 220L;
                bp0Var.d = j;
                if (ag4Var != null) {
                    ag4Var.d = j;
                }
                bp0Var.a(false, N());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((dq4) arrayList.get(i)).h) {
                            searchListener.j((dq4) arrayList.get(i));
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
        u3b u3bVar = this.d;
        float pillWidth = (u3bVar == null || u3bVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        u3b u3bVar2 = this.e;
        float pillWidth2 = u3bVar2 != null ? u3bVar2.getPillWidth() : 0.0f;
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
            float d = dd9.d(1.0f, V12, M2, (width - max) / 2.0f);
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

    @Override // cf7
    public View getMenuHostView() {
        return this;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
