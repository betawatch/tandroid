// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class oec extends nx0 {
    public boolean A1;
    public boolean B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public int K1;
    public final pe4 L1;
    public final boolean M1;
    public TextView l1;
    public final FrameLayout m1;
    public final ry9 n1;
    public k99 o1;
    public k99 p1;
    public final Drawable q1;
    public final View r1;
    public AnimatorSet s1;
    public final o5b t1;
    public final pl4 u1;
    public final nec v1;
    public final RectF w1;
    public int x1;
    public float y1;
    public int z1;

    static {
        new pm("colorProgress", (byte) 19);
    }

    public oec(int i, kqb kqbVar, Context context) {
        super(1, kqbVar, context, false);
        this.w1 = new RectF();
        this.A1 = true;
        this.B1 = true;
        this.C1 = pqb.zj;
        this.D1 = pqb.i6;
        int i2 = pqb.d6;
        this.E1 = i2;
        this.F1 = i2;
        this.G1 = pqb.G6;
        int i3 = pqb.y6;
        this.H1 = i3;
        this.I1 = i3;
        int i4 = pqb.Q5;
        this.J1 = i4;
        this.K1 = i4;
        this.M1 = true;
        this.J0 = kqbVar;
        L0();
        this.q0 = (byte) 75;
        this.a = i;
        this.q1 = b00.e(context, R.drawable.sheet_shadow_round);
        mec E0 = E0(context);
        this.b = E0;
        E0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        nec necVar = new nec(this, context, kqbVar);
        this.v1 = necVar;
        necVar.y = true;
        necVar.updateColors();
        necVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        frameLayout.addView(necVar, que.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        pl4 pl4Var = new pl4(context, null);
        this.u1 = pl4Var;
        pl4Var.setViewType(6);
        pl4Var.x = false;
        pl4Var.setUseHeaderOffset(true);
        o5b o5bVar = new o5b(context, pl4Var, 1, null);
        this.t1 = o5bVar;
        o5bVar.addView(pl4Var, 0, que.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = sc6.M0(2131747890, null);
        fsa fsaVar = o5bVar.d;
        fsaVar.setText(M0);
        String M02 = sc6.M0(2131745527, null);
        s76 s76Var = o5bVar.e;
        s76Var.setText(M02);
        o5bVar.setVisibility(8);
        o5bVar.setAnimateLayoutChange(true);
        o5bVar.e(true, false);
        int i6 = this.G1;
        int i7 = this.H1;
        int i8 = this.E1;
        fsaVar.setTag(Integer.valueOf(i6));
        kqb kqbVar2 = o5bVar.n;
        nrb.X(fsaVar, i6, kqbVar2);
        s76Var.setTag(Integer.valueOf(i7));
        nrb.X(s76Var, i7, kqbVar2);
        o5bVar.H = i8;
        this.b.addView(o5bVar, que.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        ry9 ry9Var = new ry9(this, context, kqbVar, (byte) 6);
        this.n1 = ry9Var;
        ry9Var.setOverScrollMode(2);
        ry9Var.setTag(13);
        ry9Var.setPadding(0, 0, 0, gl.M(48.0f));
        ry9Var.setClipToPadding(false);
        ry9Var.setHideIfEmpty(false);
        nrb.l(ry9Var, 20, this.D1, kqbVar);
        getContext();
        pe4 pe4Var = new pe4(gl.M(8.0f), 0, ry9Var);
        this.L1 = pe4Var;
        pe4Var.P = false;
        ry9Var.setLayoutManager(pe4Var);
        ry9Var.setHorizontalScrollBarEnabled(false);
        ry9Var.setVerticalScrollBarEnabled(false);
        this.b.addView(ry9Var, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ry9Var.setOnScrollListener(new v6b(this, (byte) 7));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(58.0f);
        View view = new View(context);
        this.r1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, que.e(-1, 58, 51));
        I0(0.0f);
        ry9Var.setEmptyView(o5bVar);
        ry9Var.X1 = true;
        ry9Var.Y1 = false;
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public mec E0(Context context) {
        return new mec(this, context);
    }

    public abstract void F0(MotionEvent motionEvent, l7 l7Var);

    public final void G0(boolean z) {
        Integer num;
        View view = this.r1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.s1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.s1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.s1.setDuration(150L);
        this.s1.addListener(new t3a((byte) 14, this, z));
        this.s1.start();
    }

    public abstract void H0(String str);

    public final void I0(float f) {
        this.y1 = f;
        this.z1 = gl.S0(f, 1.0f, pqb.v0(this.E1, this.J0), pqb.v0(this.F1, this.J0));
        this.q1.setColorFilter(new PorterDuffColorFilter(this.z1, PorterDuff.Mode.MULTIPLY));
        K(this.z1);
        int i = this.z1;
        this.H0 = i;
        ry9 ry9Var = this.n1;
        ry9Var.setGlowColor(i);
        int S0 = gl.S0(f, 1.0f, pqb.w0(null, this.I1, false), pqb.w0(null, this.H1, false));
        int S02 = gl.S0(f, 1.0f, pqb.w0(null, this.K1, false), pqb.w0(null, this.J1, false));
        int childCount = ry9Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ry9Var.getChildAt(i2);
            if (childAt instanceof rc5) {
                ((rc5) childAt).a(S0, S0);
            } else if (childAt instanceof xc5) {
                ((xc5) childAt).f(this.r1.getTag() != null ? this.J1 : this.K1, S02);
            }
        }
        this.b.invalidate();
        ry9Var.invalidate();
        this.c.invalidate();
    }

    public void J0(int i) {
        this.n1.setTopGlowOffset(i);
        float f = i;
        this.m1.setTranslationY(f);
        this.t1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void K0(int i) {
        if (isShowing()) {
            this.n1.getViewTreeObserver().addOnPreDrawListener(new vja(this, i, (byte) 1));
        }
    }

    public void M0() {
        ry9 ry9Var = this.n1;
        if (ry9Var.getChildCount() > 0) {
            na9 L = ry9Var.L(0);
            int top = L != null ? L.a.getTop() - gl.M(8.0f) : 0;
            int i = (top <= 0 || L == null || L.b() != 0) ? 0 : top;
            if (top < 0 || L == null || L.b() != 0) {
                G0(true);
                top = i;
            } else {
                G0(false);
            }
            if (this.x1 != top) {
                this.x1 = top;
                J0(top);
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public void dismiss() {
        gl.u1(this.v1.L);
        super.dismiss();
    }

    @Override // nx0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.l1 == null) {
            TextView textView = new TextView(getContext());
            this.l1 = textView;
            nrb.X(textView, pqb.j5, this.J0);
            this.l1.setTextSize(1, 20.0f);
            this.l1.setTypeface(gl.o());
            this.l1.setLines(1);
            this.l1.setMaxLines(1);
            this.l1.setSingleLine(true);
            this.l1.setGravity((sc6.a0 ? 5 : 3) | 16);
            this.l1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.l1;
            FrameLayout.LayoutParams d = que.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.m1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).topMargin = gl.M(30.0f);
            frameLayout.getLayoutParams().height = gl.M(94.0f);
        }
        this.l1.setText(charSequence);
    }

    public void L0() {
    }
}
