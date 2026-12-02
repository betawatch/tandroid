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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class lqa extends FrameLayout implements y94, kr7, xsb, s57, ex5 {
    public boolean A0;
    public wl0 B0;
    public e25 C0;
    public int D0;
    public ImageView E;
    public final RectF E0;
    public View F;
    public final RectF F0;
    public boolean G;
    public float G0;
    public final RectF H;
    private final Path H0;
    public LinearLayout I;
    public final RectF I0;
    public final ArrayList J;
    public int J0;
    public sqa K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public ul0 P;
    public int P0;
    public ul0 Q;
    public ul0 R;
    public ul0 S;
    public ul0 T;
    public boolean U;
    public final lm V;
    public float W;
    public final atb a;
    public wl0 a0;
    public final hqa b;
    public zl0 b0;
    public final kqa c;
    public ml0 c0;
    public rqa d;
    public wl0 d0;
    public rqa e;
    public nhc e0;
    public hn f;
    public uqa f0;
    public r7 g0;
    public hn h;
    public final qm0 h0;
    public final qm0 i0;
    public final qm0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public oqa n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public FrameLayout r;
    public int r0;
    public l7 s;
    public int s0;
    public int t0;
    public int u0;
    public boolean v0;
    public ImageView w;
    public boolean w0;
    public TextView x;
    public boolean x0;
    public LinearLayout y;
    public boolean y0;
    public ml0 z0;

    public lqa(Context context, atb atbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        q53 q53Var = q53.h;
        this.V = new lm(this, 0L, 380L, q53Var);
        this.W = -1.0f;
        this.h0 = new qm0(0, this, q53Var, 380L, false);
        this.i0 = new qm0(1, this, q53Var, 380L, false);
        this.j0 = new qm0(2, this, q53Var, 250L, false);
        this.l0 = true;
        this.A0 = true;
        this.D0 = -1;
        this.E0 = new RectF();
        this.F0 = new RectF();
        this.G0 = 1.0f;
        this.H0 = new Path();
        this.I0 = new RectF();
        this.K0 = -1;
        this.M0 = 1.0f;
        this.a = atbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        kqa kqaVar = new kqa(this, context);
        this.c = kqaVar;
        addView(kqaVar, vxe.e(-1, -2, 51));
        hqa hqaVar = new hqa(this, context);
        this.b = hqaVar;
        hqaVar.setVisibility(8);
        hqaVar.setContentDescription(ue6.M0(2131754874, null));
        hqaVar.setOnClickListener(new gqa(this, (byte) 0));
        addView(hqaVar, vxe.e(46, 46, 51));
    }

    public static float I(float f, float f2, float f3, int i) {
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
        int i = this.D0;
        return i >= 0 ? i : a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (!this.l0) {
            return 0;
        }
        int i = this.K0;
        return i >= 0 ? i : gl.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n7 getSearchListener() {
        sqa sqaVar = this.K;
        if (sqaVar != null) {
            return sqaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return gl.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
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
        if (this.G == z) {
            return;
        }
        this.G = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = gl.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final rqa A() {
        if (this.e == null) {
            rqa rqaVar = new rqa(getContext(), this, true);
            this.e = rqaVar;
            View view = this.b;
            addView(rqaVar, indexOfChild(view), vxe.e(-2, -2, 53));
            hn hnVar = new hn(getContext(), true, true, true);
            this.f = hnVar;
            hnVar.setTextSize(gl.M(18.0f));
            this.f.setTypeface(gl.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, q53.h);
            addView(this.f, indexOfChild(view), vxe.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    public final void B() {
        wl0 wl0Var = this.d0;
        if (wl0Var == null) {
            wl0Var = this.a0;
        }
        if (wl0Var == null) {
            return;
        }
        ml0 ml0Var = this.c0;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        ul0 ul0Var = null;
        ul0 c = wl0Var.c(this, null, false);
        c.q(ml0Var);
        zo8.r(c, gl.M(23.0f), 6.0f);
        this.P = c;
        ul0 c2 = wl0Var.c(this, null, false);
        c2.q(ml0Var);
        zo8.r(c2, gl.M(23.0f), 6.0f);
        this.Q = c2;
        ul0 c3 = wl0Var.c(this, null, false);
        c3.q(ml0Var);
        zo8.r(c3, gl.M(23.0f), 6.0f);
        this.R = c3;
        ul0 c4 = wl0Var.c(this, null, false);
        c4.q(ml0Var);
        zo8.r(c4, gl.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            ul0Var = wl0Var.c(this, null, false);
            ul0Var.q(ml0Var);
            zo8.r(ul0Var, gl.M(23.0f), 6.0f);
        }
        this.T = ul0Var;
        this.W = gl.M(23.0f);
        invalidate();
    }

    public final oqa C(int i, String str, nqa nqaVar, mqa mqaVar) {
        lqa lqaVar;
        if (this.n == null) {
            Context context = getContext();
            if (nqaVar == null) {
                nqaVar = (nqa) lnd.j.a();
            }
            nqa nqaVar2 = nqaVar;
            if (mqaVar == null) {
                mqaVar = (mqa) lnd.k.a();
            }
            lqaVar = this;
            oqa oqaVar = new oqa(context, lqaVar, i, str, nqaVar2, mqaVar);
            lqaVar.n = oqaVar;
            lqaVar.addView(oqaVar, lqaVar.indexOfChild(lqaVar.b), vxe.e(-2, 46, 53));
            lqaVar.r();
        } else {
            lqaVar = this;
        }
        return lqaVar.n;
    }

    public final oqa E(String str) {
        return C(1, str, null, null);
    }

    public final rqa F() {
        if (this.d == null) {
            rqa rqaVar = new rqa(getContext(), this, false);
            this.d = rqaVar;
            addView(rqaVar, indexOfChild(this.b), vxe.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void G() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), vxe.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, vxe.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, vxe.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, gl.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, vxe.o(-2, -1));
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
        this.s.setCursorSize(gl.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 25));
        this.s.addTextChangedListener(new uk6(this, (byte) 14));
        this.y.addView(this.s, vxe.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(ue6.M0(2131752056, null));
        this.w.setOnClickListener(new gqa(this, b));
        this.r.addView(this.w, vxe.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(R.drawable.ic_close_white);
        this.E.setContentDescription(ue6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new gqa(this, (byte) 2));
        addView(this.E, vxe.e(46, 46, 53));
        i0();
        s();
        v(2, this.j0.e, 0.0f, null);
    }

    public final float H(boolean z) {
        float actionModeFactor;
        oqa oqaVar = this.n;
        if (oqaVar == null) {
            return 0.0f;
        }
        if (oqaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        oqa oqaVar2 = this.n;
        if (z) {
            actionModeFactor = oqaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * oqaVar2.getVisibleFactor();
        }
        return (gl.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float J(era eraVar) {
        return (this.c.getX() + (eraVar != null ? eraVar.getTextStartX() : r1.getWidth() / 2.0f)) - gl.M(18.0f);
    }

    public final float K(era eraVar) {
        return this.c.getX() + (eraVar != null ? eraVar.getTextStartX() : r2.getWidth() / 2.0f) + (eraVar != null ? eraVar.getSideDrawablesSize() + eraVar.getTextWidth() : 0) + gl.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((qj4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        rqa rqaVar = this.e;
        if (rqaVar == null || !this.O) {
            return;
        }
        this.O = false;
        rqaVar.f();
        this.i0.a(false, O());
        r();
        this.b.b(false, O());
        or7.e().k(or7.u4, new Object[0]);
    }

    public final boolean N() {
        return this.e != null && this.O;
    }

    public final boolean O() {
        return this.n0 && this.o0;
    }

    public final boolean P(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.E;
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
        gl.u1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
        if (this.f0 != null) {
            w(true);
            return true;
        }
        if (this.O || !this.N) {
            return false;
        }
        x(true);
        return true;
    }

    public final void T() {
        ArrayList arrayList;
        q7 q7Var;
        LinearLayout linearLayout = this.I;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.J;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((q7) this.I.getChildAt(childCount)).getFilter())) {
                this.I.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            qj4 qj4Var = (qj4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.I.getChildCount()) {
                    q7Var = null;
                    break;
                }
                q7Var = (q7) this.I.getChildAt(i2);
                if (q7Var.getFilter() == qj4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (q7Var == null) {
                qj4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(qj4Var);
                q7Var2.setOnClickListener(new f29(this, q7Var2, (byte) 13));
                this.I.addView(q7Var2, i, vxe.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.I.getChildCount()) {
            ((q7) this.I.getChildAt(i3)).setExpanded(i3 == this.I.getChildCount() - 1);
            i3++;
        }
        s();
    }

    public final void U(sqa sqaVar, r7 r7Var) {
        uqa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.U(null, null);
            return;
        }
        if (menuOverlay.d(sqaVar) && menuOverlay.I) {
            menuOverlay.a(true);
            return;
        }
        r7Var.z();
        o7 o7Var = r7Var.R;
        if (o7Var != null) {
            o7Var.h2();
        }
        r7Var.x0 = menuOverlay;
        r7Var.y0 = sqaVar;
        r7Var.U = false;
        menuOverlay.f(this, sqaVar, r7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        n7 searchListener;
        rqa rqaVar;
        boolean z3 = false;
        if (this.K == null || this.N || this.O || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        G();
        setSearchCloseCircle(this.F != null && ((rqaVar = this.d) == null || rqaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.N = true;
        u();
        rqa rqaVar2 = this.d;
        if (rqaVar2 != null) {
            rqaVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.M = null;
        this.s.requestFocus();
        if (z) {
            gl.F3(this.s);
        }
        rqa rqaVar3 = this.d;
        boolean z4 = (rqaVar3 == null || rqaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        q53 q53Var = z4 ? q53.h : q53.f;
        qm0 qm0Var = this.h0;
        qm0Var.c = q53Var;
        z94 z94Var = qm0Var.h;
        if (z94Var != null) {
            z94Var.c = q53Var;
        }
        long j = z4 ? 380L : 220L;
        qm0Var.d = j;
        if (z94Var != null) {
            z94Var.d = j;
        }
        if (z2 && O()) {
            z3 = true;
        }
        qm0Var.a(true, z3);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qj4 qj4Var = (qj4) arrayList.get(size);
            if (qj4Var.h) {
                X(qj4Var);
                return;
            }
        }
    }

    public final void X(qj4 qj4Var) {
        if (qj4Var.h && this.J.remove(qj4Var)) {
            T();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(qj4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        atb atbVar = this.a;
        if (!z) {
            this.p0 = etb.v0(etb.G6, atbVar);
        }
        if (!this.w0) {
            this.q0 = etb.v0(etb.y6, atbVar);
        }
        if (!this.x0) {
            this.r0 = etb.v0(etb.G6, atbVar);
        }
        this.s0 = etb.v0(etb.G6, atbVar);
        if (!this.y0) {
            this.t0 = etb.v0(etb.i6, atbVar);
        }
        this.u0 = etb.v0(etb.i6, atbVar);
    }

    public final void Z(int i, boolean z) {
        String E = ue6.E(i, ' ');
        A();
        this.f.c(E, z && O() && this.O, true);
    }

    @Override // s57
    public final boolean a() {
        return false;
    }

    @Override // s57
    public final void b(uqa uqaVar, r7 r7Var) {
        this.f0 = uqaVar;
        this.g0 = r7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
        if (this.N0 == f && this.O0 == i && this.P0 == i2) {
            return;
        }
        this.N0 = f;
        this.O0 = i;
        this.P0 = i2;
        q();
        invalidate();
    }

    @Override // s57
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = gl.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            y(rectF);
            return true;
        }
        float M2 = gl.M(23.0f);
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override // s57
    public final boolean d() {
        return true;
    }

    public final void d0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.q4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        uqa uqaVar;
        float f3;
        oqa oqaVar;
        this.n0 = this.o0;
        int M = gl.M(6.0f);
        float f4 = 2.0f;
        if (this.P != null) {
            hqa hqaVar = this.b;
            if (hqaVar.getVisibility() == 0 && hqaVar.getAlpha() > 0.0f) {
                float width = (hqaVar.getWidth() / 2.0f) + hqaVar.getX();
                float height = (hqaVar.getHeight() / 2.0f) + hqaVar.getY();
                float scaleX = hqaVar.getScaleX() * (hqaVar.getWidth() / 2.0f);
                float scaleY = hqaVar.getScaleY() * (hqaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (hqaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (oqaVar = this.n) != null && oqaVar.c == nqa.a && oqaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        kqa kqaVar = this.c;
        Runnable runnable = kqaVar.f;
        int[] iArr = kqaVar.n;
        boolean z = false;
        float d = this.V.d(runnable != null && iArr[0] == 1);
        if (this.T != null) {
            float alpha = kqaVar.getVisibility() == 0 ? kqaVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                era eraVar = kqaVar.a[i];
                if (eraVar != null && eraVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (d > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = eraVar.getAlpha() * (i == 0 ? d : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (J(eraVar) * alpha2) + f6;
                        f7 = (K(eraVar) * alpha2) + f7;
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
                RectF rectF = this.F0;
                c(null, rectF);
                float f8 = f6 / f5;
                rectF.left = f8;
                float f9 = f7 / f5;
                rectF.right = f9;
                this.T.setBounds(((int) f8) - M, ((int) rectF.top) - M, ((int) f9) + M, ((int) rectF.bottom) + M);
                ul0 ul0Var = this.T;
                uqa uqaVar2 = this.f0;
                int i2 = (int) (min * 255.0f);
                if ((uqaVar2 != null && this.g0 == null) && uqaVar2 != null && uqaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                ul0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float y = y(rectF2);
            r7 r7Var = this.g0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z = true;
            }
            if (y > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                ul0 ul0Var2 = this.Q;
                int i3 = (int) (y * f * this.G0);
                if (z && (uqaVar = this.f0) != null && uqaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                ul0Var2.setAlpha(i3);
                this.Q.draw(canvas);
            }
        }
        if (this.S != null) {
            RectF rectF3 = this.H;
            if (z(rectF3)) {
                this.S.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.S.setAlpha(or7.d4);
                this.S.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r7 r7Var;
        if (view == this.d && (r7Var = this.g0) != null && r7Var.getParent() == this.d) {
            return false;
        }
        if (view == this.c && this.f0 != null && this.g0 == null) {
            return false;
        }
        if (view != this.r || getSearchFactor() >= 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        RectF rectF = this.E0;
        y(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // s57
    public final boolean e(r7 r7Var) {
        return r7Var == null;
    }

    @Override // ex5
    public final void f(cx5 cx5Var) {
        oqa oqaVar;
        if (this.P != null) {
            hqa hqaVar = this.b;
            if (hqaVar.getVisibility() == 0 && hqaVar.getAlpha() > 0.0f) {
                p(hqaVar, cx5Var);
            }
        }
        if (this.R != null && (oqaVar = this.n) != null && oqaVar.c == nqa.a && oqaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, cx5Var);
        }
        ul0 ul0Var = this.Q;
        RectF rectF = this.I0;
        if (ul0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            cx5Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            cx5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof ul0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((ul0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                cx5Var.a(this.H0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(int i, Runnable runnable) {
        kqa kqaVar = this.c;
        kqaVar.f = runnable;
        invalidate();
        if (kqaVar.h == i && kqaVar.n[0] == i) {
            return;
        }
        kqaVar.h = i;
        kqaVar.a(0);
        kqaVar.requestLayout();
    }

    @Override // s57
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e == null || this.O) {
            return;
        }
        this.O = true;
        rqa rqaVar = this.d;
        if (rqaVar != null) {
            rqaVar.f();
        }
        l7 l7Var = this.s;
        if (l7Var != null && this.N) {
            gl.u1(l7Var);
        }
        this.i0.a(true, O());
        r();
        this.b.b(true, O());
        or7.e().k(or7.u4, new Object[0]);
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public rqa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public hn getActionModeTitle() {
        A();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // s57
    public int getButtonsGlassBackgroundColor() {
        ml0 ml0Var = this.c0;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        if (ml0Var != null) {
            return ml0Var.K1();
        }
        return 0;
    }

    @Override // s57
    public ml0 getButtonsGlassColorProvider() {
        ml0 ml0Var = this.c0;
        return ml0Var != null ? ml0Var : this.b0;
    }

    public oqa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public rqa getMenu() {
        return this.d;
    }

    @Override // s57
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // s57
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // s57
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // s57
    public ml0 getMenuGlassColorProvider() {
        ml0 ml0Var = this.z0;
        return ml0Var != null ? ml0Var : this.b0;
    }

    @Override // s57
    public int getMenuMaxHeight() {
        return 0;
    }

    public uqa getMenuOverlay() {
        nhc nhcVar = this.e0;
        if (nhcVar != null) {
            return (uqa) nhcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override // s57
    public atb getMenuResourcesProvider() {
        return this.a;
    }

    @Override // s57
    public int getMenuRise() {
        return 0;
    }

    @Override // s57
    public View getMenuView() {
        era eraVar;
        return (this.f0 == null || this.g0 != null || (eraVar = this.c.a[0]) == null) ? this.d : eraVar;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override // s57
    public uqa getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
    }

    public EditTextBoldCursor getSearchField() {
        G();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public era getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        era eraVar = this.c.a[0];
        CharSequence text = eraVar != null ? eraVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        kqa kqaVar = this.c;
        kqaVar.c(0);
        return kqaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public era getTitleTextView() {
        return this.c.a[0];
    }

    public era getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override // s57
    public final boolean h() {
        return false;
    }

    public final void h0() {
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        ul0 ul0Var2 = this.T;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        invalidate();
        uqa uqaVar = this.f0;
        if (uqaVar != null) {
            uqaVar.invalidate();
        }
    }

    @Override // s57
    public final boolean i() {
        return false;
    }

    public final void i0() {
        l7 l7Var = this.s;
        int i = etb.G6;
        atb atbVar = this.a;
        l7Var.setTextColor(etb.v0(i, atbVar));
        this.x.setTextColor(etb.v0(i, atbVar));
        this.s.setHintTextColor(etb.v0(etb.H6, atbVar));
        this.s.setCursorColor(etb.v0(i, atbVar));
        this.s.setHighlightColor(etb.v0(etb.lg, atbVar));
        this.s.setHandlesColor(etb.v0(etb.mg, atbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(etb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(etb.f0(this.t0, 1, -1));
    }

    @Override // s57
    public final boolean j(r7 r7Var) {
        return (r7Var == null && this.T == null) ? false : true;
    }

    @Override // s57
    public final ul0 k(uqa uqaVar) {
        wl0 wl0Var = this.B0;
        if (wl0Var == null) {
            wl0Var = this.a0;
        }
        if (wl0Var == null) {
            return null;
        }
        ul0 c = wl0Var.c(uqaVar, null, false);
        c.q(this.b0);
        zo8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override // s57
    public final boolean l() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0 = true;
        or7.e().b(this, or7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        or7.e().n(this, or7.q4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.N0 > 0.0f) {
            q();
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
                    g = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        g = zo8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (zo8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (zo8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i3 = rowTop + rowHeight + this.m0;
        hqa hqaVar = this.b;
        boolean z = ((Drawable) hqaVar.b) != null;
        int M = ((rowHeight - gl.M(46.0f)) / 2) + rowTop;
        e0(hqaVar, gl.M(6.0f), M, 0);
        rqa rqaVar = this.d;
        float targetPillWidth = (rqaVar == null || rqaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float H = H(true);
        int max = Math.max(Math.max(z ? gl.M(64.0f) : gl.M(18.0f), (targetPillWidth > 0.0f || H > 0.0f) ? gl.M(18.0f) + ((int) (targetPillWidth + H)) : 0), this.J0);
        kqa kqaVar = this.c;
        if (kqaVar.e != max) {
            kqaVar.e = max;
            kqaVar.requestLayout();
        }
        e0(kqaVar, 0, rowTop, 0);
        kqaVar.getLayoutParams().height = rowHeight;
        rqa rqaVar2 = this.d;
        if (rqaVar2 != null) {
            e0(rqaVar2, 0, rowTop, gl.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        rqa rqaVar3 = this.e;
        if (rqaVar3 != null) {
            e0(rqaVar3, 0, rowTop, gl.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            rqa rqaVar4 = this.e;
            int M2 = gl.M(18.0f) + ((int) (rqaVar4 != null ? rqaVar4.getTargetPillWidth() : 0.0f));
            hn hnVar = this.h;
            boolean z2 = (hnVar == null || hnVar.getTag() == null) ? false : true;
            hn hnVar2 = this.f;
            if (z2) {
                int i4 = (rowHeight / 2) + rowTop;
                e0(hnVar2, gl.M(66.0f), i4 - gl.M(22.0f), M2);
                this.f.getLayoutParams().height = gl.M(22.0f);
                e0(this.h, gl.M(66.0f), gl.M(1.0f) + i4, M2);
                this.h.getLayoutParams().height = gl.M(18.0f);
            } else {
                e0(hnVar2, gl.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            e0(frameLayout, (int) getSearchPillLeft(), M, gl.M(6.0f) + (this.G ? gl.M(52.0f) : 0));
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M, gl.M(6.0f));
        }
        oqa oqaVar = this.n;
        if (oqaVar != null) {
            e0(oqaVar, 0, M, gl.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, cx5 cx5Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        cx5Var.a(this.H0);
    }

    public final void q() {
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        float S1 = this.n.c == nqa.a ? gl.S1(0.6f, 1.0f, visibleFactor) : gl.S1(0.8f, 1.0f, actionModeFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            S1 *= gl.S1(1.0f, Math.min(1.0f, this.O0 / gl.M(46.0f)), this.N0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(gl.S1(0.0f, this.P0 - ((getRowHeight() - r2) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(S1);
        this.n.setScaleY(S1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f = 1.0f - actionModeFactor;
        float f2 = searchFactor * f;
        float f3 = (1.0f - searchFactor) * f;
        float f4 = this.M0 * f3;
        float S1 = gl.S1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        kqa kqaVar = this.c;
        a0(kqaVar, f4);
        kqaVar.setScaleX(S1);
        kqaVar.setScaleY(S1);
        q();
        rqa rqaVar = this.d;
        if (rqaVar != null) {
            rqaVar.setTranslationX(-H(false));
            a0(this.d, f3);
            float S12 = gl.S1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - gl.M(19.0f));
            this.d.setPivotY(r10.getHeight() / 2.0f);
            this.d.setScaleX(S12);
            this.d.setScaleY(S12);
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.F) {
                    float f5 = this.G ? f2 : 0.0f;
                    ((lh9) ((iqa) childAt)).setSearchCloseMorph(f5);
                    if (this.G) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        rqa rqaVar2 = this.e;
        if (rqaVar2 != null) {
            a0(rqaVar2, actionModeFactor);
            float S13 = gl.S1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - gl.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(S13);
            this.e.setScaleY(S13);
        }
        hn hnVar = this.f;
        if (hnVar != null) {
            a0(hnVar, actionModeFactor);
            this.f.setTranslationX((-gl.M(16.0f)) * f);
        }
        hn hnVar2 = this.h;
        if (hnVar2 != null) {
            a0(hnVar2, actionModeFactor);
            this.h.setTranslationX((-gl.M(16.0f)) * f);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            float f6 = this.G ? f2 : 0.0f;
            a0(imageView, f6);
            this.E.setScaleX(gl.S1(0.5f, 1.0f, f6));
            this.E.setScaleY(gl.S1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f2);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        hqa hqaVar = this.b;
        if (((Drawable) hqaVar.b) != null) {
            hqaVar.setVisibility(0);
            hqaVar.setAlpha(1.0f);
            hqaVar.setScaleX(1.0f);
            hqaVar.setScaleY(1.0f);
        } else {
            hqaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            hqaVar.setAlpha(actionModeFactor);
            hqaVar.setScaleX(gl.S1(0.6f, 1.0f, actionModeFactor));
            hqaVar.setScaleY(gl.S1(0.6f, 1.0f, actionModeFactor));
        }
        hqaVar.invalidate();
        invalidate();
    }

    public final void s() {
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (Q() && (searchListener == null || searchListener.m())) || L() || (searchListener != null && searchListener.d());
        this.j0.a(z, O() && this.N);
        this.w.setEnabled(z);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.k0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        r();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        setBackButtonDrawable(i != 0 ? getContext().getDrawable(i).mutate() : null);
    }

    public void setBackButtonImageAnimated(int i) {
        Drawable mutate = getContext().getDrawable(i).mutate();
        hqa hqaVar = this.b;
        Drawable drawable = (Drawable) hqaVar.b;
        boolean z = drawable != null;
        z94 z94Var = (z94) hqaVar.f;
        if (drawable == null || !((lqa) hqaVar.h).O()) {
            hqaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) hqaVar.b;
            hqaVar.c(mutate);
            hqaVar.c = drawable2;
            z94Var.c(0.0f);
            z94Var.a(1.0f);
        }
        if (z) {
            return;
        }
        r();
        requestLayout();
    }

    public void setButtonsGlass(wl0 wl0Var) {
        this.d0 = wl0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(ml0 ml0Var) {
        this.c0 = ml0Var;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.q(ml0Var);
            this.Q.q(ml0Var);
            this.R.q(ml0Var);
            this.S.q(ml0Var);
        }
        ul0 ul0Var2 = this.T;
        if (ul0Var2 != null) {
            ul0Var2.q(ml0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        rqa rqaVar = this.d;
        if (rqaVar != null) {
            rqaVar.setEnabled(z);
        }
        oqa oqaVar = this.n;
        if (oqaVar != null) {
            oqaVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.L0 = z;
    }

    public void setMenuGlassColorProvider(ml0 ml0Var) {
        this.z0 = ml0Var;
    }

    @Override // s57
    public void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.C0;
        if (e25Var != null) {
            e25Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(nhc nhcVar) {
        this.e0 = nhcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.G0 == f) {
            return;
        }
        this.G0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.l0 != z) {
            this.l0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof iqa)) {
            te6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.F;
        if (callback != null && callback != view) {
            ((lh9) ((iqa) callback)).setSearchCloseMorph(0.0f);
            a0(this.F, 1.0f);
        }
        this.F = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        G();
        this.x.setText(charSequence);
        this.x.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        s();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.L = charSequence;
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.M = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchFilter(qj4 qj4Var) {
        G();
        this.J.add(qj4Var);
        T();
    }

    public void setSearchItem(sqa sqaVar) {
        if (sqaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = sqaVar;
    }

    public void setStatusBarInset(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.d(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!O()) {
            setSubtitle(charSequence);
            return;
        }
        kqa kqaVar = this.c;
        era eraVar = kqaVar.b;
        if (eraVar == null || eraVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(kqaVar.d, charSequence)) {
            if (TextUtils.equals(kqaVar.d, charSequence)) {
                return;
            }
            kqaVar.d(charSequence);
            return;
        }
        kqaVar.d = charSequence;
        era eraVar2 = kqaVar.c;
        if (eraVar2 == null) {
            eraVar2 = kqaVar.b();
            kqaVar.c = eraVar2;
        }
        era eraVar3 = kqaVar.b;
        kqaVar.b = eraVar2;
        kqaVar.c = eraVar3;
        eraVar2.animate().cancel();
        kqaVar.b.l(charSequence, false);
        kqaVar.b.setVisibility(0);
        kqaVar.b.setAlpha(0.0f);
        kqaVar.b.setTranslationY(gl.M(6.0f));
        ViewPropertyAnimator duration = kqaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).start();
        eraVar3.animate().cancel();
        eraVar3.animate().alpha(0.0f).translationY(-gl.M(6.0f)).setDuration(380L).setInterpolator(q53Var).withEndAction(new jqa(eraVar3, (byte) 0)).start();
        kqaVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        kqa kqaVar = this.c;
        kqaVar.c(0);
        era[] eraVarArr = kqaVar.a;
        era eraVar = eraVarArr[1];
        if (eraVar != null) {
            eraVar.animate().cancel();
            eraVarArr[1].setVisibility(8);
        }
        eraVarArr[0].animate().cancel();
        eraVarArr[0].setAlpha(1.0f);
        eraVarArr[0].setTranslationY(0.0f);
        eraVarArr[0].k(charSequence);
        eraVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.f();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            B();
        }
    }

    public void setTitleMinSideInset(int i) {
        if (this.J0 != i) {
            this.J0 = i;
            requestLayout();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.M0 != f) {
            this.M0 = f;
            r();
        }
    }

    public final void t() {
        n7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            s();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void u() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((qj4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    @Override // xsb
    public final void updateColors() {
        Y();
        this.c.f();
        this.b.d();
        rqa rqaVar = this.d;
        if (rqaVar != null) {
            rqaVar.h();
        }
        rqa rqaVar2 = this.e;
        if (rqaVar2 != null) {
            rqaVar2.h();
        }
        hn hnVar = this.f;
        if (hnVar != null) {
            hnVar.setTextColor(this.s0);
        }
        oqa oqaVar = this.n;
        if (oqaVar != null) {
            oqaVar.c();
        }
        hn hnVar2 = this.h;
        if (hnVar2 != null) {
            hnVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
        }
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.Q;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.T;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        invalidate();
    }

    @Override // y94
    public void v(int i, float f, float f2, z94 z94Var) {
        if (i != 2) {
            r();
            return;
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.setAlpha(f);
            float f3 = (f * 0.5f) + 0.5f;
            this.w.setScaleX(f3);
            this.w.setScaleY(f3);
            this.w.setVisibility(this.G ? 8 : f > 0.0f ? 0 : 4);
        }
    }

    public final void w(boolean z) {
        uqa uqaVar = this.f0;
        if (uqaVar != null) {
            uqaVar.a(z);
        }
    }

    public final void x(boolean z) {
        if (this.N) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    gl.u1(this.s);
                }
                rqa rqaVar = this.d;
                boolean z2 = (rqaVar == null || rqaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                q53 q53Var = z2 ? q53.h : q53.f;
                qm0 qm0Var = this.h0;
                qm0Var.c = q53Var;
                z94 z94Var = qm0Var.h;
                if (z94Var != null) {
                    z94Var.c = q53Var;
                }
                long j = z2 ? 380L : 220L;
                qm0Var.d = j;
                if (z94Var != null) {
                    z94Var.d = j;
                }
                qm0Var.a(false, O());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((qj4) arrayList.get(i)).h) {
                            searchListener.j((qj4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                u();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float y(RectF rectF) {
        float f;
        float f2;
        float f3;
        int M = gl.M(6.0f);
        float M2 = gl.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        rqa rqaVar = this.d;
        float pillWidth = (rqaVar == null || rqaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        rqa rqaVar2 = this.e;
        float pillWidth2 = rqaVar2 != null ? rqaVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * gl.M(12.0f);
                float S1 = gl.S1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - S1, ((getWidth() - M) - (this.G ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + S1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = gl.S1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float S12 = gl.S1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - H(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (S12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float B = rw6.B(1.0f, S12, M2, (width - max) / 2.0f);
            float f11 = f10 - B;
            width = f10 + B;
            float f12 = M2 * S12;
            float f13 = rowHeight - f12;
            f3 = rowHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(gl.S1(max, getSearchPillLeft(), f5), gl.S1(f2, f8, f5), gl.S1(width, getWidth() - M, f5), gl.S1(f3, f9, f5));
        return gl.S1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.G || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = gl.M(6.0f);
        float M2 = gl.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.F;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            lh9 lh9Var = (lh9) ((iqa) view);
            float M3 = gl.M(6.0f);
            rectF.set(M3, M3, lh9Var.getWidth() - r0, lh9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(gl.S1(rectF.left, f, actionModeFactor), gl.S1(rectF.top, rowHeight - M2, actionModeFactor), gl.S1(rectF.right, width, actionModeFactor), gl.S1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    @Override // s57
    public View getMenuHostView() {
        return this;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
