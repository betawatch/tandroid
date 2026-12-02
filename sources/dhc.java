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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class dhc extends yx0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final qf4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final c1a j1;
    public tb9 k1;
    public tb9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final a8b p1;
    public final rm4 q1;
    public final chc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pm("colorProgress", (byte) 20);
    }

    public dhc(int i, atb atbVar, Context context) {
        super(1, atbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = etb.zj;
        this.z1 = etb.i6;
        int i2 = etb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = etb.G6;
        int i3 = etb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = etb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = atbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = m00.e(context, R.drawable.sheet_shadow_round);
        bhc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        chc chcVar = new chc(this, context, atbVar);
        this.r1 = chcVar;
        chcVar.y = true;
        chcVar.updateColors();
        chcVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        frameLayout.addView(chcVar, vxe.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        rm4 rm4Var = new rm4(context, null);
        this.q1 = rm4Var;
        rm4Var.setViewType(6);
        rm4Var.x = false;
        rm4Var.setUseHeaderOffset(true);
        a8b a8bVar = new a8b(context, rm4Var, 1, null);
        this.p1 = a8bVar;
        a8bVar.addView(rm4Var, 0, vxe.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = ue6.M0(2131747885, null);
        sua suaVar = a8bVar.d;
        suaVar.setText(M0);
        String M02 = ue6.M0(2131745522, null);
        t96 t96Var = a8bVar.e;
        t96Var.setText(M02);
        a8bVar.setVisibility(8);
        a8bVar.setAnimateLayoutChange(true);
        a8bVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        suaVar.setTag(Integer.valueOf(i6));
        atb atbVar2 = a8bVar.n;
        cub.X(suaVar, i6, atbVar2);
        t96Var.setTag(Integer.valueOf(i7));
        cub.X(t96Var, i7, atbVar2);
        a8bVar.H = i8;
        this.b.addView(a8bVar, vxe.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        c1a c1aVar = new c1a(this, context, atbVar, (byte) 6);
        this.j1 = c1aVar;
        c1aVar.setOverScrollMode(2);
        c1aVar.setTag(13);
        c1aVar.setPadding(0, 0, 0, gl.M(48.0f));
        c1aVar.setClipToPadding(false);
        c1aVar.setHideIfEmpty(false);
        cub.l(c1aVar, 20, this.z1, atbVar);
        getContext();
        qf4 qf4Var = new qf4(gl.M(8.0f), 0, c1aVar);
        this.H1 = qf4Var;
        qf4Var.P = false;
        c1aVar.setLayoutManager(qf4Var);
        c1aVar.setHorizontalScrollBarEnabled(false);
        c1aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(c1aVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        c1aVar.setOnScrollListener(new x5b(this, (byte) 8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, vxe.e(-1, 58, 51));
        C0(0.0f);
        c1aVar.setEmptyView(a8bVar);
        c1aVar.X1 = true;
        c1aVar.Y1 = false;
    }

    @Override // yx0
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
        this.o1.addListener(new d6a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        this.u1 = f;
        this.v1 = gl.S0(f, 1.0f, etb.v0(this.A1, this.H0), etb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i = this.v1;
        this.F0 = i;
        c1a c1aVar = this.j1;
        c1aVar.setGlowColor(i);
        int S0 = gl.S0(f, 1.0f, etb.w0(null, this.E1, false), etb.w0(null, this.D1, false));
        int S02 = gl.S0(f, 1.0f, etb.w0(null, this.G1, false), etb.w0(null, this.F1, false));
        int childCount = c1aVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = c1aVar.getChildAt(i2);
            if (childAt instanceof te5) {
                ((te5) childAt).a(S0, S0);
            } else if (childAt instanceof ze5) {
                ((ze5) childAt).f(this.n1.getTag() != null ? this.F1 : this.G1, S02);
            }
        }
        this.b.invalidate();
        c1aVar.invalidate();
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
            this.j1.getViewTreeObserver().addOnPreDrawListener(new hma(this, i, (byte) 1));
        }
    }

    public void G0() {
        c1a c1aVar = this.j1;
        if (c1aVar.getChildCount() > 0) {
            zc9 L = c1aVar.L(0);
            int top = L != null ? L.a.getTop() - gl.M(8.0f) : 0;
            int i = (top <= 0 || L == null || L.b() != 0) ? 0 : top;
            if (top < 0 || L == null || L.b() != 0) {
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

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public void dismiss() {
        gl.u1(this.r1.L);
        super.dismiss();
    }

    @Override // yx0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            cub.X(textView, etb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(gl.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            this.h1.setGravity((ue6.a0 ? 5 : 3) | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.h1;
            FrameLayout.LayoutParams d = vxe.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = gl.M(30.0f);
            frameLayout.getLayoutParams().height = gl.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public bhc y0(Context context) {
        return new bhc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, l7 l7Var);

    public void F0() {
    }
}
