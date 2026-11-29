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
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class eoa extends FrameLayout implements v94, kp7, tqb, m47, yv5 {
    public final RectF A0;
    public int B0;
    public boolean C0;
    public float D0;
    public ImageView E;
    public View F;
    public boolean G;
    public final RectF H;
    public moa I;
    public CharSequence J;
    public CharSequence K;
    public boolean L;
    public boolean M;
    public jm0 N;
    public jm0 O;
    public jm0 P;
    public jm0 Q;
    public float R;
    public lm0 S;
    public om0 T;
    public bm0 U;
    public lm0 V;
    public jfc W;
    public final wqb a;
    public ooa a0;
    public final boa b;
    public r7 b0;
    public final zb8 c;
    public final fn0 c0;
    public loa d;
    public final fn0 d0;
    public loa e;
    public final fn0 e0;
    public jo f;
    public d6 f0;
    public boolean g0;
    public jo h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public hoa n;
    public int n0;
    public int o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public l7 s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public lm0 v0;
    public ImageView w;
    public i15 w0;
    public TextView x;
    public final RectF x0;
    public LinearLayout y;
    public float y0;
    private final Path z0;

    public eoa(Context context, wqb wqbVar) {
        super(context);
        this.H = new RectF();
        this.R = -1.0f;
        r53 r53Var = r53.h;
        this.c0 = new fn0(0, this, r53Var, 380L, false);
        this.d0 = new fn0(1, this, r53Var, 380L, false);
        this.e0 = new fn0(2, this, r53Var, 250L, false);
        this.g0 = true;
        this.u0 = true;
        this.x0 = new RectF();
        this.y0 = 1.0f;
        this.z0 = new Path();
        this.A0 = new RectF();
        this.D0 = 1.0f;
        this.a = wqbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        H();
        zb8 zb8Var = new zb8(this, context);
        this.c = zb8Var;
        addView(zb8Var, dve.e(-1, -2, 51));
        boa boaVar = new boa(this, context);
        this.b = boaVar;
        boaVar.setVisibility(8);
        boaVar.setContentDescription(nd6.M0(2131754874, null));
        boaVar.setOnClickListener(new aoa(this, (byte) 0));
        addView(boaVar, dve.e(46, 46, 51));
    }

    public static void J(View view, float f) {
        view.setAlpha(f);
        view.setVisibility(f > 0.0f ? 0 : 4);
    }

    public static void K(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowTop() {
        if (this.g0) {
            return hm.m;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n7 getSearchListener() {
        moa moaVar = this.I;
        if (moaVar != null) {
            return moaVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return hm.L(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
    }

    private void setSearchCloseCircle(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = hm.L(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A() {
        return this.i0 && this.j0;
    }

    @Override // v94
    public void B(int i, float f, float f2, w94 w94Var) {
        if (i != 2) {
            m();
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

    public final boolean C(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.E;
    }

    public final boolean D() {
        TextView textView = this.x;
        return textView != null && textView.getVisibility() == 0;
    }

    public final /* synthetic */ void E(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent == null) {
                return;
            }
            if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                return;
            }
        }
        hm.t1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean F() {
        ooa ooaVar = this.a0;
        if (ooaVar != null) {
            ooaVar.a(true);
            return true;
        }
        if (this.M || !this.L) {
            return false;
        }
        p(true);
        return true;
    }

    public final boolean G(boolean z, boolean z2) {
        n7 searchListener;
        loa loaVar;
        boolean z3 = false;
        if (this.I == null || this.L || this.M || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        w();
        setSearchCloseCircle(this.F != null && ((loaVar = this.d) == null || loaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.L = true;
        loa loaVar2 = this.d;
        if (loaVar2 != null) {
            loaVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.K;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.K = null;
        this.s.requestFocus();
        if (z) {
            hm.E3(this.s);
        }
        loa loaVar3 = this.d;
        boolean z4 = (loaVar3 == null || loaVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        r53 r53Var = z4 ? r53.h : r53.f;
        fn0 fn0Var = this.c0;
        fn0Var.c = r53Var;
        w94 w94Var = fn0Var.h;
        if (w94Var != null) {
            w94Var.c = r53Var;
        }
        long j = z4 ? 380L : 220L;
        fn0Var.d = j;
        if (w94Var != null) {
            w94Var.d = j;
        }
        if (z2 && A()) {
            z3 = true;
        }
        fn0Var.a(true, z3);
        m();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void H() {
        boolean z = this.q0;
        wqb wqbVar = this.a;
        if (!z) {
            this.k0 = brb.v0(brb.G6, wqbVar);
        }
        if (!this.r0) {
            this.l0 = brb.v0(brb.y6, wqbVar);
        }
        if (!this.s0) {
            this.m0 = brb.v0(brb.G6, wqbVar);
        }
        this.n0 = brb.v0(brb.G6, wqbVar);
        if (!this.t0) {
            this.o0 = brb.v0(brb.i6, wqbVar);
        }
        this.p0 = brb.v0(brb.i6, wqbVar);
    }

    public final void I(int i, boolean z) {
        String E = nd6.E(i, ' ');
        s();
        this.f.c(E, z && A() && this.M, true);
    }

    public final void L(CharSequence charSequence, boolean z, long j, r53 r53Var) {
        if (!A()) {
            setTitle(charSequence);
            return;
        }
        zb8 zb8Var = this.c;
        zb8Var.b(0);
        zb8Var.b(1);
        yoa[] yoaVarArr = (yoa[]) zb8Var.c;
        yoa yoaVar = yoaVarArr[0];
        yoa yoaVar2 = yoaVarArr[1];
        yoaVarArr[0] = yoaVar2;
        yoaVarArr[1] = yoaVar;
        yoaVar2.animate().cancel();
        yoaVar2.k(charSequence);
        yoaVar2.setVisibility(0);
        yoaVar2.setAlpha(0.0f);
        int L = hm.L(16.0f);
        if (!z) {
            L = -L;
        }
        yoaVar2.setTranslationY(L);
        yoaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(r53Var).start();
        yoaVar.animate().cancel();
        yoaVar.animate().alpha(0.0f).translationY(z ? -hm.L(16.0f) : hm.L(16.0f)).setDuration(j).setInterpolator(r53Var).withEndAction(new doa(yoaVar, (byte) 1)).start();
        zb8Var.requestLayout();
    }

    public final void M() {
        if (this.e == null || this.M) {
            return;
        }
        this.M = true;
        loa loaVar = this.d;
        if (loaVar != null) {
            loaVar.f();
        }
        l7 l7Var = this.s;
        if (l7Var != null && this.L) {
            hm.t1(l7Var);
        }
        this.d0.a(true, A());
        m();
        this.b.b(true, A());
        op7.e().k(op7.u4, new Object[0]);
    }

    public final void N() {
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.updateColors();
            this.O.updateColors();
            this.P.updateColors();
            this.Q.updateColors();
        }
        invalidate();
        ooa ooaVar = this.a0;
        if (ooaVar != null) {
            ooaVar.invalidate();
        }
    }

    public final void O() {
        l7 l7Var = this.s;
        int i = brb.G6;
        wqb wqbVar = this.a;
        l7Var.setTextColor(brb.v0(i, wqbVar));
        this.x.setTextColor(brb.v0(i, wqbVar));
        this.s.setHintTextColor(brb.v0(brb.H6, wqbVar));
        this.s.setCursorColor(brb.v0(i, wqbVar));
        this.s.setHighlightColor(brb.v0(brb.lg, wqbVar));
        this.s.setHandlesColor(brb.v0(brb.mg, wqbVar));
        int v0 = brb.v0(brb.m6, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.w.setColorFilter(new PorterDuffColorFilter(v0, mode));
        this.w.setBackground(brb.f0(this.o0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.m0, mode));
        this.E.setBackground(brb.f0(this.o0, 1, -1));
    }

    @Override // m47
    public final boolean a() {
        return false;
    }

    @Override // m47
    public final void b(ooa ooaVar, r7 r7Var) {
        this.a0 = ooaVar;
        this.b0 = r7Var;
        invalidate();
    }

    @Override // m47
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            q(rectF);
            return true;
        }
        float L = hm.L(23.0f);
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        rectF.set(width - L, currentActionBarHeight - L, width + L, currentActionBarHeight + L);
        return false;
    }

    @Override // m47
    public final boolean d() {
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.q4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hoa hoaVar;
        this.i0 = this.j0;
        int L = hm.L(6.0f);
        if (this.N != null) {
            boa boaVar = this.b;
            if (boaVar.getVisibility() == 0 && boaVar.getAlpha() > 0.0f) {
                float width = (boaVar.getWidth() / 2.0f) + boaVar.getX();
                float height = (boaVar.getHeight() / 2.0f) + boaVar.getY();
                float scaleX = boaVar.getScaleX() * (boaVar.getWidth() / 2.0f);
                float scaleY = boaVar.getScaleY() * (boaVar.getHeight() / 2.0f);
                this.N.setBounds(((int) (width - scaleX)) - L, ((int) (height - scaleY)) - L, ((int) (width + scaleX)) + L, ((int) (height + scaleY)) + L);
                this.N.setAlpha((int) (boaVar.getAlpha() * 255.0f));
                this.N.draw(canvas);
            }
        }
        if (this.P != null && (hoaVar = this.n) != null && hoaVar.c == goa.a && hoaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float width2 = (this.n.getWidth() / 2.0f) + this.n.getX();
            float height2 = (this.n.getHeight() / 2.0f) + this.n.getY();
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.P.setBounds(((int) (width2 - scaleX2)) - L, ((int) (height2 - scaleY2)) - L, ((int) (width2 + scaleX2)) + L, ((int) (height2 + scaleY2)) + L);
            this.P.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.P.draw(canvas);
        }
        if (this.O != null) {
            RectF rectF = this.x0;
            float q = q(rectF);
            r7 r7Var = this.b0;
            boolean z = r7Var != null && r7Var.getParent() == this.d;
            if (q > 0.0f && rectF.width() > 0.0f && !z) {
                float height3 = rectF.height() / 2.0f;
                if (Math.abs(height3 - this.R) > 0.5f) {
                    this.R = height3;
                    this.O.s(height3);
                }
                this.O.setBounds(((int) rectF.left) - L, ((int) rectF.top) - L, ((int) rectF.right) + L, ((int) rectF.bottom) + L);
                this.O.setAlpha((int) (q * 255.0f * this.y0));
                this.O.draw(canvas);
            }
        }
        if (this.Q != null) {
            RectF rectF2 = this.H;
            if (r(rectF2)) {
                this.Q.setBounds(((int) rectF2.left) - L, ((int) rectF2.top) - L, ((int) rectF2.right) + L, ((int) rectF2.bottom) + L);
                this.Q.setAlpha(op7.d4);
                this.Q.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r7 r7Var;
        if (view == this.d && (r7Var = this.b0) != null && r7Var.getParent() == this.d) {
            return false;
        }
        if (view != this.r || getSearchFactor() >= 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        RectF rectF = this.x0;
        q(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // m47
    public final boolean e() {
        return true;
    }

    @Override // yv5
    public final void f(wv5 wv5Var) {
        hoa hoaVar;
        if (this.N != null) {
            boa boaVar = this.b;
            if (boaVar.getVisibility() == 0 && boaVar.getAlpha() > 0.0f) {
                l(boaVar, wv5Var);
            }
        }
        if (this.P != null && (hoaVar = this.n) != null && hoaVar.c == goa.a && hoaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            l(this.n, wv5Var);
        }
        jm0 jm0Var = this.O;
        RectF rectF = this.A0;
        if (jm0Var != null && q(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wv5Var.a(this.z0);
        }
        if (this.Q != null && r(rectF)) {
            this.z0.rewind();
            this.z0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wv5Var.a(this.z0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!C(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof jm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.z0.rewind();
                this.z0.addPath(((jm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                wv5Var.a(this.z0);
            }
        }
    }

    @Override // m47
    public final boolean g() {
        return this.u0;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.f0;
    }

    public loa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.d0.e;
    }

    public jo getActionModeTitle() {
        s();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // m47
    public int getButtonsGlassBackgroundColor() {
        bm0 bm0Var = this.U;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        if (bm0Var != null) {
            return bm0Var.Q1();
        }
        return 0;
    }

    @Override // m47
    public bm0 getButtonsGlassColorProvider() {
        bm0 bm0Var = this.U;
        return bm0Var != null ? bm0Var : this.T;
    }

    public hoa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.h0;
    }

    public loa getMenu() {
        return this.d;
    }

    @Override // m47
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // m47
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // m47
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // m47
    public bm0 getMenuGlassColorProvider() {
        return this.T;
    }

    @Override // m47
    public int getMenuMaxHeight() {
        return 0;
    }

    public ooa getMenuOverlay() {
        jfc jfcVar = this.W;
        if (jfcVar != null) {
            return (ooa) jfcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.x0;
        q(rectF);
        return rectF.left;
    }

    @Override // m47
    public wqb getMenuResourcesProvider() {
        return this.a;
    }

    @Override // m47
    public int getMenuRise() {
        return 0;
    }

    @Override // m47
    public View getMenuView() {
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.g0;
    }

    @Override // m47
    public ooa getOpenMenuOverlay() {
        return this.a0;
    }

    public float getSearchFactor() {
        return this.c0.e;
    }

    public EditTextBoldCursor getSearchField() {
        w();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = (CharSequence) this.c.f;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public yoa getSubtitleTextView() {
        return (yoa) this.c.d;
    }

    public String getTitle() {
        yoa yoaVar = ((yoa[]) this.c.c)[0];
        CharSequence text = yoaVar != null ? yoaVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        zb8 zb8Var = this.c;
        zb8Var.b(0);
        return ((yoa[]) zb8Var.c)[0].getTextPaint().getFontMetricsInt();
    }

    public yoa getTitleTextView() {
        return ((yoa[]) this.c.c)[0];
    }

    public yoa getTitleTextView2() {
        return ((yoa[]) this.c.c)[1];
    }

    public float getTitlesAlpha() {
        return this.D0;
    }

    @Override // m47
    public final boolean h() {
        return false;
    }

    @Override // m47
    public final boolean i() {
        return false;
    }

    @Override // m47
    public final jm0 j(ooa ooaVar) {
        lm0 lm0Var = this.v0;
        if (lm0Var == null) {
            lm0Var = this.S;
        }
        if (lm0Var == null) {
            return null;
        }
        jm0 c = lm0Var.c(ooaVar, null, false);
        c.q(this.T);
        um8.r(c, hm.L(23.0f), 6.0f);
        return c;
    }

    public final void l(View view, wv5 wv5Var) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.A0;
        rectF.set(width - scaleX, height - scaleY, width + scaleX, height + scaleY);
        this.z0.rewind();
        this.z0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        wv5Var.a(this.z0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        float f;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f2 = 1.0f - actionModeFactor;
        float f3 = searchFactor * f2;
        float f4 = (1.0f - searchFactor) * f2;
        float f5 = this.D0 * f4;
        float R1 = hm.R1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        zb8 zb8Var = this.c;
        J(zb8Var, f5);
        zb8Var.setScaleX(R1);
        zb8Var.setScaleY(R1);
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            float visibleFactor = hoaVar.getVisibleFactor() * f4;
            J(this.n, visibleFactor);
            float R12 = this.n.c == goa.a ? hm.R1(0.6f, 1.0f, visibleFactor) : hm.R1(0.8f, 1.0f, f4);
            this.n.setScaleX(R12);
            this.n.setScaleY(R12);
        }
        loa loaVar = this.d;
        float f6 = 2.0f;
        if (loaVar != null) {
            loaVar.setTranslationX(-x(false));
            J(this.d, f4);
            float R13 = hm.R1(0.7f, 1.0f, f4);
            this.d.setPivotX(r12.getWidth() - hm.L(19.0f));
            this.d.setPivotY(r12.getHeight() / 2.0f);
            this.d.setScaleX(R13);
            this.d.setScaleY(R13);
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (C(childAt)) {
                f = f6;
            } else {
                f = f6;
                if (childAt.getVisibility() != 8) {
                    if (childAt == this.F) {
                        float f7 = this.G ? f3 : 0.0f;
                        ((kf9) ((coa) childAt)).setSearchCloseMorph(f7);
                        if (this.G) {
                            J(childAt, f7 < 1.0f ? 1.0f : 0.0f);
                        }
                    }
                    J(childAt, f4);
                }
            }
            i++;
            f6 = f;
        }
        float f8 = f6;
        loa loaVar2 = this.e;
        if (loaVar2 != null) {
            J(loaVar2, actionModeFactor);
            float R14 = hm.R1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r6.getWidth() - hm.L(19.0f));
            this.e.setPivotY(r6.getHeight() / f8);
            this.e.setScaleX(R14);
            this.e.setScaleY(R14);
        }
        jo joVar = this.f;
        if (joVar != null) {
            J(joVar, actionModeFactor);
            this.f.setTranslationX((-hm.L(16.0f)) * f2);
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            J(joVar2, actionModeFactor);
            this.h.setTranslationX((-hm.L(16.0f)) * f2);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            float f9 = this.G ? f3 : 0.0f;
            J(imageView, f9);
            this.E.setScaleX(hm.R1(0.5f, 1.0f, f9));
            this.E.setScaleY(hm.R1(0.5f, 1.0f, f9));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            J(frameLayout, f3);
            RectF rectF = this.x0;
            q(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        boa boaVar = this.b;
        if (((Drawable) boaVar.b) != null) {
            boaVar.setVisibility(0);
            boaVar.setAlpha(1.0f);
            boaVar.setScaleX(1.0f);
            boaVar.setScaleY(1.0f);
        } else {
            boaVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            boaVar.setAlpha(actionModeFactor);
            boaVar.setScaleX(hm.R1(0.6f, 1.0f, actionModeFactor));
            boaVar.setScaleY(hm.R1(0.6f, 1.0f, actionModeFactor));
        }
        boaVar.invalidate();
        invalidate();
    }

    public final void n() {
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (D() && (searchListener == null || searchListener.m())) || (searchListener != null && searchListener.d());
        this.e0.a(z, A() && this.L);
        this.w.setEnabled(z);
    }

    public final void o() {
        n7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            n();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j0 = true;
        op7.e().b(this, op7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j0 = false;
        this.i0 = false;
        op7.e().n(this, op7.q4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        int rowTop = getRowTop();
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!C(childAt) && childAt.getVisibility() != 8) {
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
                        g = um8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (um8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (um8.g(currentActionBarHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int i3 = rowTop + currentActionBarHeight + this.h0;
        boa boaVar = this.b;
        boolean z = ((Drawable) boaVar.b) != null;
        int L = ((currentActionBarHeight - hm.L(46.0f)) / 2) + rowTop;
        K(boaVar, hm.L(6.0f), L, 0);
        loa loaVar = this.d;
        float targetPillWidth = (loaVar == null || loaVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float x = x(true);
        int max = Math.max(Math.max(z ? hm.L(64.0f) : hm.L(18.0f), (targetPillWidth > 0.0f || x > 0.0f) ? hm.L(18.0f) + ((int) (targetPillWidth + x)) : 0), this.B0);
        zb8 zb8Var = this.c;
        if (zb8Var.b != max) {
            zb8Var.b = max;
            zb8Var.requestLayout();
        }
        K(zb8Var, 0, rowTop, 0);
        zb8Var.getLayoutParams().height = currentActionBarHeight;
        loa loaVar2 = this.d;
        if (loaVar2 != null) {
            K(loaVar2, 0, rowTop, hm.L(10.0f));
            this.d.getLayoutParams().height = currentActionBarHeight;
        }
        loa loaVar3 = this.e;
        if (loaVar3 != null) {
            K(loaVar3, 0, rowTop, hm.L(10.0f));
            this.e.getLayoutParams().height = currentActionBarHeight;
        }
        if (this.f != null) {
            loa loaVar4 = this.e;
            int L2 = hm.L(18.0f) + ((int) (loaVar4 != null ? loaVar4.getTargetPillWidth() : 0.0f));
            jo joVar = this.h;
            boolean z2 = (joVar == null || joVar.getTag() == null) ? false : true;
            jo joVar2 = this.f;
            if (z2) {
                int i4 = (currentActionBarHeight / 2) + rowTop;
                K(joVar2, hm.L(66.0f), i4 - hm.L(22.0f), L2);
                this.f.getLayoutParams().height = hm.L(22.0f);
                K(this.h, hm.L(66.0f), hm.L(1.0f) + i4, L2);
                this.h.getLayoutParams().height = hm.L(18.0f);
            } else {
                K(joVar2, hm.L(66.0f), rowTop, L2);
                this.f.getLayoutParams().height = currentActionBarHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            K(frameLayout, (int) getSearchPillLeft(), L, hm.L(6.0f) + (this.G ? hm.L(52.0f) : 0));
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            K(imageView, 0, L, hm.L(6.0f));
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            K(hoaVar, 0, L, hm.L(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.C0;
    }

    public final void p(boolean z) {
        if (this.L) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                this.L = false;
                this.s.clearFocus();
                if (z) {
                    hm.t1(this.s);
                }
                loa loaVar = this.d;
                boolean z2 = (loaVar == null || loaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                r53 r53Var = z2 ? r53.h : r53.f;
                fn0 fn0Var = this.c0;
                fn0Var.c = r53Var;
                w94 w94Var = fn0Var.h;
                if (w94Var != null) {
                    w94Var.c = r53Var;
                }
                long j = z2 ? 380L : 220L;
                fn0Var.d = j;
                if (w94Var != null) {
                    w94Var.d = j;
                }
                fn0Var.a(false, A());
                m();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float q(RectF rectF) {
        float f;
        float f2;
        float f3;
        int L = hm.L(6.0f);
        float L2 = hm.L(23.0f);
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        loa loaVar = this.d;
        float pillWidth = (loaVar == null || loaVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        loa loaVar2 = this.e;
        float pillWidth2 = loaVar2 != null ? loaVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float L3 = (1.0f - f4) * hm.L(12.0f);
                float R1 = hm.R1(0.85f, 1.0f, f4) * L2;
                rectF.set(getSearchPillLeft() + L3, currentActionBarHeight - R1, ((getWidth() - L) - (this.G ? (L2 * 2.0f) + L : 0.0f)) - L3, currentActionBarHeight + R1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = hm.R1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = L2 * 2.0f;
        float f7 = pillWidth / f6;
        float R12 = hm.R1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - L) - x(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = currentActionBarHeight - L2;
        float f9 = currentActionBarHeight + L2;
        if (R12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float B = ow6.B(1.0f, R12, L2, (width - max) / 2.0f);
            float f11 = f10 - B;
            width = f10 + B;
            float f12 = L2 * R12;
            float f13 = currentActionBarHeight - f12;
            f3 = currentActionBarHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(hm.R1(max, getSearchPillLeft(), f5), hm.R1(f2, f8, f5), hm.R1(width, getWidth() - L, f5), hm.R1(f3, f9, f5));
        return hm.R1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.G || actionModeFactor <= 0.0f) {
            return false;
        }
        int L = hm.L(6.0f);
        float L2 = hm.L(23.0f);
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + getRowTop();
        float width = getWidth() - L;
        float f = width - (2.0f * L2);
        View view = this.F;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, currentActionBarHeight - L2, width, currentActionBarHeight + L2);
        } else {
            kf9 kf9Var = (kf9) ((coa) view);
            float L3 = hm.L(6.0f);
            rectF.set(L3, L3, kf9Var.getWidth() - r0, kf9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(hm.R1(rectF.left, f, actionModeFactor), hm.R1(rectF.top, currentActionBarHeight - L2, actionModeFactor), hm.R1(rectF.right, width, actionModeFactor), hm.R1(rectF.bottom, currentActionBarHeight + L2, actionModeFactor));
        return true;
    }

    public final loa s() {
        if (this.e == null) {
            loa loaVar = new loa(getContext(), this, true);
            this.e = loaVar;
            View view = this.b;
            addView(loaVar, indexOfChild(view), dve.e(-2, -2, 53));
            jo joVar = new jo(getContext(), true, true, true);
            this.f = joVar;
            joVar.setTextSize(hm.L(18.0f));
            this.f.setTypeface(hm.o());
            this.f.setTextColor(this.n0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, r53.h);
            addView(this.f, indexOfChild(view), dve.e(-1, -2, 51));
            m();
        }
        return this.e;
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.f0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        m();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        setBackButtonDrawable(i != 0 ? getContext().getDrawable(i).mutate() : null);
    }

    public void setBackButtonImageAnimated(int i) {
        Drawable mutate = getContext().getDrawable(i).mutate();
        boa boaVar = this.b;
        Drawable drawable = (Drawable) boaVar.b;
        boolean z = drawable != null;
        w94 w94Var = (w94) boaVar.f;
        if (drawable == null || !((eoa) boaVar.h).A()) {
            boaVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) boaVar.b;
            boaVar.c(mutate);
            boaVar.c = drawable2;
            w94Var.c(0.0f);
            w94Var.a(1.0f);
        }
        if (z) {
            return;
        }
        m();
        requestLayout();
    }

    public void setButtonsGlass(lm0 lm0Var) {
        this.V = lm0Var;
        if (this.S != null) {
            t();
        }
    }

    public void setButtonsGlassColorProvider(bm0 bm0Var) {
        this.U = bm0Var;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.q(bm0Var);
            this.O.q(bm0Var);
            this.P.q(bm0Var);
            this.Q.q(bm0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        loa loaVar = this.d;
        if (loaVar != null) {
            loaVar.setEnabled(z);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.C0 = z;
    }

    @Override // m47
    public void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = this.w0;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.u0 = z;
    }

    public void setMenuOverlayProvider(jfc jfcVar) {
        this.W = jfcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.y0 == f) {
            return;
        }
        this.y0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.g0 != z) {
            this.g0 = z;
            requestLayout();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof coa)) {
            no5.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.F;
        if (callback != null && callback != view) {
            ((kf9) ((coa) callback)).setSearchCloseMorph(0.0f);
            J(this.F, 1.0f);
        }
        this.F = view;
        m();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        w();
        this.x.setText(charSequence);
        this.x.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        n();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.J = charSequence;
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.K = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchItem(moa moaVar) {
        if (moaVar == null && this.I != null && this.L) {
            p(true);
        }
        this.I = moaVar;
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.c(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!A()) {
            setSubtitle(charSequence);
            return;
        }
        zb8 zb8Var = this.c;
        yoa yoaVar = (yoa) zb8Var.d;
        if (yoaVar == null || yoaVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals((CharSequence) zb8Var.f, charSequence)) {
            if (TextUtils.equals((CharSequence) zb8Var.f, charSequence)) {
                return;
            }
            zb8Var.c(charSequence);
            return;
        }
        zb8Var.f = charSequence;
        yoa yoaVar2 = (yoa) zb8Var.e;
        if (yoaVar2 == null) {
            yoaVar2 = zb8Var.a();
            zb8Var.e = yoaVar2;
        }
        yoa yoaVar3 = (yoa) zb8Var.d;
        zb8Var.d = yoaVar2;
        zb8Var.e = yoaVar3;
        yoaVar2.animate().cancel();
        ((yoa) zb8Var.d).l(charSequence, false);
        ((yoa) zb8Var.d).setVisibility(0);
        ((yoa) zb8Var.d).setAlpha(0.0f);
        ((yoa) zb8Var.d).setTranslationY(hm.L(6.0f));
        ViewPropertyAnimator duration = ((yoa) zb8Var.d).animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        r53 r53Var = r53.h;
        duration.setInterpolator(r53Var).start();
        yoaVar3.animate().cancel();
        yoaVar3.animate().alpha(0.0f).translationY(-hm.L(6.0f)).setDuration(380L).setInterpolator(r53Var).withEndAction(new doa(yoaVar3, (byte) 0)).start();
        zb8Var.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.r0 = true;
        this.l0 = i;
        this.c.d();
    }

    public void setTitle(CharSequence charSequence) {
        zb8 zb8Var = this.c;
        zb8Var.b(0);
        yoa[] yoaVarArr = (yoa[]) zb8Var.c;
        yoa yoaVar = yoaVarArr[1];
        if (yoaVar != null) {
            yoaVar.animate().cancel();
            yoaVarArr[1].setVisibility(8);
        }
        yoaVarArr[0].animate().cancel();
        yoaVarArr[0].setAlpha(1.0f);
        yoaVarArr[0].setTranslationY(0.0f);
        yoaVarArr[0].k(charSequence);
        yoaVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
    }

    public void setTitleColor(int i) {
        this.q0 = true;
        this.k0 = i;
        this.c.d();
    }

    public void setTitleMinSideInset(int i) {
        if (this.B0 != i) {
            this.B0 = i;
            requestLayout();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.D0 != f) {
            this.D0 = f;
            m();
        }
    }

    public final void t() {
        lm0 lm0Var = this.V;
        if (lm0Var == null) {
            lm0Var = this.S;
        }
        if (lm0Var == null) {
            return;
        }
        bm0 bm0Var = this.U;
        if (bm0Var == null) {
            bm0Var = this.T;
        }
        jm0 c = lm0Var.c(this, null, false);
        c.q(bm0Var);
        um8.r(c, hm.L(23.0f), 6.0f);
        this.N = c;
        jm0 c2 = lm0Var.c(this, null, false);
        c2.q(bm0Var);
        um8.r(c2, hm.L(23.0f), 6.0f);
        this.O = c2;
        jm0 c3 = lm0Var.c(this, null, false);
        c3.q(bm0Var);
        um8.r(c3, hm.L(23.0f), 6.0f);
        this.P = c3;
        jm0 c4 = lm0Var.c(this, null, false);
        c4.q(bm0Var);
        um8.r(c4, hm.L(23.0f), 6.0f);
        this.Q = c4;
        this.R = hm.L(23.0f);
        invalidate();
    }

    public final hoa u(String str) {
        if (this.n == null) {
            hoa hoaVar = new hoa(getContext(), this, str);
            this.n = hoaVar;
            addView(hoaVar, indexOfChild(this.b), dve.e(-2, 46, 53));
            m();
        }
        return this.n;
    }

    @Override // tqb
    public final void updateColors() {
        H();
        this.c.d();
        this.b.d();
        loa loaVar = this.d;
        if (loaVar != null) {
            loaVar.h();
        }
        loa loaVar2 = this.e;
        if (loaVar2 != null) {
            loaVar2.h();
        }
        jo joVar = this.f;
        if (joVar != null) {
            joVar.setTextColor(this.n0);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.c();
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            joVar2.setTextColor(this.l0);
        }
        if (this.s != null) {
            O();
        }
        jm0 jm0Var = this.N;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        jm0 jm0Var2 = this.O;
        if (jm0Var2 != null) {
            jm0Var2.updateColors();
        }
        invalidate();
    }

    public final loa v() {
        if (this.d == null) {
            loa loaVar = new loa(getContext(), this, false);
            this.d = loaVar;
            addView(loaVar, indexOfChild(this.b), dve.e(-2, -2, 53));
            m();
        }
        return this.d;
    }

    public final void w() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), dve.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, dve.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, hm.L(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, dve.o(-2, -1));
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
        this.s.setCursorSize(hm.L(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.J;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 26));
        this.s.addTextChangedListener(new ti6(this, (byte) 15));
        this.y.addView(this.s, dve.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(nd6.M0(2131752032, null));
        this.w.setOnClickListener(new aoa(this, b));
        this.r.addView(this.w, dve.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(R.drawable.ic_close_white);
        this.E.setContentDescription(nd6.M0(2131751974, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new aoa(this, (byte) 2));
        addView(this.E, dve.e(46, 46, 53));
        O();
        n();
        B(2, this.e0.e, 0.0f, null);
    }

    public final float x(boolean z) {
        float actionModeFactor;
        hoa hoaVar = this.n;
        if (hoaVar == null) {
            return 0.0f;
        }
        if (hoaVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        hoa hoaVar2 = this.n;
        if (z) {
            actionModeFactor = hoaVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * hoaVar2.getVisibleFactor();
        }
        return (hm.L(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final void y() {
        loa loaVar = this.e;
        if (loaVar == null || !this.M) {
            return;
        }
        this.M = false;
        loaVar.f();
        this.d0.a(false, A());
        m();
        this.b.b(false, A());
        op7.e().k(op7.u4, new Object[0]);
    }

    public final boolean z() {
        return this.e != null && this.M;
    }

    @Override // m47
    public View getMenuHostView() {
        return this;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
