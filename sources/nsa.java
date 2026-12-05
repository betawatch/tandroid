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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class nsa extends FrameLayout implements sa4, nt7, evb, x67, ky5 {
    public boolean A0;
    public jm0 B0;
    public i35 C0;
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
    public usa K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public hm0 P;
    public int P0;
    public hm0 Q;
    public hm0 R;
    public hm0 S;
    public hm0 T;
    public boolean U;
    public final um V;
    public float W;
    public final hvb a;
    public jm0 a0;
    public final jsa b;
    public mm0 b0;
    public final msa c;
    public zl0 c0;
    public tsa d;
    public jm0 d0;
    public tsa e;
    public xjc e0;
    public vn f;
    public wsa f0;
    public s7 g0;
    public vn h;
    public final dn0 h0;
    public final dn0 i0;
    public final dn0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public qsa n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public FrameLayout r;
    public int r0;
    public m7 s;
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
    public zl0 z0;

    public nsa(Context context, hvb hvbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        j63 j63Var = j63.h;
        this.V = new um(this, 0L, 380L, j63Var);
        this.W = -1.0f;
        this.h0 = new dn0(0, this, j63Var, 380L, false);
        this.i0 = new dn0(1, this, j63Var, 380L, false);
        this.j0 = new dn0(2, this, j63Var, 250L, false);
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
        this.a = hvbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        X();
        msa msaVar = new msa(this, context);
        this.c = msaVar;
        addView(msaVar, j0f.e(-1, -2, 51));
        jsa jsaVar = new jsa(this, context);
        this.b = jsaVar;
        jsaVar.setVisibility(8);
        jsaVar.setContentDescription(ag6.M0(2131754874, null));
        jsaVar.setOnClickListener(new isa(this, (byte) 0));
        addView(jsaVar, j0f.e(46, 46, 51));
    }

    public static float G(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void Z(View view, float f) {
        view.setAlpha(f);
        view.setVisibility(f > 0.0f ? 0 : 4);
    }

    public static void d0(View view, int i, int i2, int i3) {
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
        return i >= 0 ? i : pl.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o7 getSearchListener() {
        usa usaVar = this.K;
        if (usaVar != null) {
            return usaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return pl.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillLeft() {
        return H(this.c.a[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillRight() {
        return I(this.c.a[0]);
    }

    private void setSearchCloseCircle(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = pl.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public void A(int i, float f, float f2, ta4 ta4Var) {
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

    public final void B() {
        jm0 jm0Var = this.d0;
        if (jm0Var == null) {
            jm0Var = this.a0;
        }
        if (jm0Var == null) {
            return;
        }
        zl0 zl0Var = this.c0;
        if (zl0Var == null) {
            zl0Var = this.b0;
        }
        hm0 hm0Var = null;
        hm0 c = jm0Var.c(this, null, false);
        c.q(zl0Var);
        xq8.r(c, pl.M(23.0f), 6.0f);
        this.P = c;
        hm0 c2 = jm0Var.c(this, null, false);
        c2.q(zl0Var);
        xq8.r(c2, pl.M(23.0f), 6.0f);
        this.Q = c2;
        hm0 c3 = jm0Var.c(this, null, false);
        c3.q(zl0Var);
        xq8.r(c3, pl.M(23.0f), 6.0f);
        this.R = c3;
        hm0 c4 = jm0Var.c(this, null, false);
        c4.q(zl0Var);
        xq8.r(c4, pl.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            hm0Var = jm0Var.c(this, null, false);
            hm0Var.q(zl0Var);
            xq8.r(hm0Var, pl.M(23.0f), 6.0f);
        }
        this.T = hm0Var;
        this.W = pl.M(23.0f);
        invalidate();
    }

    public final qsa C(int i, String str, psa psaVar, osa osaVar) {
        nsa nsaVar;
        if (this.n == null) {
            Context context = getContext();
            if (psaVar == null) {
                psaVar = (psa) aqd.j.a();
            }
            psa psaVar2 = psaVar;
            if (osaVar == null) {
                osaVar = (osa) aqd.k.a();
            }
            nsaVar = this;
            qsa qsaVar = new qsa(context, nsaVar, i, str, psaVar2, osaVar);
            nsaVar.n = qsaVar;
            nsaVar.addView(qsaVar, nsaVar.indexOfChild(nsaVar.b), j0f.e(-2, 46, 53));
            nsaVar.r();
        } else {
            nsaVar = this;
        }
        return nsaVar.n;
    }

    public final tsa D() {
        if (this.d == null) {
            tsa tsaVar = new tsa(getContext(), this, false);
            this.d = tsaVar;
            addView(tsaVar, indexOfChild(this.b), j0f.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void E() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), j0f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, j0f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, j0f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, pl.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, j0f.o(-2, -1));
        m7 m7Var = new m7((byte) 7, context, this);
        this.s = m7Var;
        m7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        m7 m7Var2 = this.s;
        m7Var2.setInputType(m7Var2.getInputType() | TLObject.FLAG_19);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(pl.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new s6(this, (byte) 24));
        this.s.addTextChangedListener(new am6(this, (byte) 14));
        this.y.addView(this.s, j0f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(ag6.M0(2131752056, null));
        this.w.setOnClickListener(new isa(this, b));
        this.r.addView(this.w, j0f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(R.drawable.ic_close_white);
        this.E.setContentDescription(ag6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new isa(this, (byte) 2));
        addView(this.E, j0f.e(46, 46, 53));
        h0();
        s();
        A(2, this.j0.e, 0.0f, null);
    }

    public final float F(boolean z) {
        float actionModeFactor;
        qsa qsaVar = this.n;
        if (qsaVar == null) {
            return 0.0f;
        }
        if (qsaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        qsa qsaVar2 = this.n;
        if (z) {
            actionModeFactor = qsaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * qsaVar2.getVisibleFactor();
        }
        return (pl.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float H(gta gtaVar) {
        return (this.c.getX() + (gtaVar != null ? gtaVar.getTextStartX() : r1.getWidth() / 2.0f)) - pl.M(18.0f);
    }

    public final float I(gta gtaVar) {
        return this.c.getX() + (gtaVar != null ? gtaVar.getTextStartX() : r2.getWidth() / 2.0f) + (gtaVar != null ? gtaVar.getSideDrawablesSize() + gtaVar.getTextWidth() : 0) + pl.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((vk4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        tsa tsaVar = this.e;
        if (tsaVar == null || !this.O) {
            return;
        }
        this.O = false;
        tsaVar.f();
        this.i0.a(false, N());
        r();
        this.b.b(false, N());
        rt7.e().k(rt7.w4, new Object[0]);
    }

    public final boolean M() {
        return this.e != null && this.O;
    }

    public final boolean N() {
        return this.n0 && this.o0;
    }

    public final boolean O(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.E;
    }

    public final boolean P() {
        TextView textView = this.x;
        return textView != null && textView.getVisibility() == 0;
    }

    public final /* synthetic */ void Q(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent == null) {
                return;
            }
            if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                return;
            }
        }
        pl.v1(this.s);
        o7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean R() {
        if (this.f0 != null) {
            v(true);
            return true;
        }
        if (this.O || !this.N) {
            return false;
        }
        w(true);
        return true;
    }

    public final void S() {
        ArrayList arrayList;
        r7 r7Var;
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
            if (!arrayList.contains(((r7) this.I.getChildAt(childCount)).getFilter())) {
                this.I.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            vk4 vk4Var = (vk4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.I.getChildCount()) {
                    r7Var = null;
                    break;
                }
                r7Var = (r7) this.I.getChildAt(i2);
                if (r7Var.getFilter() == vk4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (r7Var == null) {
                vk4Var.getClass();
                r7 r7Var2 = new r7(getContext(), this.a);
                r7Var2.setData(vk4Var);
                r7Var2.setOnClickListener(new o39(this, r7Var2, (byte) 14));
                this.I.addView(r7Var2, i, j0f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.I.getChildCount()) {
            ((r7) this.I.getChildAt(i3)).setExpanded(i3 == this.I.getChildCount() - 1);
            i3++;
        }
        s();
    }

    public final void T(usa usaVar, s7 s7Var) {
        wsa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            s7Var.U(null, null);
            return;
        }
        if (menuOverlay.d(usaVar) && menuOverlay.I) {
            menuOverlay.a(true);
            return;
        }
        s7Var.z();
        p7 p7Var = s7Var.R;
        if (p7Var != null) {
            p7Var.f2();
        }
        s7Var.x0 = menuOverlay;
        s7Var.y0 = usaVar;
        s7Var.U = false;
        menuOverlay.f(this, usaVar, s7Var.getPopupLayout());
    }

    public final boolean U(boolean z, boolean z2) {
        o7 searchListener;
        tsa tsaVar;
        boolean z3 = false;
        if (this.K == null || this.N || this.O || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        E();
        setSearchCloseCircle(this.F != null && ((tsaVar = this.d) == null || tsaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.N = true;
        u();
        tsa tsaVar2 = this.d;
        if (tsaVar2 != null) {
            tsaVar2.f();
        }
        m7 m7Var = this.s;
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            charSequence = "";
        }
        m7Var.setText(charSequence);
        this.M = null;
        this.s.requestFocus();
        if (z) {
            pl.G3(this.s);
        }
        tsa tsaVar3 = this.d;
        boolean z4 = (tsaVar3 == null || tsaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        j63 j63Var = z4 ? j63.h : j63.f;
        dn0 dn0Var = this.h0;
        dn0Var.c = j63Var;
        ta4 ta4Var = dn0Var.h;
        if (ta4Var != null) {
            ta4Var.c = j63Var;
        }
        long j = z4 ? 380L : 220L;
        dn0Var.d = j;
        if (ta4Var != null) {
            ta4Var.d = j;
        }
        if (z2 && N()) {
            z3 = true;
        }
        dn0Var.a(true, z3);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void V() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vk4 vk4Var = (vk4) arrayList.get(size);
            if (vk4Var.h) {
                W(vk4Var);
                return;
            }
        }
    }

    public final void W(vk4 vk4Var) {
        if (vk4Var.h && this.J.remove(vk4Var)) {
            S();
        }
        o7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(vk4Var);
            searchListener.l(this.s);
        }
    }

    public final void X() {
        boolean z = this.v0;
        hvb hvbVar = this.a;
        if (!z) {
            this.p0 = lvb.v0(lvb.G6, hvbVar);
        }
        if (!this.w0) {
            this.q0 = lvb.v0(lvb.y6, hvbVar);
        }
        if (!this.x0) {
            this.r0 = lvb.v0(lvb.G6, hvbVar);
        }
        this.s0 = lvb.v0(lvb.G6, hvbVar);
        if (!this.y0) {
            this.t0 = lvb.v0(lvb.i6, hvbVar);
        }
        this.u0 = lvb.v0(lvb.i6, hvbVar);
    }

    public final void Y(int i, boolean z) {
        String E = ag6.E(i, ' ');
        z();
        this.f.c(E, z && N() && this.O, true);
    }

    @Override // x67
    public final boolean a() {
        return false;
    }

    public final void a0(float f, int i, int i2) {
        if (this.N0 == f && this.O0 == i && this.P0 == i2) {
            return;
        }
        this.N0 = f;
        this.O0 = i;
        this.P0 = i2;
        q();
        invalidate();
    }

    @Override // x67
    public final void b(wsa wsaVar, s7 s7Var) {
        this.f0 = wsaVar;
        this.g0 = s7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override // x67
    public final boolean c(s7 s7Var, RectF rectF) {
        if (s7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = pl.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (s7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            x(rectF);
            return true;
        }
        float M2 = pl.M(23.0f);
        View view = (View) s7Var.getParent();
        float width = (s7Var.getWidth() / 2.0f) + s7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override // x67
    public final boolean d() {
        return true;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.s4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        wsa wsaVar;
        float f3;
        qsa qsaVar;
        this.n0 = this.o0;
        int M = pl.M(6.0f);
        float f4 = 2.0f;
        if (this.P != null) {
            jsa jsaVar = this.b;
            if (jsaVar.getVisibility() == 0 && jsaVar.getAlpha() > 0.0f) {
                float width = (jsaVar.getWidth() / 2.0f) + jsaVar.getX();
                float height = (jsaVar.getHeight() / 2.0f) + jsaVar.getY();
                float scaleX = jsaVar.getScaleX() * (jsaVar.getWidth() / 2.0f);
                float scaleY = jsaVar.getScaleY() * (jsaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (jsaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (qsaVar = this.n) != null && qsaVar.c == psa.a && qsaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float G = G(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float G2 = G(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (G - scaleX2)) - M, ((int) (G2 - scaleY2)) - M, ((int) (G + scaleX2)) + M, ((int) (G2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        msa msaVar = this.c;
        Runnable runnable = msaVar.f;
        int[] iArr = msaVar.n;
        boolean z = false;
        float d = this.V.d(runnable != null && iArr[0] == 1);
        if (this.T != null) {
            float alpha = msaVar.getVisibility() == 0 ? msaVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                gta gtaVar = msaVar.a[i];
                if (gtaVar != null && gtaVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (d > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = gtaVar.getAlpha() * (i == 0 ? d : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (H(gtaVar) * alpha2) + f6;
                        f7 = (I(gtaVar) * alpha2) + f7;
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
                hm0 hm0Var = this.T;
                wsa wsaVar2 = this.f0;
                int i2 = (int) (min * 255.0f);
                if ((wsaVar2 != null && this.g0 == null) && wsaVar2 != null && wsaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                hm0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float x = x(rectF2);
            s7 s7Var = this.g0;
            if (s7Var != null && s7Var.getParent() == this.d) {
                z = true;
            }
            if (x > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                hm0 hm0Var2 = this.Q;
                int i3 = (int) (x * f * this.G0);
                if (z && (wsaVar = this.f0) != null && wsaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                hm0Var2.setAlpha(i3);
                this.Q.draw(canvas);
            }
        }
        if (this.S != null) {
            RectF rectF3 = this.H;
            if (y(rectF3)) {
                this.S.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.S.setAlpha(rt7.d4);
                this.S.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s7 s7Var;
        if (view == this.d && (s7Var = this.g0) != null && s7Var.getParent() == this.d) {
            return false;
        }
        if (view == this.c && this.f0 != null && this.g0 == null) {
            return false;
        }
        if (view != this.r || getSearchFactor() >= 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        RectF rectF = this.E0;
        x(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // x67
    public final boolean e(s7 s7Var) {
        return s7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(int i, Runnable runnable) {
        msa msaVar = this.c;
        msaVar.f = runnable;
        invalidate();
        if (msaVar.h == i && msaVar.n[0] == i) {
            return;
        }
        msaVar.h = i;
        msaVar.a(0);
        msaVar.requestLayout();
    }

    @Override // ky5
    public final void f(iy5 iy5Var) {
        qsa qsaVar;
        if (this.P != null) {
            jsa jsaVar = this.b;
            if (jsaVar.getVisibility() == 0 && jsaVar.getAlpha() > 0.0f) {
                p(jsaVar, iy5Var);
            }
        }
        if (this.R != null && (qsaVar = this.n) != null && qsaVar.c == psa.a && qsaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, iy5Var);
        }
        hm0 hm0Var = this.Q;
        RectF rectF = this.I0;
        if (hm0Var != null && x(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            iy5Var.a(this.H0);
        }
        if (this.S != null && y(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            iy5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof hm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((hm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                iy5Var.a(this.H0);
            }
        }
    }

    public final void f0() {
        if (this.e == null || this.O) {
            return;
        }
        this.O = true;
        tsa tsaVar = this.d;
        if (tsaVar != null) {
            tsaVar.f();
        }
        m7 m7Var = this.s;
        if (m7Var != null && this.N) {
            pl.v1(m7Var);
        }
        this.i0.a(true, N());
        r();
        this.b.b(true, N());
        rt7.e().k(rt7.w4, new Object[0]);
    }

    @Override // x67
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        hm0 hm0Var = this.P;
        if (hm0Var != null) {
            hm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        hm0 hm0Var2 = this.T;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        invalidate();
        wsa wsaVar = this.f0;
        if (wsaVar != null) {
            wsaVar.invalidate();
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public tsa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public vn getActionModeTitle() {
        z();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // x67
    public int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.c0;
        if (zl0Var == null) {
            zl0Var = this.b0;
        }
        if (zl0Var != null) {
            return zl0Var.Q1();
        }
        return 0;
    }

    @Override // x67
    public zl0 getButtonsGlassColorProvider() {
        zl0 zl0Var = this.c0;
        return zl0Var != null ? zl0Var : this.b0;
    }

    public qsa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public tsa getMenu() {
        return this.d;
    }

    @Override // x67
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // x67
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // x67
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // x67
    public zl0 getMenuGlassColorProvider() {
        zl0 zl0Var = this.z0;
        return zl0Var != null ? zl0Var : this.b0;
    }

    @Override // x67
    public int getMenuMaxHeight() {
        return 0;
    }

    public wsa getMenuOverlay() {
        xjc xjcVar = this.e0;
        if (xjcVar != null) {
            return (wsa) xjcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        x(rectF);
        return rectF.left;
    }

    @Override // x67
    public hvb getMenuResourcesProvider() {
        return this.a;
    }

    @Override // x67
    public int getMenuRise() {
        return 0;
    }

    @Override // x67
    public View getMenuView() {
        gta gtaVar;
        return (this.f0 == null || this.g0 != null || (gtaVar = this.c.a[0]) == null) ? this.d : gtaVar;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override // x67
    public wsa getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
    }

    public EditTextBoldCursor getSearchField() {
        E();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public gta getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        gta gtaVar = this.c.a[0];
        CharSequence text = gtaVar != null ? gtaVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        msa msaVar = this.c;
        msaVar.c(0);
        return msaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public gta getTitleTextView() {
        return this.c.a[0];
    }

    public gta getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override // x67
    public final boolean h() {
        return false;
    }

    public final void h0() {
        m7 m7Var = this.s;
        int i = lvb.G6;
        hvb hvbVar = this.a;
        m7Var.setTextColor(lvb.v0(i, hvbVar));
        this.x.setTextColor(lvb.v0(i, hvbVar));
        this.s.setHintTextColor(lvb.v0(lvb.H6, hvbVar));
        this.s.setCursorColor(lvb.v0(i, hvbVar));
        this.s.setHighlightColor(lvb.v0(lvb.lg, hvbVar));
        this.s.setHandlesColor(lvb.v0(lvb.mg, hvbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(lvb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(lvb.f0(this.t0, 1, -1));
    }

    @Override // x67
    public final boolean i() {
        return false;
    }

    @Override // x67
    public final boolean j(s7 s7Var) {
        return (s7Var == null && this.T == null) ? false : true;
    }

    @Override // x67
    public final hm0 k(wsa wsaVar) {
        jm0 jm0Var = this.B0;
        if (jm0Var == null) {
            jm0Var = this.a0;
        }
        if (jm0Var == null) {
            return null;
        }
        hm0 c = jm0Var.c(wsaVar, null, false);
        c.q(this.b0);
        xq8.r(c, pl.M(23.0f), 6.0f);
        return c;
    }

    @Override // x67
    public final boolean l() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0 = true;
        rt7.e().b(this, rt7.s4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        rt7.e().n(this, rt7.s4);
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
            if (!O(childAt) && childAt.getVisibility() != 8) {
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
                        g = xq8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (xq8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (xq8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        jsa jsaVar = this.b;
        boolean z = ((Drawable) jsaVar.b) != null;
        int M = ((rowHeight - pl.M(46.0f)) / 2) + rowTop;
        d0(jsaVar, pl.M(6.0f), M, 0);
        tsa tsaVar = this.d;
        float targetPillWidth = (tsaVar == null || tsaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float F = F(true);
        int max = Math.max(Math.max(z ? pl.M(64.0f) : pl.M(18.0f), (targetPillWidth > 0.0f || F > 0.0f) ? pl.M(18.0f) + ((int) (targetPillWidth + F)) : 0), this.J0);
        msa msaVar = this.c;
        if (msaVar.e != max) {
            msaVar.e = max;
            msaVar.requestLayout();
        }
        d0(msaVar, 0, rowTop, 0);
        msaVar.getLayoutParams().height = rowHeight;
        tsa tsaVar2 = this.d;
        if (tsaVar2 != null) {
            d0(tsaVar2, 0, rowTop, pl.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        tsa tsaVar3 = this.e;
        if (tsaVar3 != null) {
            d0(tsaVar3, 0, rowTop, pl.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            tsa tsaVar4 = this.e;
            int M2 = pl.M(18.0f) + ((int) (tsaVar4 != null ? tsaVar4.getTargetPillWidth() : 0.0f));
            vn vnVar = this.h;
            boolean z2 = (vnVar == null || vnVar.getTag() == null) ? false : true;
            vn vnVar2 = this.f;
            if (z2) {
                int i4 = (rowHeight / 2) + rowTop;
                d0(vnVar2, pl.M(66.0f), i4 - pl.M(22.0f), M2);
                this.f.getLayoutParams().height = pl.M(22.0f);
                d0(this.h, pl.M(66.0f), pl.M(1.0f) + i4, M2);
                this.h.getLayoutParams().height = pl.M(18.0f);
            } else {
                d0(vnVar2, pl.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            d0(frameLayout, (int) getSearchPillLeft(), M, pl.M(6.0f) + (this.G ? pl.M(52.0f) : 0));
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            d0(imageView, 0, M, pl.M(6.0f));
        }
        qsa qsaVar = this.n;
        if (qsaVar != null) {
            d0(qsaVar, 0, M, pl.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, iy5 iy5Var) {
        float G = G(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float G2 = G(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(G - scaleX, G2 - scaleY, G + scaleX, G2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        iy5Var.a(this.H0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Z(this.n, visibleFactor);
        qsa qsaVar = this.n;
        if (qsaVar.c == psa.a) {
            f = 0.6f;
        } else {
            visibleFactor = qsaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float T1 = pl.T1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            T1 *= pl.T1(1.0f, Math.min(1.0f, this.O0 / pl.M(46.0f)), this.N0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(pl.T1(0.0f, this.P0 - ((getRowHeight() - r2) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(T1);
        this.n.setScaleY(T1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f = 1.0f - actionModeFactor;
        float f2 = searchFactor * f;
        float f3 = (1.0f - searchFactor) * f;
        float f4 = this.M0 * f3;
        float T1 = pl.T1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        msa msaVar = this.c;
        Z(msaVar, f4);
        msaVar.setScaleX(T1);
        msaVar.setScaleY(T1);
        q();
        tsa tsaVar = this.d;
        if (tsaVar != null) {
            tsaVar.setTranslationX(-F(false));
            Z(this.d, f3);
            float T12 = pl.T1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - pl.M(19.0f));
            this.d.setPivotY(r10.getHeight() / 2.0f);
            this.d.setScaleX(T12);
            this.d.setScaleY(T12);
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.F) {
                    float f5 = this.G ? f2 : 0.0f;
                    ((hj9) ((ksa) childAt)).setSearchCloseMorph(f5);
                    if (this.G) {
                        Z(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                Z(childAt, f3);
            }
            i++;
        }
        tsa tsaVar2 = this.e;
        if (tsaVar2 != null) {
            Z(tsaVar2, actionModeFactor);
            float T13 = pl.T1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - pl.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(T13);
            this.e.setScaleY(T13);
        }
        vn vnVar = this.f;
        if (vnVar != null) {
            Z(vnVar, actionModeFactor);
            this.f.setTranslationX((-pl.M(16.0f)) * f);
        }
        vn vnVar2 = this.h;
        if (vnVar2 != null) {
            Z(vnVar2, actionModeFactor);
            this.h.setTranslationX((-pl.M(16.0f)) * f);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            float f6 = this.G ? f2 : 0.0f;
            Z(imageView, f6);
            this.E.setScaleX(pl.T1(0.5f, 1.0f, f6));
            this.E.setScaleY(pl.T1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Z(frameLayout, f2);
            RectF rectF = this.E0;
            x(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        jsa jsaVar = this.b;
        if (((Drawable) jsaVar.b) != null) {
            jsaVar.setVisibility(0);
            jsaVar.setAlpha(1.0f);
            jsaVar.setScaleX(1.0f);
            jsaVar.setScaleY(1.0f);
        } else {
            jsaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            jsaVar.setAlpha(actionModeFactor);
            jsaVar.setScaleX(pl.T1(0.6f, 1.0f, actionModeFactor));
            jsaVar.setScaleY(pl.T1(0.6f, 1.0f, actionModeFactor));
        }
        jsaVar.invalidate();
        invalidate();
    }

    public final void s() {
        if (this.s == null) {
            return;
        }
        o7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (P() && (searchListener == null || searchListener.m())) || K() || (searchListener != null && searchListener.d());
        this.j0.a(z, N() && this.N);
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
        jsa jsaVar = this.b;
        Drawable drawable = (Drawable) jsaVar.b;
        boolean z = drawable != null;
        ta4 ta4Var = (ta4) jsaVar.f;
        if (drawable == null || !((nsa) jsaVar.h).N()) {
            jsaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) jsaVar.b;
            jsaVar.c(mutate);
            jsaVar.c = drawable2;
            ta4Var.c(0.0f);
            ta4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        r();
        requestLayout();
    }

    public void setButtonsGlass(jm0 jm0Var) {
        this.d0 = jm0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(zl0 zl0Var) {
        this.c0 = zl0Var;
        if (zl0Var == null) {
            zl0Var = this.b0;
        }
        hm0 hm0Var = this.P;
        if (hm0Var != null) {
            hm0Var.q(zl0Var);
            this.Q.q(zl0Var);
            this.R.q(zl0Var);
            this.S.q(zl0Var);
        }
        hm0 hm0Var2 = this.T;
        if (hm0Var2 != null) {
            hm0Var2.q(zl0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        tsa tsaVar = this.d;
        if (tsaVar != null) {
            tsaVar.setEnabled(z);
        }
        qsa qsaVar = this.n;
        if (qsaVar != null) {
            qsaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(zl0 zl0Var) {
        this.z0 = zl0Var;
    }

    @Override // x67
    public void setMenuGlassFrostedProgress(float f) {
        i35 i35Var = this.C0;
        if (i35Var != null) {
            i35Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(xjc xjcVar) {
        this.e0 = xjcVar;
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
        if (view != null && !(view instanceof ksa)) {
            zf6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.F;
        if (callback != null && callback != view) {
            ((hj9) ((ksa) callback)).setSearchCloseMorph(0.0f);
            Z(this.F, 1.0f);
        }
        this.F = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        E();
        this.x.setText(charSequence);
        this.x.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        s();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.L = charSequence;
        m7 m7Var = this.s;
        if (m7Var != null) {
            m7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        m7 m7Var = this.s;
        if (m7Var == null) {
            this.M = charSequence;
            return;
        }
        m7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchFilter(vk4 vk4Var) {
        E();
        this.J.add(vk4Var);
        S();
    }

    public void setSearchItem(usa usaVar) {
        if (usaVar == null && this.K != null && this.N) {
            w(true);
        }
        this.K = usaVar;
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
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        msa msaVar = this.c;
        gta gtaVar = msaVar.b;
        if (gtaVar == null || gtaVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(msaVar.d, charSequence)) {
            if (TextUtils.equals(msaVar.d, charSequence)) {
                return;
            }
            msaVar.d(charSequence);
            return;
        }
        msaVar.d = charSequence;
        gta gtaVar2 = msaVar.c;
        if (gtaVar2 == null) {
            gtaVar2 = msaVar.b();
            msaVar.c = gtaVar2;
        }
        gta gtaVar3 = msaVar.b;
        msaVar.b = gtaVar2;
        msaVar.c = gtaVar3;
        gtaVar2.animate().cancel();
        msaVar.b.l(charSequence, false);
        msaVar.b.setVisibility(0);
        msaVar.b.setAlpha(0.0f);
        msaVar.b.setTranslationY(pl.M(6.0f));
        ViewPropertyAnimator duration = msaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).start();
        gtaVar3.animate().cancel();
        gtaVar3.animate().alpha(0.0f).translationY(-pl.M(6.0f)).setDuration(380L).setInterpolator(j63Var).withEndAction(new lsa(gtaVar3, (byte) 0)).start();
        msaVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        msa msaVar = this.c;
        msaVar.c(0);
        gta[] gtaVarArr = msaVar.a;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null) {
            gtaVar.animate().cancel();
            gtaVarArr[1].setVisibility(8);
        }
        gtaVarArr[0].animate().cancel();
        gtaVarArr[0].setAlpha(1.0f);
        gtaVarArr[0].setTranslationY(0.0f);
        gtaVarArr[0].k(charSequence);
        gtaVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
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
        o7 searchListener = getSearchListener();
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
            if (((vk4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    @Override // evb
    public final void updateColors() {
        X();
        this.c.f();
        this.b.d();
        tsa tsaVar = this.d;
        if (tsaVar != null) {
            tsaVar.h();
        }
        tsa tsaVar2 = this.e;
        if (tsaVar2 != null) {
            tsaVar2.h();
        }
        vn vnVar = this.f;
        if (vnVar != null) {
            vnVar.setTextColor(this.s0);
        }
        qsa qsaVar = this.n;
        if (qsaVar != null) {
            qsaVar.d();
        }
        vn vnVar2 = this.h;
        if (vnVar2 != null) {
            vnVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            h0();
        }
        hm0 hm0Var = this.P;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.Q;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        hm0 hm0Var3 = this.T;
        if (hm0Var3 != null) {
            hm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v(boolean z) {
        wsa wsaVar = this.f0;
        if (wsaVar != null) {
            wsaVar.a(z);
        }
    }

    public final void w(boolean z) {
        if (this.N) {
            o7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    pl.v1(this.s);
                }
                tsa tsaVar = this.d;
                boolean z2 = (tsaVar == null || tsaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                j63 j63Var = z2 ? j63.h : j63.f;
                dn0 dn0Var = this.h0;
                dn0Var.c = j63Var;
                ta4 ta4Var = dn0Var.h;
                if (ta4Var != null) {
                    ta4Var.c = j63Var;
                }
                long j = z2 ? 380L : 220L;
                dn0Var.d = j;
                if (ta4Var != null) {
                    ta4Var.d = j;
                }
                dn0Var.a(false, N());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((vk4) arrayList.get(i)).h) {
                            searchListener.j((vk4) arrayList.get(i));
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

    public final float x(RectF rectF) {
        float f;
        float f2;
        float f3;
        int M = pl.M(6.0f);
        float M2 = pl.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        tsa tsaVar = this.d;
        float pillWidth = (tsaVar == null || tsaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        tsa tsaVar2 = this.e;
        float pillWidth2 = tsaVar2 != null ? tsaVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * pl.M(12.0f);
                float T1 = pl.T1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - T1, ((getWidth() - M) - (this.G ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + T1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = pl.T1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float T12 = pl.T1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - F(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (T12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float B = wx6.B(1.0f, T12, M2, (width - max) / 2.0f);
            float f11 = f10 - B;
            width = f10 + B;
            float f12 = M2 * T12;
            float f13 = rowHeight - f12;
            f3 = rowHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(pl.T1(max, getSearchPillLeft(), f5), pl.T1(f2, f8, f5), pl.T1(width, getWidth() - M, f5), pl.T1(f3, f9, f5));
        return pl.T1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.G || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = pl.M(6.0f);
        float M2 = pl.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.F;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            hj9 hj9Var = (hj9) ((ksa) view);
            float M3 = pl.M(6.0f);
            rectF.set(M3, M3, hj9Var.getWidth() - r0, hj9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(pl.T1(rectF.left, f, actionModeFactor), pl.T1(rectF.top, rowHeight - M2, actionModeFactor), pl.T1(rectF.right, width, actionModeFactor), pl.T1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final tsa z() {
        if (this.e == null) {
            tsa tsaVar = new tsa(getContext(), this, true);
            this.e = tsaVar;
            View view = this.b;
            addView(tsaVar, indexOfChild(view), j0f.e(-2, -2, 53));
            vn vnVar = new vn(getContext(), true, true, true);
            this.f = vnVar;
            vnVar.setTextSize(pl.M(18.0f));
            this.f.setTypeface(pl.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, j63.h);
            addView(this.f, indexOfChild(view), j0f.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // x67
    public View getMenuHostView() {
        return this;
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
