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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class jpc extends ry0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final qh4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final r6a j1;
    public ai9 k1;
    public ai9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final teb p1;
    public final po4 q1;
    public final ipc r1;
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

    public jpc(int i, k0c k0cVar, Context context) {
        super(1, k0cVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = p0c.rj;
        this.z1 = p0c.c6;
        int i2 = p0c.X5;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = p0c.A6;
        int i3 = p0c.s6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = p0c.K5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = k0cVar;
        G0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = o40.e(context, R.drawable.sheet_shadow_round);
        gpc z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        ipc ipcVar = new ipc(this, context, k0cVar);
        this.r1 = ipcVar;
        ipcVar.y = true;
        ipcVar.updateColors();
        ipcVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        frameLayout.addView(ipcVar, n6f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        po4 po4Var = new po4(context, null);
        this.q1 = po4Var;
        po4Var.setViewType(6);
        po4Var.x = false;
        po4Var.setUseHeaderOffset(true);
        teb tebVar = new teb(context, po4Var, 1, null);
        this.p1 = tebVar;
        tebVar.addView(po4Var, 0, n6f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = wi6.M0(2131747764, null);
        j1b j1bVar = tebVar.d;
        j1bVar.setText(M0);
        String M02 = wi6.M0(2131745397, null);
        ud6 ud6Var = tebVar.e;
        ud6Var.setText(M02);
        tebVar.setVisibility(8);
        tebVar.setAnimateLayoutChange(true);
        tebVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        j1bVar.setTag(Integer.valueOf(i6));
        k0c k0cVar2 = tebVar.n;
        r1c.X(j1bVar, i6, k0cVar2);
        ud6Var.setTag(Integer.valueOf(i7));
        r1c.X(ud6Var, i7, k0cVar2);
        tebVar.H = i8;
        this.b.addView(tebVar, n6f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        r6a r6aVar = new r6a(this, context, k0cVar, (byte) 7);
        this.j1 = r6aVar;
        r6aVar.setOverScrollMode(2);
        r6aVar.setTag(13);
        r6aVar.setPadding(0, 0, 0, bm.M(48.0f));
        r6aVar.setClipToPadding(false);
        r6aVar.setHideIfEmpty(false);
        r1c.l(r6aVar, 20, this.z1, k0cVar);
        getContext();
        qh4 qh4Var = new qh4(bm.M(8.0f), 0, r6aVar);
        this.H1 = qh4Var;
        qh4Var.P = false;
        r6aVar.setLayoutManager(qh4Var);
        r6aVar.setHorizontalScrollBarEnabled(false);
        r6aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(r6aVar, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r6aVar.setOnScrollListener(new kab(this, (byte) 12));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1(), 51);
        layoutParams.topMargin = bm.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, n6f.e(-1, 58, 51));
        D0(0.0f);
        r6aVar.setEmptyView(tebVar);
        r6aVar.X1 = true;
        r6aVar.Y1 = false;
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public abstract void A0(MotionEvent motionEvent, n7 n7Var);

    public final void B0(boolean z) {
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
        this.o1.addListener(new uma((byte) 12, this, z));
        this.o1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        this.u1 = f;
        this.v1 = bm.U0(f, 1.0f, p0c.u0(this.A1, this.H0), p0c.u0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        G(this.v1);
        int i = this.v1;
        this.F0 = i;
        r6a r6aVar = this.j1;
        r6aVar.setGlowColor(i);
        int U0 = bm.U0(f, 1.0f, p0c.v0(null, this.E1, false), p0c.v0(null, this.D1, false));
        int U02 = bm.U0(f, 1.0f, p0c.v0(null, this.G1, false), p0c.v0(null, this.F1, false));
        int childCount = r6aVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = r6aVar.getChildAt(i2);
            if (childAt instanceof ri5) {
                ((ri5) childAt).a(U0, U0);
            } else if (childAt instanceof xi5) {
                ((xi5) childAt).f(this.n1.getTag() != null ? this.F1 : this.G1, U02);
            }
        }
        this.b.invalidate();
        r6aVar.invalidate();
        this.c.invalidate();
    }

    public void E0(int i) {
        this.j1.setTopGlowOffset(i);
        float f = i;
        this.i1.setTranslationY(f);
        this.p1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void F0(int i) {
        if (isShowing()) {
            this.j1.getViewTreeObserver().addOnPreDrawListener(new msa(this, i, (byte) 1));
        }
    }

    public void H0() {
        r6a r6aVar = this.j1;
        if (r6aVar.getChildCount() > 0) {
            cj9 N = r6aVar.N(0);
            int top = N != null ? N.a.getTop() - bm.M(8.0f) : 0;
            int i = (top <= 0 || N == null || N.b() != 0) ? 0 : top;
            if (top < 0 || N == null || N.b() != 0) {
                B0(true);
                top = i;
            } else {
                B0(false);
            }
            if (this.t1 != top) {
                this.t1 = top;
                E0(top);
            }
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        bm.x1(this.r1.L);
        super.dismiss();
    }

    @Override // ry0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            r1c.X(textView, p0c.d5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(bm.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            this.h1.setGravity((wi6.a0 ? 5 : 3) | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView2 = this.h1;
            FrameLayout.LayoutParams d = n6f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView2, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = bm.M(30.0f);
            frameLayout.getLayoutParams().height = bm.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public gpc z0(Context context) {
        return new gpc(this, context);
    }

    public void G0() {
    }
}
