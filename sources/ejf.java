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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ejf extends ny0 {
    public boolean A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public final qe4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final b78 m1;
    public z79 n1;
    public z79 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final r0b s1;
    public final fl4 t1;
    public final djf u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new eo("colorProgress", (byte) 20);
    }

    public ejf(int i, ave aveVar, Context context) {
        super(1, aveVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = eve.rj;
        this.C1 = eve.c6;
        int i2 = eve.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = eve.A6;
        int i3 = eve.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = eve.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = aveVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = b50.e(context, R.drawable.sheet_shadow_round);
        cjf z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        djf djfVar = new djf(this, context, aveVar);
        this.u1 = djfVar;
        djfVar.y = true;
        djfVar.updateColors();
        djfVar.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        frameLayout.addView(djfVar, f2i.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        fl4 fl4Var = new fl4(context, null);
        this.t1 = fl4Var;
        fl4Var.setViewType(6);
        fl4Var.x = false;
        fl4Var.setUseHeaderOffset(true);
        r0b r0bVar = new r0b(context, fl4Var, 1, null);
        this.s1 = r0bVar;
        r0bVar.addView(fl4Var, 0, f2i.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = md6.M0(2131747703, null);
        coa coaVar = r0bVar.d;
        coaVar.setText(M0);
        String M02 = md6.M0(2131745336, null);
        x76 x76Var = r0bVar.e;
        x76Var.setText(M02);
        r0bVar.setVisibility(8);
        r0bVar.setAnimateLayoutChange(true);
        r0bVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        coaVar.setTag(Integer.valueOf(i6));
        ave aveVar2 = r0bVar.n;
        fwe.X(coaVar, i6, aveVar2);
        x76Var.setTag(Integer.valueOf(i7));
        fwe.X(x76Var, i7, aveVar2);
        r0bVar.K = i8;
        this.b.addView(r0bVar, f2i.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        b78 b78Var = new b78(this, context, aveVar, (byte) 11);
        this.m1 = b78Var;
        b78Var.setOverScrollMode(2);
        b78Var.setTag(13);
        b78Var.setPadding(0, 0, 0, pm.M(48.0f));
        b78Var.setClipToPadding(false);
        b78Var.setHideIfEmpty(false);
        fwe.l(b78Var, 20, this.C1, aveVar);
        getContext();
        qe4 qe4Var = new qe4(pm.M(8.0f), 0, b78Var);
        this.K1 = qe4Var;
        qe4Var.P = false;
        b78Var.setLayoutManager(qe4Var);
        b78Var.setHorizontalScrollBarEnabled(false);
        b78Var.setVerticalScrollBarEnabled(false);
        this.b.addView(b78Var, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        b78Var.setOnScrollListener(new uha(this, (byte) 20));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, f2i.e(-1, 58, 51));
        D0(0.0f);
        b78Var.setEmptyView(r0bVar);
        b78Var.a2 = true;
        b78Var.b2 = false;
    }

    public abstract void A0(MotionEvent motionEvent, n7 n7Var);

    public final void B0(boolean z) {
        Integer num;
        View view = this.q1;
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
        AnimatorSet animatorSet = this.r1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.r1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.r1.setDuration(150L);
        this.r1.addListener(new qfa(this, z, (byte) 11));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        this.x1 = f;
        this.y1 = pm.U0(f, 1.0f, eve.u0(this.D1, this.K0), eve.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i = this.y1;
        this.I0 = i;
        b78 b78Var = this.m1;
        b78Var.setGlowColor(i);
        int U0 = pm.U0(f, 1.0f, eve.v0(null, this.H1, false), eve.v0(null, this.G1, false));
        int U02 = pm.U0(f, 1.0f, eve.v0(null, this.J1, false), eve.v0(null, this.I1, false));
        int childCount = b78Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = b78Var.getChildAt(i2);
            if (childAt instanceof td5) {
                ((td5) childAt).a(U0, U0);
            } else if (childAt instanceof zd5) {
                ((zd5) childAt).f(this.q1.getTag() != null ? this.I1 : this.J1, U02);
            }
        }
        this.b.invalidate();
        b78Var.invalidate();
        this.c.invalidate();
    }

    public void E0(int i) {
        this.m1.setTopGlowOffset(i);
        float f = i;
        this.l1.setTranslationY(f);
        this.s1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void F0(int i) {
        if (isShowing()) {
            this.m1.getViewTreeObserver().addOnPreDrawListener(new tfa(this, i, (byte) 1));
        }
    }

    public void H0() {
        b78 b78Var = this.m1;
        if (b78Var.getChildCount() > 0) {
            z89 N = b78Var.N(0);
            int top = N != null ? N.a.getTop() - pm.M(8.0f) : 0;
            int i = (top <= 0 || N == null || N.b() != 0) ? 0 : top;
            if (top < 0 || N == null || N.b() != 0) {
                B0(true);
                top = i;
            } else {
                B0(false);
            }
            if (this.w1 != top) {
                this.w1 = top;
                E0(top);
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        pm.x1(this.u1.O);
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            fwe.X(textView, eve.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(pm.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            this.k1.setGravity((md6.a0 ? 5 : 3) | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.k1;
            FrameLayout.LayoutParams d = f2i.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = pm.M(30.0f);
            frameLayout.getLayoutParams().height = pm.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public cjf z0(Context context) {
        return new cjf(this, context);
    }

    public void G0() {
    }
}
