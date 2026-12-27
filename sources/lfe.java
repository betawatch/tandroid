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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class lfe extends d01 {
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
    public final em4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final uca m1;
    public on9 n1;
    public on9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final ilb s1;
    public final ht4 t1;
    public final kfe u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new po("colorProgress", (byte) 20);
    }

    public lfe(int i, bqd bqdVar, Context context) {
        super(1, bqdVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = fqd.rj;
        this.C1 = fqd.c6;
        int i2 = fqd.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = fqd.A6;
        int i3 = fqd.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = fqd.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = bqdVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = w50.e(context, R.drawable.sheet_shadow_round);
        jfe z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        kfe kfeVar = new kfe(this, context, bqdVar);
        this.u1 = kfeVar;
        kfeVar.y = true;
        kfeVar.updateColors();
        kfeVar.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        frameLayout.addView(kfeVar, hyg.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        ht4 ht4Var = new ht4(context, null);
        this.t1 = ht4Var;
        ht4Var.setViewType(6);
        ht4Var.x = false;
        ht4Var.setUseHeaderOffset(true);
        ilb ilbVar = new ilb(context, ht4Var, 1, null);
        this.s1 = ilbVar;
        ilbVar.addView(ht4Var, 0, hyg.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = oo6.M0(2131747736, null);
        y7b y7bVar = ilbVar.d;
        y7bVar.setText(M0);
        String M02 = oo6.M0(2131745369, null);
        nj6 nj6Var = ilbVar.e;
        nj6Var.setText(M02);
        ilbVar.setVisibility(8);
        ilbVar.setAnimateLayoutChange(true);
        ilbVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        y7bVar.setTag(Integer.valueOf(i6));
        bqd bqdVar2 = ilbVar.n;
        hrd.X(y7bVar, i6, bqdVar2);
        nj6Var.setTag(Integer.valueOf(i7));
        hrd.X(nj6Var, i7, bqdVar2);
        ilbVar.K = i8;
        this.b.addView(ilbVar, hyg.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        uca ucaVar = new uca(this, context, bqdVar, (byte) 7);
        this.m1 = ucaVar;
        ucaVar.setOverScrollMode(2);
        ucaVar.setTag(13);
        ucaVar.setPadding(0, 0, 0, an.M(48.0f));
        ucaVar.setClipToPadding(false);
        ucaVar.setHideIfEmpty(false);
        hrd.l(ucaVar, 20, this.C1, bqdVar);
        getContext();
        em4 em4Var = new em4(an.M(8.0f), 0, ucaVar);
        this.K1 = em4Var;
        em4Var.P = false;
        ucaVar.setLayoutManager(em4Var);
        ucaVar.setHorizontalScrollBarEnabled(false);
        ucaVar.setVerticalScrollBarEnabled(false);
        this.b.addView(ucaVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ucaVar.setOnScrollListener(new obb(this, (byte) 13));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, hyg.e(-1, 58, 51));
        D0(0.0f);
        ucaVar.setEmptyView(ilbVar);
        ucaVar.a2 = true;
        ucaVar.b2 = false;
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
        this.r1.addListener(new tya((byte) 11, this, z));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        this.x1 = f;
        this.y1 = an.U0(f, 1.0f, fqd.u0(this.D1, this.K0), fqd.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i = this.y1;
        this.I0 = i;
        uca ucaVar = this.m1;
        ucaVar.setGlowColor(i);
        int U0 = an.U0(f, 1.0f, fqd.v0(null, this.H1, false), fqd.v0(null, this.G1, false));
        int U02 = an.U0(f, 1.0f, fqd.v0(null, this.J1, false), fqd.v0(null, this.I1, false));
        int childCount = ucaVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ucaVar.getChildAt(i2);
            if (childAt instanceof vn5) {
                ((vn5) childAt).a(U0, U0);
            } else if (childAt instanceof bo5) {
                ((bo5) childAt).f(this.q1.getTag() != null ? this.I1 : this.J1, U02);
            }
        }
        this.b.invalidate();
        ucaVar.invalidate();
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
            this.m1.getViewTreeObserver().addOnPreDrawListener(new wya(this, i, (byte) 1));
        }
    }

    public void H0() {
        uca ucaVar = this.m1;
        if (ucaVar.getChildCount() > 0) {
            qo9 N = ucaVar.N(0);
            int top = N != null ? N.a.getTop() - an.M(8.0f) : 0;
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

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        an.x1(this.u1.O);
        super.dismiss();
    }

    @Override // d01, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            hrd.X(textView, fqd.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(an.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            this.k1.setGravity((oo6.a0 ? 5 : 3) | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.k1;
            FrameLayout.LayoutParams d = hyg.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = an.M(30.0f);
            frameLayout.getLayoutParams().height = an.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public jfe z0(Context context) {
        return new jfe(this, context);
    }

    public void G0() {
    }
}
