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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class bra extends FrameLayout implements ta4, as7, ptb, n67, ay5 {
    public boolean A0;
    public jm0 B0;
    public a35 C0;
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
    public ira K;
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
    public final stb a;
    public jm0 a0;
    public final xqa b;
    public mm0 b0;
    public final ara c;
    public zl0 c0;
    public hra d;
    public jm0 d0;
    public hra e;
    public iic e0;
    public vn f;
    public kra f0;
    public r7 g0;
    public vn h;
    public final dn0 h0;
    public final dn0 i0;
    public final dn0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public era n;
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
    public zl0 z0;

    public bra(Context context, stb stbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        k63 k63Var = k63.h;
        this.V = new um(this, 0L, 380L, k63Var);
        this.W = -1.0f;
        this.h0 = new dn0(0, this, k63Var, 380L, false);
        this.i0 = new dn0(1, this, k63Var, 380L, false);
        this.j0 = new dn0(2, this, k63Var, 250L, false);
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
        this.a = stbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        X();
        ara araVar = new ara(this, context);
        this.c = araVar;
        addView(araVar, sye.e(-1, -2, 51));
        xqa xqaVar = new xqa(this, context);
        this.b = xqaVar;
        xqaVar.setVisibility(8);
        xqaVar.setContentDescription(qf6.M0(2131754874, null));
        xqaVar.setOnClickListener(new wqa(this, (byte) 0));
        addView(xqaVar, sye.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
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
    public n7 getSearchListener() {
        ira iraVar = this.K;
        if (iraVar != null) {
            return iraVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return pl.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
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

    public final void A() {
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
        op8.r(c, pl.M(23.0f), 6.0f);
        this.P = c;
        hm0 c2 = jm0Var.c(this, null, false);
        c2.q(zl0Var);
        op8.r(c2, pl.M(23.0f), 6.0f);
        this.Q = c2;
        hm0 c3 = jm0Var.c(this, null, false);
        c3.q(zl0Var);
        op8.r(c3, pl.M(23.0f), 6.0f);
        this.R = c3;
        hm0 c4 = jm0Var.c(this, null, false);
        c4.q(zl0Var);
        op8.r(c4, pl.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            hm0Var = jm0Var.c(this, null, false);
            hm0Var.q(zl0Var);
            op8.r(hm0Var, pl.M(23.0f), 6.0f);
        }
        this.T = hm0Var;
        this.W = pl.M(23.0f);
        invalidate();
    }

    public final era B(int i, String str, dra draVar, cra craVar) {
        bra braVar;
        if (this.n == null) {
            Context context = getContext();
            if (draVar == null) {
                draVar = (dra) kod.j.a();
            }
            dra draVar2 = draVar;
            if (craVar == null) {
                craVar = (cra) kod.k.a();
            }
            braVar = this;
            era eraVar = new era(context, braVar, i, str, draVar2, craVar);
            braVar.n = eraVar;
            braVar.addView(eraVar, braVar.indexOfChild(braVar.b), sye.e(-2, 46, 53));
            braVar.r();
        } else {
            braVar = this;
        }
        return braVar.n;
    }

    public final hra C() {
        if (this.d == null) {
            hra hraVar = new hra(getContext(), this, false);
            this.d = hraVar;
            addView(hraVar, indexOfChild(this.b), sye.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    @Override // ta4
    public void D(int i, float f, float f2, ua4 ua4Var) {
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

    public final void E() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), sye.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, sye.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, sye.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, pl.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, sye.o(-2, -1));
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
        this.s.setCursorSize(pl.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 25));
        this.s.addTextChangedListener(new ql6(this, (byte) 14));
        this.y.addView(this.s, sye.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(qf6.M0(2131752056, null));
        this.w.setOnClickListener(new wqa(this, b));
        this.r.addView(this.w, sye.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(R.drawable.ic_close_white);
        this.E.setContentDescription(qf6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new wqa(this, (byte) 2));
        addView(this.E, sye.e(46, 46, 53));
        h0();
        s();
        D(2, this.j0.e, 0.0f, null);
    }

    public final float F(boolean z) {
        float actionModeFactor;
        era eraVar = this.n;
        if (eraVar == null) {
            return 0.0f;
        }
        if (eraVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        era eraVar2 = this.n;
        if (z) {
            actionModeFactor = eraVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * eraVar2.getVisibleFactor();
        }
        return (pl.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(ura uraVar) {
        return (this.c.getX() + (uraVar != null ? uraVar.getTextStartX() : r1.getWidth() / 2.0f)) - pl.M(18.0f);
    }

    public final float J(ura uraVar) {
        return this.c.getX() + (uraVar != null ? uraVar.getTextStartX() : r2.getWidth() / 2.0f) + (uraVar != null ? uraVar.getSideDrawablesSize() + uraVar.getTextWidth() : 0) + pl.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((kk4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        hra hraVar = this.e;
        if (hraVar == null || !this.O) {
            return;
        }
        this.O = false;
        hraVar.f();
        this.i0.a(false, N());
        r();
        this.b.b(false, N());
        es7.e().k(es7.u4, new Object[0]);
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
        n7 searchListener = getSearchListener();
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
            kk4 kk4Var = (kk4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.I.getChildCount()) {
                    q7Var = null;
                    break;
                }
                q7Var = (q7) this.I.getChildAt(i2);
                if (q7Var.getFilter() == kk4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (q7Var == null) {
                kk4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(kk4Var);
                q7Var2.setOnClickListener(new w29(this, q7Var2, (byte) 13));
                this.I.addView(q7Var2, i, sye.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.I.getChildCount()) {
            ((q7) this.I.getChildAt(i3)).setExpanded(i3 == this.I.getChildCount() - 1);
            i3++;
        }
        s();
    }

    public final void T(ira iraVar, r7 r7Var) {
        kra menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.U(null, null);
            return;
        }
        if (menuOverlay.d(iraVar) && menuOverlay.I) {
            menuOverlay.a(true);
            return;
        }
        r7Var.z();
        o7 o7Var = r7Var.R;
        if (o7Var != null) {
            o7Var.Z();
        }
        r7Var.x0 = menuOverlay;
        r7Var.y0 = iraVar;
        r7Var.U = false;
        menuOverlay.f(this, iraVar, r7Var.getPopupLayout());
    }

    public final boolean U(boolean z, boolean z2) {
        n7 searchListener;
        hra hraVar;
        boolean z3 = false;
        if (this.K == null || this.N || this.O || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        E();
        setSearchCloseCircle(this.F != null && ((hraVar = this.d) == null || hraVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.N = true;
        u();
        hra hraVar2 = this.d;
        if (hraVar2 != null) {
            hraVar2.f();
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
            pl.G3(this.s);
        }
        hra hraVar3 = this.d;
        boolean z4 = (hraVar3 == null || hraVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        k63 k63Var = z4 ? k63.h : k63.f;
        dn0 dn0Var = this.h0;
        dn0Var.c = k63Var;
        ua4 ua4Var = dn0Var.h;
        if (ua4Var != null) {
            ua4Var.c = k63Var;
        }
        long j = z4 ? 380L : 220L;
        dn0Var.d = j;
        if (ua4Var != null) {
            ua4Var.d = j;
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
            kk4 kk4Var = (kk4) arrayList.get(size);
            if (kk4Var.h) {
                W(kk4Var);
                return;
            }
        }
    }

    public final void W(kk4 kk4Var) {
        if (kk4Var.h && this.J.remove(kk4Var)) {
            S();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(kk4Var);
            searchListener.l(this.s);
        }
    }

    public final void X() {
        boolean z = this.v0;
        stb stbVar = this.a;
        if (!z) {
            this.p0 = wtb.v0(wtb.G6, stbVar);
        }
        if (!this.w0) {
            this.q0 = wtb.v0(wtb.y6, stbVar);
        }
        if (!this.x0) {
            this.r0 = wtb.v0(wtb.G6, stbVar);
        }
        this.s0 = wtb.v0(wtb.G6, stbVar);
        if (!this.y0) {
            this.t0 = wtb.v0(wtb.i6, stbVar);
        }
        this.u0 = wtb.v0(wtb.i6, stbVar);
    }

    public final void Y(int i, boolean z) {
        String E = qf6.E(i, ' ');
        z();
        this.f.c(E, z && N() && this.O, true);
    }

    @Override // n67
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

    @Override // n67
    public final void b(kra kraVar, r7 r7Var) {
        this.f0 = kraVar;
        this.g0 = r7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override // n67
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = pl.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            x(rectF);
            return true;
        }
        float M2 = pl.M(23.0f);
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override // n67
    public final boolean d() {
        return true;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.q4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        kra kraVar;
        float f3;
        era eraVar;
        this.n0 = this.o0;
        int M = pl.M(6.0f);
        float f4 = 2.0f;
        if (this.P != null) {
            xqa xqaVar = this.b;
            if (xqaVar.getVisibility() == 0 && xqaVar.getAlpha() > 0.0f) {
                float width = (xqaVar.getWidth() / 2.0f) + xqaVar.getX();
                float height = (xqaVar.getHeight() / 2.0f) + xqaVar.getY();
                float scaleX = xqaVar.getScaleX() * (xqaVar.getWidth() / 2.0f);
                float scaleY = xqaVar.getScaleY() * (xqaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (xqaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (eraVar = this.n) != null && eraVar.c == dra.a && eraVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        ara araVar = this.c;
        Runnable runnable = araVar.f;
        int[] iArr = araVar.n;
        boolean z = false;
        float d = this.V.d(runnable != null && iArr[0] == 1);
        if (this.T != null) {
            float alpha = araVar.getVisibility() == 0 ? araVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                ura uraVar = araVar.a[i];
                if (uraVar != null && uraVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (d > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = uraVar.getAlpha() * (i == 0 ? d : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(uraVar) * alpha2) + f6;
                        f7 = (J(uraVar) * alpha2) + f7;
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
                kra kraVar2 = this.f0;
                int i2 = (int) (min * 255.0f);
                if ((kraVar2 != null && this.g0 == null) && kraVar2 != null && kraVar2.getGlassAlpha() >= 1.0f) {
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
            r7 r7Var = this.g0;
            if (r7Var != null && r7Var.getParent() == this.d) {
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
                if (z && (kraVar = this.f0) != null && kraVar.getGlassAlpha() >= 1.0f) {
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
                this.S.setAlpha(es7.d4);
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
        x(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // n67
    public final boolean e(r7 r7Var) {
        return r7Var == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(int i, Runnable runnable) {
        ara araVar = this.c;
        araVar.f = runnable;
        invalidate();
        if (araVar.h == i && araVar.n[0] == i) {
            return;
        }
        araVar.h = i;
        araVar.a(0);
        araVar.requestLayout();
    }

    @Override // ay5
    public final void f(yx5 yx5Var) {
        era eraVar;
        if (this.P != null) {
            xqa xqaVar = this.b;
            if (xqaVar.getVisibility() == 0 && xqaVar.getAlpha() > 0.0f) {
                p(xqaVar, yx5Var);
            }
        }
        if (this.R != null && (eraVar = this.n) != null && eraVar.c == dra.a && eraVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, yx5Var);
        }
        hm0 hm0Var = this.Q;
        RectF rectF = this.I0;
        if (hm0Var != null && x(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            yx5Var.a(this.H0);
        }
        if (this.S != null && y(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            yx5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof hm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((hm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                yx5Var.a(this.H0);
            }
        }
    }

    public final void f0() {
        if (this.e == null || this.O) {
            return;
        }
        this.O = true;
        hra hraVar = this.d;
        if (hraVar != null) {
            hraVar.f();
        }
        l7 l7Var = this.s;
        if (l7Var != null && this.N) {
            pl.v1(l7Var);
        }
        this.i0.a(true, N());
        r();
        this.b.b(true, N());
        es7.e().k(es7.u4, new Object[0]);
    }

    @Override // n67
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
        kra kraVar = this.f0;
        if (kraVar != null) {
            kraVar.invalidate();
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public hra getActionMode() {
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

    @Override // n67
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

    @Override // n67
    public zl0 getButtonsGlassColorProvider() {
        zl0 zl0Var = this.c0;
        return zl0Var != null ? zl0Var : this.b0;
    }

    public era getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public hra getMenu() {
        return this.d;
    }

    @Override // n67
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // n67
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // n67
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // n67
    public zl0 getMenuGlassColorProvider() {
        zl0 zl0Var = this.z0;
        return zl0Var != null ? zl0Var : this.b0;
    }

    @Override // n67
    public int getMenuMaxHeight() {
        return 0;
    }

    public kra getMenuOverlay() {
        iic iicVar = this.e0;
        if (iicVar != null) {
            return (kra) iicVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        x(rectF);
        return rectF.left;
    }

    @Override // n67
    public stb getMenuResourcesProvider() {
        return this.a;
    }

    @Override // n67
    public int getMenuRise() {
        return 0;
    }

    @Override // n67
    public View getMenuView() {
        ura uraVar;
        return (this.f0 == null || this.g0 != null || (uraVar = this.c.a[0]) == null) ? this.d : uraVar;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override // n67
    public kra getOpenMenuOverlay() {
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

    public ura getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        ura uraVar = this.c.a[0];
        CharSequence text = uraVar != null ? uraVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        ara araVar = this.c;
        araVar.c(0);
        return araVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public ura getTitleTextView() {
        return this.c.a[0];
    }

    public ura getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override // n67
    public final boolean h() {
        return false;
    }

    public final void h0() {
        l7 l7Var = this.s;
        int i = wtb.G6;
        stb stbVar = this.a;
        l7Var.setTextColor(wtb.v0(i, stbVar));
        this.x.setTextColor(wtb.v0(i, stbVar));
        this.s.setHintTextColor(wtb.v0(wtb.H6, stbVar));
        this.s.setCursorColor(wtb.v0(i, stbVar));
        this.s.setHighlightColor(wtb.v0(wtb.lg, stbVar));
        this.s.setHandlesColor(wtb.v0(wtb.mg, stbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(wtb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(wtb.f0(this.t0, 1, -1));
    }

    @Override // n67
    public final boolean i() {
        return false;
    }

    @Override // n67
    public final boolean j(r7 r7Var) {
        return (r7Var == null && this.T == null) ? false : true;
    }

    @Override // n67
    public final hm0 k(kra kraVar) {
        jm0 jm0Var = this.B0;
        if (jm0Var == null) {
            jm0Var = this.a0;
        }
        if (jm0Var == null) {
            return null;
        }
        hm0 c = jm0Var.c(kraVar, null, false);
        c.q(this.b0);
        op8.r(c, pl.M(23.0f), 6.0f);
        return c;
    }

    @Override // n67
    public final boolean l() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0 = true;
        es7.e().b(this, es7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        es7.e().n(this, es7.q4);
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
                        g = op8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (op8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (op8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        xqa xqaVar = this.b;
        boolean z = ((Drawable) xqaVar.b) != null;
        int M = ((rowHeight - pl.M(46.0f)) / 2) + rowTop;
        d0(xqaVar, pl.M(6.0f), M, 0);
        hra hraVar = this.d;
        float targetPillWidth = (hraVar == null || hraVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float F = F(true);
        int max = Math.max(Math.max(z ? pl.M(64.0f) : pl.M(18.0f), (targetPillWidth > 0.0f || F > 0.0f) ? pl.M(18.0f) + ((int) (targetPillWidth + F)) : 0), this.J0);
        ara araVar = this.c;
        if (araVar.e != max) {
            araVar.e = max;
            araVar.requestLayout();
        }
        d0(araVar, 0, rowTop, 0);
        araVar.getLayoutParams().height = rowHeight;
        hra hraVar2 = this.d;
        if (hraVar2 != null) {
            d0(hraVar2, 0, rowTop, pl.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        hra hraVar3 = this.e;
        if (hraVar3 != null) {
            d0(hraVar3, 0, rowTop, pl.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            hra hraVar4 = this.e;
            int M2 = pl.M(18.0f) + ((int) (hraVar4 != null ? hraVar4.getTargetPillWidth() : 0.0f));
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
        era eraVar = this.n;
        if (eraVar != null) {
            d0(eraVar, 0, M, pl.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, yx5 yx5Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        yx5Var.a(this.H0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Z(this.n, visibleFactor);
        era eraVar = this.n;
        if (eraVar.c == dra.a) {
            f = 0.6f;
        } else {
            visibleFactor = eraVar.getShownFactor() * actionModeFactor;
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
        ara araVar = this.c;
        Z(araVar, f4);
        araVar.setScaleX(T1);
        araVar.setScaleY(T1);
        q();
        hra hraVar = this.d;
        if (hraVar != null) {
            hraVar.setTranslationX(-F(false));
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
                    ((bi9) ((yqa) childAt)).setSearchCloseMorph(f5);
                    if (this.G) {
                        Z(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                Z(childAt, f3);
            }
            i++;
        }
        hra hraVar2 = this.e;
        if (hraVar2 != null) {
            Z(hraVar2, actionModeFactor);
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
        xqa xqaVar = this.b;
        if (((Drawable) xqaVar.b) != null) {
            xqaVar.setVisibility(0);
            xqaVar.setAlpha(1.0f);
            xqaVar.setScaleX(1.0f);
            xqaVar.setScaleY(1.0f);
        } else {
            xqaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            xqaVar.setAlpha(actionModeFactor);
            xqaVar.setScaleX(pl.T1(0.6f, 1.0f, actionModeFactor));
            xqaVar.setScaleY(pl.T1(0.6f, 1.0f, actionModeFactor));
        }
        xqaVar.invalidate();
        invalidate();
    }

    public final void s() {
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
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
        xqa xqaVar = this.b;
        Drawable drawable = (Drawable) xqaVar.b;
        boolean z = drawable != null;
        ua4 ua4Var = (ua4) xqaVar.f;
        if (drawable == null || !((bra) xqaVar.h).N()) {
            xqaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) xqaVar.b;
            xqaVar.c(mutate);
            xqaVar.c = drawable2;
            ua4Var.c(0.0f);
            ua4Var.a(1.0f);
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
            A();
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
        hra hraVar = this.d;
        if (hraVar != null) {
            hraVar.setEnabled(z);
        }
        era eraVar = this.n;
        if (eraVar != null) {
            eraVar.setEnabled(z);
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

    @Override // n67
    public void setMenuGlassFrostedProgress(float f) {
        a35 a35Var = this.C0;
        if (a35Var != null) {
            a35Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(iic iicVar) {
        this.e0 = iicVar;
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
        if (view != null && !(view instanceof yqa)) {
            pf6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.F;
        if (callback != null && callback != view) {
            ((bi9) ((yqa) callback)).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(kk4 kk4Var) {
        E();
        this.J.add(kk4Var);
        S();
    }

    public void setSearchItem(ira iraVar) {
        if (iraVar == null && this.K != null && this.N) {
            w(true);
        }
        this.K = iraVar;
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
        ara araVar = this.c;
        ura uraVar = araVar.b;
        if (uraVar == null || uraVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(araVar.d, charSequence)) {
            if (TextUtils.equals(araVar.d, charSequence)) {
                return;
            }
            araVar.d(charSequence);
            return;
        }
        araVar.d = charSequence;
        ura uraVar2 = araVar.c;
        if (uraVar2 == null) {
            uraVar2 = araVar.b();
            araVar.c = uraVar2;
        }
        ura uraVar3 = araVar.b;
        araVar.b = uraVar2;
        araVar.c = uraVar3;
        uraVar2.animate().cancel();
        araVar.b.l(charSequence, false);
        araVar.b.setVisibility(0);
        araVar.b.setAlpha(0.0f);
        araVar.b.setTranslationY(pl.M(6.0f));
        ViewPropertyAnimator duration = araVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).start();
        uraVar3.animate().cancel();
        uraVar3.animate().alpha(0.0f).translationY(-pl.M(6.0f)).setDuration(380L).setInterpolator(k63Var).withEndAction(new zqa(uraVar3, (byte) 0)).start();
        araVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        ara araVar = this.c;
        araVar.c(0);
        ura[] uraVarArr = araVar.a;
        ura uraVar = uraVarArr[1];
        if (uraVar != null) {
            uraVar.animate().cancel();
            uraVarArr[1].setVisibility(8);
        }
        uraVarArr[0].animate().cancel();
        uraVarArr[0].setAlpha(1.0f);
        uraVarArr[0].setTranslationY(0.0f);
        uraVarArr[0].k(charSequence);
        uraVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.f();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            A();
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
            if (((kk4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    @Override // ptb
    public final void updateColors() {
        X();
        this.c.f();
        this.b.d();
        hra hraVar = this.d;
        if (hraVar != null) {
            hraVar.h();
        }
        hra hraVar2 = this.e;
        if (hraVar2 != null) {
            hraVar2.h();
        }
        vn vnVar = this.f;
        if (vnVar != null) {
            vnVar.setTextColor(this.s0);
        }
        era eraVar = this.n;
        if (eraVar != null) {
            eraVar.d();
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
        kra kraVar = this.f0;
        if (kraVar != null) {
            kraVar.a(z);
        }
    }

    public final void w(boolean z) {
        if (this.N) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    pl.v1(this.s);
                }
                hra hraVar = this.d;
                boolean z2 = (hraVar == null || hraVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                k63 k63Var = z2 ? k63.h : k63.f;
                dn0 dn0Var = this.h0;
                dn0Var.c = k63Var;
                ua4 ua4Var = dn0Var.h;
                if (ua4Var != null) {
                    ua4Var.c = k63Var;
                }
                long j = z2 ? 380L : 220L;
                dn0Var.d = j;
                if (ua4Var != null) {
                    ua4Var.d = j;
                }
                dn0Var.a(false, N());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((kk4) arrayList.get(i)).h) {
                            searchListener.j((kk4) arrayList.get(i));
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
        hra hraVar = this.d;
        float pillWidth = (hraVar == null || hraVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        hra hraVar2 = this.e;
        float pillWidth2 = hraVar2 != null ? hraVar2.getPillWidth() : 0.0f;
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
            float z = x07.z(1.0f, T12, M2, (width - max) / 2.0f);
            float f11 = f10 - z;
            width = f10 + z;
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
            bi9 bi9Var = (bi9) ((yqa) view);
            float M3 = pl.M(6.0f);
            rectF.set(M3, M3, bi9Var.getWidth() - r0, bi9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(pl.T1(rectF.left, f, actionModeFactor), pl.T1(rectF.top, rowHeight - M2, actionModeFactor), pl.T1(rectF.right, width, actionModeFactor), pl.T1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final hra z() {
        if (this.e == null) {
            hra hraVar = new hra(getContext(), this, true);
            this.e = hraVar;
            View view = this.b;
            addView(hraVar, indexOfChild(view), sye.e(-2, -2, 53));
            vn vnVar = new vn(getContext(), true, true, true);
            this.f = vnVar;
            vnVar.setTextSize(pl.M(18.0f));
            this.f.setTypeface(pl.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, k63.h);
            addView(this.f, indexOfChild(view), sye.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // n67
    public View getMenuHostView() {
        return this;
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
