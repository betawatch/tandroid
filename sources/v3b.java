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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class v3b extends FrameLayout implements fg4, r28, w6c, kf7, a76 {
    public boolean A0;
    public boolean B0;
    public zn0 C0;
    public boolean D0;
    public jo0 E0;
    public gb5 F0;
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
    public c4b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public ho0 S;
    public int S0;
    public ho0 T;
    public ho0 U;
    public ho0 V;
    public ho0 W;
    public final z6c a;
    public boolean a0;
    public final r3b b;
    public final io b0;
    public final u3b c;
    public float c0;
    public b4b d;
    public jo0 d0;
    public b4b e;
    public mo0 e0;
    public kp f;
    public zn0 f0;
    public jo0 g0;
    public kp h;
    public uwc h0;
    public e4b i0;
    public t7 j0;
    public final ep0 k0;
    public final ep0 l0;
    public final ep0 m0;
    public y3b n;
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

    public v3b(Context context, z6c z6cVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        k93 k93Var = k93.h;
        this.b0 = new io(this, 0L, 380L, k93Var);
        this.c0 = -1.0f;
        this.k0 = new ep0(0, this, k93Var, 380L, false);
        this.l0 = new ep0(1, this, k93Var, 380L, false);
        this.m0 = new ep0(2, this, k93Var, 250L, false);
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
        this.a = z6cVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        u3b u3bVar = new u3b(this, context);
        this.c = u3bVar;
        addView(u3bVar, eff.e(-1, -2, 51));
        r3b r3bVar = new r3b(this, context);
        this.b = r3bVar;
        r3bVar.setVisibility(8);
        r3bVar.setContentDescription(uo6.M0(2131754874, null));
        r3bVar.setOnClickListener(new q3b(this, (byte) 0));
        addView(r3bVar, eff.e(46, 46, 51));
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
        int i = this.G0;
        return i >= 0 ? i : a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (!this.o0) {
            return 0;
        }
        int i = this.M0;
        return i >= 0 ? i : cn.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p7 getSearchListener() {
        c4b c4bVar = this.N;
        if (c4bVar != null) {
            return c4bVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return cn.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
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
        marginLayoutParams.rightMargin = cn.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final float A(RectF rectF) {
        float f;
        float f2;
        float f3;
        int M = cn.M(6.0f);
        float M2 = cn.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        b4b b4bVar = this.d;
        float pillWidth = (b4bVar == null || b4bVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        b4b b4bVar2 = this.e;
        float pillWidth2 = b4bVar2 != null ? b4bVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * cn.M(12.0f);
                float V1 = cn.V1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, ((getWidth() - M) - (this.J ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + V1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = cn.V1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float V12 = cn.V1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - H(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float d = hd9.d(1.0f, V12, M2, (width - max) / 2.0f);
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
        rectF.set(cn.V1(max, getSearchPillLeft(), f5), cn.V1(f2, f8, f5), cn.V1(width, getWidth() - M, f5), cn.V1(f3, f9, f5));
        return cn.V1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.J || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = cn.M(6.0f);
        float M2 = cn.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.I;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            ct9 ct9Var = (ct9) ((s3b) view);
            float M3 = cn.M(6.0f);
            rectF.set(M3, M3, ct9Var.getWidth() - r0, ct9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(cn.V1(rectF.left, f, actionModeFactor), cn.V1(rectF.top, rowHeight - M2, actionModeFactor), cn.V1(rectF.right, width, actionModeFactor), cn.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final b4b C() {
        if (this.e == null) {
            b4b b4bVar = new b4b(getContext(), this, true);
            this.e = b4bVar;
            View view = this.b;
            addView(b4bVar, indexOfChild(view), eff.e(-2, -2, 53));
            kp kpVar = new kp(getContext(), true, true, true);
            this.f = kpVar;
            kpVar.setTextSize(cn.M(18.0f));
            this.f.setTypeface(cn.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, k93.h);
            addView(this.f, indexOfChild(view), eff.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void D() {
        jo0 jo0Var = this.g0;
        if (jo0Var == null) {
            jo0Var = this.d0;
        }
        if (jo0Var == null) {
            return;
        }
        zn0 zn0Var = this.f0;
        if (zn0Var == null) {
            zn0Var = this.e0;
        }
        ho0 ho0Var = null;
        ho0 c = jo0Var.c(this, null, false);
        c.q(zn0Var);
        k09.s(c, cn.M(23.0f), 6.0f);
        this.S = c;
        ho0 c2 = jo0Var.c(this, null, false);
        c2.q(zn0Var);
        k09.s(c2, cn.M(23.0f), 6.0f);
        this.T = c2;
        ho0 c3 = jo0Var.c(this, null, false);
        c3.q(zn0Var);
        k09.s(c3, cn.M(23.0f), 6.0f);
        this.U = c3;
        ho0 c4 = jo0Var.c(this, null, false);
        c4.q(zn0Var);
        k09.s(c4, cn.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            ho0Var = jo0Var.c(this, null, false);
            ho0Var.q(zn0Var);
            k09.s(ho0Var, cn.M(23.0f), 6.0f);
        }
        this.W = ho0Var;
        this.c0 = cn.M(23.0f);
        invalidate();
    }

    public final y3b E(int i, String str, x3b x3bVar, w3b w3bVar) {
        v3b v3bVar;
        if (this.n == null) {
            Context context = getContext();
            if (x3bVar == null) {
                x3bVar = (x3b) n4e.h.a();
            }
            x3b x3bVar2 = x3bVar;
            if (w3bVar == null) {
                w3bVar = (w3b) n4e.i.a();
            }
            v3bVar = this;
            y3b y3bVar = new y3b(context, v3bVar, i, str, x3bVar2, w3bVar);
            v3bVar.n = y3bVar;
            v3bVar.addView(y3bVar, v3bVar.indexOfChild(v3bVar.b), eff.e(-2, 46, 53));
            v3bVar.t();
        } else {
            v3bVar = this;
        }
        return v3bVar.n;
    }

    public final b4b F() {
        if (this.d == null) {
            b4b b4bVar = new b4b(getContext(), this, false);
            this.d = b4bVar;
            addView(b4bVar, indexOfChild(this.b), eff.e(-2, -2, 53));
            t();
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
        addView(this.r, indexOfChild(this.b), eff.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, eff.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, eff.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, cn.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, eff.o(-2, -1));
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
        this.s.setCursorSize(cn.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new ms6(this, (byte) 17));
        this.y.addView(this.s, eff.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(uo6.M0(2131752022, null));
        this.w.setOnClickListener(new q3b(this, b));
        this.r.addView(this.w, eff.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(uo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new q3b(this, (byte) 2));
        addView(this.H, eff.e(46, 46, 53));
        i0();
        u();
        w(2, this.m0.e, 0.0f, null);
    }

    public final float H(boolean z) {
        float actionModeFactor;
        y3b y3bVar = this.n;
        if (y3bVar == null) {
            return 0.0f;
        }
        if (y3bVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        y3b y3bVar2 = this.n;
        if (z) {
            actionModeFactor = y3bVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * y3bVar2.getVisibleFactor();
        }
        return (cn.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float J(q4b q4bVar) {
        return (this.c.getX() + (q4bVar != null ? q4bVar.getTextStartX() : r1.getWidth() / 2.0f)) - cn.M(18.0f);
    }

    public final float K(q4b q4bVar) {
        return this.c.getX() + (q4bVar != null ? q4bVar.getTextStartX() : r2.getWidth() / 2.0f) + (q4bVar != null ? q4bVar.getSideDrawablesSize() + q4bVar.getTextWidth() : 0) + cn.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((lq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        b4b b4bVar = this.e;
        if (b4bVar == null || !this.R) {
            return;
        }
        this.R = false;
        b4bVar.f();
        this.l0.a(false, O());
        t();
        this.b.b(false, O());
        v28.e().k(v28.A4, new Object[0]);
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
        cn.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
        if (this.i0 != null) {
            y(true);
            return true;
        }
        if (this.R || !this.Q) {
            return false;
        }
        z(true);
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
            lq4 lq4Var = (lq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == lq4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                lq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(lq4Var);
                s7Var2.setOnClickListener(new t59(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, eff.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        u();
    }

    public final void U(c4b c4bVar, t7 t7Var) {
        e4b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
            return;
        }
        if (menuOverlay.f(c4bVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.z();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.t();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = c4bVar;
        t7Var.a0 = false;
        menuOverlay.h(this, c4bVar, t7Var.getPopupLayout());
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        b4b b4bVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        G();
        setSearchCloseCircle(this.I != null && ((b4bVar = this.d) == null || b4bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        x();
        b4b b4bVar2 = this.d;
        if (b4bVar2 != null) {
            b4bVar2.f();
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
            cn.I3(this.s);
        }
        b4b b4bVar3 = this.d;
        boolean z4 = (b4bVar3 == null || b4bVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        k93 k93Var = z4 ? k93.h : k93.f;
        ep0 ep0Var = this.k0;
        ep0Var.c = k93Var;
        gg4 gg4Var = ep0Var.h;
        if (gg4Var != null) {
            gg4Var.c = k93Var;
        }
        long j = z4 ? 380L : 220L;
        ep0Var.d = j;
        if (gg4Var != null) {
            gg4Var.d = j;
        }
        if (z2 && O()) {
            z3 = true;
        }
        ep0Var.a(true, z3);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            lq4 lq4Var = (lq4) arrayList.get(size);
            if (lq4Var.h) {
                X(lq4Var);
                return;
            }
        }
    }

    public final void X(lq4 lq4Var) {
        if (lq4Var.h && this.M.remove(lq4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(lq4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        z6c z6cVar = this.a;
        if (!z) {
            this.s0 = d7c.u0(d7c.A6, z6cVar);
        }
        if (!this.z0) {
            this.t0 = d7c.u0(d7c.s6, z6cVar);
        }
        if (!this.A0) {
            this.u0 = d7c.u0(d7c.A6, z6cVar);
        }
        this.v0 = d7c.u0(d7c.A6, z6cVar);
        if (!this.B0) {
            this.w0 = d7c.u0(d7c.c6, z6cVar);
        }
        this.x0 = d7c.u0(d7c.c6, z6cVar);
    }

    public final void Z(int i, boolean z) {
        String E = uo6.E(i, ' ');
        C();
        this.f.c(E, z && O() && this.R, true);
    }

    @Override // kf7
    public final boolean a() {
        return false;
    }

    @Override // kf7
    public final void b(e4b e4bVar, t7 t7Var) {
        this.i0 = e4bVar;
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

    @Override // kf7
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = cn.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            A(rectF);
            return true;
        }
        float M2 = cn.M(23.0f);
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

    @Override // kf7
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        e4b e4bVar;
        float f3;
        y3b y3bVar;
        this.q0 = this.r0;
        int M = cn.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            r3b r3bVar = this.b;
            if (r3bVar.getVisibility() == 0 && r3bVar.getAlpha() > 0.0f) {
                float width = (r3bVar.getWidth() / 2.0f) + r3bVar.getX();
                float height = (r3bVar.getHeight() / 2.0f) + r3bVar.getY();
                float scaleX = r3bVar.getScaleX() * (r3bVar.getWidth() / 2.0f);
                float scaleY = r3bVar.getScaleY() * (r3bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (r3bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (y3bVar = this.n) != null && y3bVar.c == x3b.a && y3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        u3b u3bVar = this.c;
        Runnable runnable = u3bVar.h;
        int[] iArr = u3bVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = u3bVar.getVisibility() == 0 ? u3bVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                q4b q4bVar = u3bVar.a[i];
                if (q4bVar != null && q4bVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = q4bVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (J(q4bVar) * alpha2) + f6;
                        f7 = (K(q4bVar) * alpha2) + f7;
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
                ho0 ho0Var = this.W;
                e4b e4bVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((e4bVar2 != null && this.j0 == null) && e4bVar2 != null && e4bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                ho0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float A = A(rectF2);
            t7 t7Var = this.j0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z = true;
            }
            if (A > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                ho0 ho0Var2 = this.T;
                int i3 = (int) (A * f * this.J0);
                if (z && (e4bVar = this.i0) != null && e4bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                ho0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (B(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(v28.d4);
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
        A(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // a76
    public final void e(y66 y66Var) {
        y3b y3bVar;
        if (this.S != null) {
            r3b r3bVar = this.b;
            if (r3bVar.getVisibility() == 0 && r3bVar.getAlpha() > 0.0f) {
                r(r3bVar, y66Var);
            }
        }
        if (this.U != null && (y3bVar = this.n) != null && y3bVar.c == x3b.a && y3bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, y66Var);
        }
        ho0 ho0Var = this.T;
        RectF rectF = this.L0;
        if (ho0Var != null && A(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            y66Var.a(this.K0);
        }
        if (this.V != null && B(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            y66Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof ho0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((ho0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                y66Var.a(this.K0);
            }
        }
    }

    @Override // kf7
    public final boolean f() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(int i, Runnable runnable) {
        u3b u3bVar = this.c;
        u3bVar.h = runnable;
        invalidate();
        if (u3bVar.n == i && u3bVar.r[0] == i) {
            return;
        }
        u3bVar.n = i;
        u3bVar.a(0);
        u3bVar.requestLayout();
    }

    @Override // kf7
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    public final void g0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        b4b b4bVar = this.d;
        if (b4bVar != null) {
            b4bVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            cn.x1(n7Var);
        }
        this.l0.a(true, O());
        t();
        this.b.b(true, O());
        v28.e().k(v28.A4, new Object[0]);
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public b4b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public kp getActionModeTitle() {
        C();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // kf7
    public int getButtonsGlassBackgroundColor() {
        zn0 zn0Var = this.f0;
        if (zn0Var == null) {
            zn0Var = this.e0;
        }
        if (zn0Var != null) {
            return zn0Var.i();
        }
        return 0;
    }

    @Override // kf7
    public zn0 getButtonsGlassColorProvider() {
        zn0 zn0Var = this.f0;
        return zn0Var != null ? zn0Var : this.e0;
    }

    public y3b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public b4b getMenu() {
        return this.d;
    }

    @Override // kf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // kf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // kf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // kf7
    public zn0 getMenuGlassColorProvider() {
        zn0 zn0Var = this.C0;
        return zn0Var != null ? zn0Var : this.e0;
    }

    @Override // kf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // kf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // kf7
    public int getMenuMaxHeight() {
        return 0;
    }

    public e4b getMenuOverlay() {
        uwc uwcVar = this.h0;
        if (uwcVar != null) {
            return (e4b) uwcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        A(rectF);
        return rectF.left;
    }

    @Override // kf7
    public z6c getMenuResourcesProvider() {
        return this.a;
    }

    @Override // kf7
    public int getMenuRise() {
        return 0;
    }

    @Override // kf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // kf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // kf7
    public View getMenuView() {
        q4b q4bVar;
        return (this.i0 == null || this.j0 != null || (q4bVar = this.c.a[0]) == null) ? this.d : q4bVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // kf7
    public e4b getOpenMenuOverlay() {
        return this.i0;
    }

    public float getSearchFactor() {
        return this.k0.e;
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

    public q4b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        q4b q4bVar = this.c.a[0];
        CharSequence text = q4bVar != null ? q4bVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        u3b u3bVar = this.c;
        u3bVar.c(0);
        return u3bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public q4b getTitleTextView() {
        return this.c.a[0];
    }

    public q4b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // kf7
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        ho0 ho0Var = this.S;
        if (ho0Var != null) {
            ho0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        ho0 ho0Var2 = this.W;
        if (ho0Var2 != null) {
            ho0Var2.updateColors();
        }
        invalidate();
        e4b e4bVar = this.i0;
        if (e4bVar != null) {
            e4bVar.invalidate();
        }
    }

    @Override // kf7
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = d7c.A6;
        z6c z6cVar = this.a;
        n7Var.setTextColor(d7c.u0(i, z6cVar));
        this.x.setTextColor(d7c.u0(i, z6cVar));
        this.s.setHintTextColor(d7c.u0(d7c.B6, z6cVar));
        this.s.setCursorColor(d7c.u0(i, z6cVar));
        this.s.setHighlightColor(d7c.u0(d7c.fg, z6cVar));
        this.s.setHandlesColor(d7c.u0(d7c.gg, z6cVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(d7c.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(d7c.d0(this.w0, 1, -1));
    }

    @Override // kf7
    public final /* synthetic */ float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override // kf7
    public final boolean k() {
        return false;
    }

    @Override // kf7
    public final boolean l(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // kf7
    public final ho0 m(e4b e4bVar) {
        jo0 jo0Var = this.E0;
        if (jo0Var == null) {
            jo0Var = this.d0;
        }
        if (jo0Var == null) {
            return null;
        }
        ho0 c = jo0Var.c(e4bVar, null, false);
        c.q(this.e0);
        k09.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override // kf7
    public final boolean n() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        v28.e().b(this, v28.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        v28.e().n(this, v28.w4);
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
                        h = k09.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (k09.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (k09.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        r3b r3bVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) r3bVar.b) != null;
        int M = ((rowHeight - cn.M(46.0f)) / 2) + rowTop;
        e0(r3bVar, cn.M(6.0f), M, 0);
        b4b b4bVar = this.d;
        int i11 = 8;
        float targetPillWidth = (b4bVar == null || b4bVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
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
                        iArr[i13] = jz6.d(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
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
        int max = Math.max(z ? cn.M(64.0f) : cn.M(18.0f), iArr4[i14]);
        int max2 = Math.max((targetPillWidth > 0.0f || H > 0.0f) ? ((int) (targetPillWidth + H)) + cn.M(18.0f) : cn.M(18.0f), iArr4[i15]);
        u3b u3bVar = this.c;
        if (u3bVar.e != max || u3bVar.f != max2) {
            u3bVar.e = max;
            u3bVar.f = max2;
            u3bVar.requestLayout();
        }
        e0(u3bVar, i14, rowTop, i14);
        u3bVar.getLayoutParams().height = rowHeight;
        b4b b4bVar2 = this.d;
        if (b4bVar2 != null) {
            e0(b4bVar2, i14, rowTop, cn.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        b4b b4bVar3 = this.e;
        if (b4bVar3 != null) {
            e0(b4bVar3, i14, rowTop, cn.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            b4b b4bVar4 = this.e;
            int M2 = cn.M(18.0f) + ((int) (b4bVar4 != null ? b4bVar4.getTargetPillWidth() : 0.0f));
            kp kpVar = this.h;
            int i16 = (kpVar == null || kpVar.getTag() == null) ? 0 : i15;
            kp kpVar2 = this.f;
            if (i16 != 0) {
                int i17 = (rowHeight / 2) + rowTop;
                e0(kpVar2, cn.M(66.0f), i17 - cn.M(22.0f), M2);
                this.f.getLayoutParams().height = cn.M(22.0f);
                e0(this.h, cn.M(66.0f), cn.M(1.0f) + i17, M2);
                this.h.getLayoutParams().height = cn.M(18.0f);
            } else {
                e0(kpVar2, cn.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            e0(frameLayout, (int) getSearchPillLeft(), M, cn.M(6.0f) + (this.J ? cn.M(52.0f) : 0));
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f = 6.0f;
            i3 = 0;
            e0(imageView, 0, M, cn.M(6.0f));
        } else {
            i3 = 0;
            f = 6.0f;
        }
        y3b y3bVar = this.n;
        if (y3bVar != null) {
            e0(y3bVar, i3, M, cn.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, y66 y66Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        y66Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        y3b y3bVar = this.n;
        if (y3bVar.c == x3b.a) {
            f = 0.6f;
        } else {
            visibleFactor = y3bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = cn.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            V1 *= cn.V1(1.0f, Math.min(1.0f, this.R0 / cn.M(46.0f)), this.Q0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(cn.V1(0.0f, this.S0 - ((getRowHeight() - r2) / 2.0f), this.Q0));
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
        r3b r3bVar = this.b;
        Drawable drawable = (Drawable) r3bVar.b;
        boolean z = drawable != null;
        gg4 gg4Var = (gg4) r3bVar.f;
        if (drawable == null || !((v3b) r3bVar.h).O()) {
            r3bVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) r3bVar.b;
            r3bVar.c(mutate);
            r3bVar.c = drawable2;
            gg4Var.c(0.0f);
            gg4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        t();
        requestLayout();
    }

    public void setButtonsGlass(jo0 jo0Var) {
        this.g0 = jo0Var;
        if (this.d0 != null) {
            D();
        }
    }

    public void setButtonsGlassColorProvider(zn0 zn0Var) {
        this.f0 = zn0Var;
        if (zn0Var == null) {
            zn0Var = this.e0;
        }
        ho0 ho0Var = this.S;
        if (ho0Var != null) {
            ho0Var.q(zn0Var);
            this.T.q(zn0Var);
            this.U.q(zn0Var);
            this.V.q(zn0Var);
        }
        ho0 ho0Var2 = this.W;
        if (ho0Var2 != null) {
            ho0Var2.q(zn0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        b4b b4bVar = this.d;
        if (b4bVar != null) {
            b4bVar.setEnabled(z);
        }
        y3b y3bVar = this.n;
        if (y3bVar != null) {
            y3bVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(zn0 zn0Var) {
        this.C0 = zn0Var;
    }

    @Override // kf7
    public void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.F0;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(uwc uwcVar) {
        this.h0 = uwcVar;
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
        if (view != null && !(view instanceof s3b)) {
            to6.k("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.I;
        if (callback != null && callback != view) {
            ((ct9) ((s3b) callback)).setSearchCloseMorph(0.0f);
            a0(this.I, 1.0f);
        }
        this.I = view;
        t();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        G();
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

    public void setSearchFilter(lq4 lq4Var) {
        G();
        this.M.add(lq4Var);
        T();
    }

    public void setSearchItem(c4b c4bVar) {
        if (c4bVar == null && this.N != null && this.Q) {
            z(true);
        }
        this.N = c4bVar;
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
        u3b u3bVar = this.c;
        q4b q4bVar = u3bVar.b;
        if (q4bVar == null || q4bVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(u3bVar.d, charSequence)) {
            if (TextUtils.equals(u3bVar.d, charSequence)) {
                return;
            }
            u3bVar.e(charSequence);
            return;
        }
        u3bVar.d = charSequence;
        q4b q4bVar2 = u3bVar.c;
        if (q4bVar2 == null) {
            q4bVar2 = u3bVar.b();
            u3bVar.c = q4bVar2;
        }
        q4b q4bVar3 = u3bVar.b;
        u3bVar.b = q4bVar2;
        u3bVar.c = q4bVar3;
        q4bVar2.animate().cancel();
        u3bVar.b.l(charSequence, false);
        u3bVar.b.setVisibility(0);
        u3bVar.b.setAlpha(0.0f);
        u3bVar.b.setTranslationY(cn.M(6.0f));
        ViewPropertyAnimator duration = u3bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        k93 k93Var = k93.h;
        duration.setInterpolator(k93Var).start();
        q4bVar3.animate().cancel();
        q4bVar3.animate().alpha(0.0f).translationY(-cn.M(6.0f)).setDuration(380L).setInterpolator(k93Var).withEndAction(new t3b(q4bVar3, (byte) 0)).start();
        u3bVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        u3b u3bVar = this.c;
        u3bVar.c(0);
        q4b[] q4bVarArr = u3bVar.a;
        q4b q4bVar = q4bVarArr[1];
        if (q4bVar != null) {
            q4bVar.animate().cancel();
            q4bVarArr[1].setVisibility(8);
        }
        q4bVarArr[0].animate().cancel();
        q4bVarArr[0].setAlpha(1.0f);
        q4bVarArr[0].setTranslationY(0.0f);
        q4bVarArr[0].k(charSequence);
        q4bVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        u3bVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.y0 = true;
        this.s0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            D();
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
        float V1 = cn.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        u3b u3bVar = this.c;
        a0(u3bVar, f4);
        u3bVar.setScaleX(V1);
        u3bVar.setScaleY(V1);
        s();
        b4b b4bVar = this.d;
        if (b4bVar != null) {
            b4bVar.setTranslationX(-H(false));
            a0(this.d, f3);
            float V12 = cn.V1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - cn.M(19.0f));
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
                    ((ct9) ((s3b) childAt)).setSearchCloseMorph(f5);
                    if (this.J) {
                        a0(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                a0(childAt, f3);
            }
            i++;
        }
        b4b b4bVar2 = this.e;
        if (b4bVar2 != null) {
            a0(b4bVar2, actionModeFactor);
            float V13 = cn.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - cn.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            a0(kpVar, actionModeFactor);
            this.f.setTranslationX((-cn.M(16.0f)) * f);
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            a0(kpVar2, actionModeFactor);
            this.h.setTranslationX((-cn.M(16.0f)) * f);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            float f6 = this.J ? f2 : 0.0f;
            a0(imageView, f6);
            this.H.setScaleX(cn.V1(0.5f, 1.0f, f6));
            this.H.setScaleY(cn.V1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f2);
            RectF rectF = this.H0;
            A(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        r3b r3bVar = this.b;
        if (((Drawable) r3bVar.b) != null) {
            r3bVar.setVisibility(0);
            r3bVar.setAlpha(1.0f);
            r3bVar.setScaleX(1.0f);
            r3bVar.setScaleY(1.0f);
        } else {
            r3bVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            r3bVar.setAlpha(actionModeFactor);
            r3bVar.setScaleX(cn.V1(0.6f, 1.0f, actionModeFactor));
            r3bVar.setScaleY(cn.V1(0.6f, 1.0f, actionModeFactor));
        }
        r3bVar.invalidate();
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

    @Override // w6c
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        b4b b4bVar = this.d;
        if (b4bVar != null) {
            b4bVar.h();
        }
        b4b b4bVar2 = this.e;
        if (b4bVar2 != null) {
            b4bVar2.h();
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            kpVar.setTextColor(this.v0);
        }
        y3b y3bVar = this.n;
        if (y3bVar != null) {
            y3bVar.d();
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            kpVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            i0();
        }
        ho0 ho0Var = this.S;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        ho0 ho0Var2 = this.T;
        if (ho0Var2 != null) {
            ho0Var2.updateColors();
        }
        ho0 ho0Var3 = this.W;
        if (ho0Var3 != null) {
            ho0Var3.updateColors();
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

    public void w(int i, float f, float f2, gg4 gg4Var) {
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

    public final void x() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((lq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void y(boolean z) {
        e4b e4bVar = this.i0;
        if (e4bVar != null) {
            e4bVar.a(z);
        }
    }

    public final void z(boolean z) {
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    cn.x1(this.s);
                }
                b4b b4bVar = this.d;
                boolean z2 = (b4bVar == null || b4bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                k93 k93Var = z2 ? k93.h : k93.f;
                ep0 ep0Var = this.k0;
                ep0Var.c = k93Var;
                gg4 gg4Var = ep0Var.h;
                if (gg4Var != null) {
                    gg4Var.c = k93Var;
                }
                long j = z2 ? 380L : 220L;
                ep0Var.d = j;
                if (gg4Var != null) {
                    gg4Var.d = j;
                }
                ep0Var.a(false, O());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((lq4) arrayList.get(i)).h) {
                            searchListener.j((lq4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                x();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    @Override // kf7
    public View getMenuHostView() {
        return this;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
