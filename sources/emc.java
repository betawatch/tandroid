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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class emc extends vy0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final sh4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final wc9 j1;
    public cg9 k1;
    public cg9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final wcb p1;
    public final qo4 q1;
    public final dmc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pn("colorProgress", (byte) 20);
    }

    public emc(int i, yxb yxbVar, Context context) {
        super(1, yxbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = cyb.rj;
        this.z1 = cyb.c6;
        int i2 = cyb.X5;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = cyb.A6;
        int i3 = cyb.s6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = cyb.K5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = yxbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = o40.e(context, R.drawable.sheet_shadow_round);
        bmc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        dmc dmcVar = new dmc(this, context, yxbVar);
        this.r1 = dmcVar;
        dmcVar.y = true;
        dmcVar.updateColors();
        dmcVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        frameLayout.addView(dmcVar, h3f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        qo4 qo4Var = new qo4(context, null);
        this.q1 = qo4Var;
        qo4Var.setViewType(6);
        qo4Var.x = false;
        qo4Var.setUseHeaderOffset(true);
        wcb wcbVar = new wcb(context, qo4Var, 1, null);
        this.p1 = wcbVar;
        wcbVar.addView(qo4Var, 0, h3f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = hi6.M0(2131747813, null);
        kza kzaVar = wcbVar.d;
        kzaVar.setText(M0);
        String M02 = hi6.M0(2131745447, null);
        fd6 fd6Var = wcbVar.e;
        fd6Var.setText(M02);
        wcbVar.setVisibility(8);
        wcbVar.setAnimateLayoutChange(true);
        wcbVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        kzaVar.setTag(Integer.valueOf(i6));
        yxb yxbVar2 = wcbVar.n;
        ezb.X(kzaVar, i6, yxbVar2);
        fd6Var.setTag(Integer.valueOf(i7));
        ezb.X(fd6Var, i7, yxbVar2);
        wcbVar.H = i8;
        this.b.addView(wcbVar, h3f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        wc9 wc9Var = new wc9(this, context, yxbVar, (byte) 8);
        this.j1 = wc9Var;
        wc9Var.setOverScrollMode(2);
        wc9Var.setTag(13);
        wc9Var.setPadding(0, 0, 0, bm.M(48.0f));
        wc9Var.setClipToPadding(false);
        wc9Var.setHideIfEmpty(false);
        ezb.l(wc9Var, 20, this.z1, yxbVar);
        getContext();
        sh4 sh4Var = new sh4(bm.M(8.0f), 0, wc9Var);
        this.H1 = sh4Var;
        sh4Var.P = false;
        wc9Var.setLayoutManager(sh4Var);
        wc9Var.setHorizontalScrollBarEnabled(false);
        wc9Var.setVerticalScrollBarEnabled(false);
        this.b.addView(wc9Var, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        wc9Var.setOnScrollListener(new n8b(this, (byte) 10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, h3f.e(-1, 58, 51));
        C0(0.0f);
        wc9Var.setEmptyView(wcbVar);
        wc9Var.X1 = true;
        wc9Var.Y1 = false;
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.n1;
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
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.o1.setDuration(150L);
        this.o1.addListener(new haa((byte) 13, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        this.u1 = f;
        this.v1 = bm.T0(f, 1.0f, cyb.u0(this.A1, this.H0), cyb.u0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i = this.v1;
        this.F0 = i;
        wc9 wc9Var = this.j1;
        wc9Var.setGlowColor(i);
        int T0 = bm.T0(f, 1.0f, cyb.v0(null, this.E1, false), cyb.v0(null, this.D1, false));
        int T02 = bm.T0(f, 1.0f, cyb.v0(null, this.G1, false), cyb.v0(null, this.F1, false));
        int childCount = wc9Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wc9Var.getChildAt(i2);
            if (childAt instanceof di5) {
                ((di5) childAt).a(T0, T0);
            } else if (childAt instanceof ji5) {
                ((ji5) childAt).f(this.n1.getTag() != null ? this.F1 : this.G1, T02);
            }
        }
        this.b.invalidate();
        wc9Var.invalidate();
        this.c.invalidate();
    }

    public void D0(int i) {
        this.j1.setTopGlowOffset(i);
        float f = i;
        this.i1.setTranslationY(f);
        this.p1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void E0(int i) {
        if (isShowing()) {
            this.j1.getViewTreeObserver().addOnPreDrawListener(new rqa(this, i, (byte) 1));
        }
    }

    public void G0() {
        wc9 wc9Var = this.j1;
        if (wc9Var.getChildCount() > 0) {
            eh9 M = wc9Var.M(0);
            int top = M != null ? M.a.getTop() - bm.M(8.0f) : 0;
            int i = (top <= 0 || M == null || M.b() != 0) ? 0 : top;
            if (top < 0 || M == null || M.b() != 0) {
                A0(true);
                top = i;
            } else {
                A0(false);
            }
            if (this.t1 != top) {
                this.t1 = top;
                D0(top);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        bm.w1(this.r1.L);
        super.dismiss();
    }

    @Override // vy0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            ezb.X(textView, cyb.d5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(bm.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            this.h1.setGravity((hi6.a0 ? 5 : 3) | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.h1;
            FrameLayout.LayoutParams d = h3f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = bm.M(30.0f);
            frameLayout.getLayoutParams().height = bm.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public bmc y0(Context context) {
        return new bmc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
