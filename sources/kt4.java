// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class kt4 extends FrameLayout implements ta4, ptb {
    public Runnable E;
    public long F;
    public final co G;
    public final ArrayList H;
    public final kub I;
    public jt4 J;
    public int K;
    public final dn0 a;
    public final dn0 b;
    public final ua4 c;
    public final stb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public hm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public kt4(Context context, stb stbVar) {
        super(context);
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, false);
        this.b = new dn0(1, this, k63Var, 380L, true);
        this.c = new ua4(2, this, io.a, 280L);
        this.F = -1L;
        this.G = new co((int[]) null);
        this.H = new ArrayList();
        this.d = stbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | es7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((qf6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.d(-2, -1.0f, (qf6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new lj3(this, (byte) 20));
        addView(imageView2, sye.d(24, 24.0f, (qf6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        kub kubVar = new kub((byte) 7, getContext(), this);
        this.I = kubVar;
        kubVar.setOrientation(0);
        kubVar.setVisibility(0);
        addView(kubVar, sye.d(-2, 32.0f, (qf6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ss4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ss4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.Pi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        dn0 dn0Var = this.a;
        if (j > 0 && z != dn0Var.f) {
            if (z) {
                j = 380;
            }
            dn0Var.d = j;
            ua4 ua4Var = dn0Var.h;
            if (ua4Var != null) {
                ua4Var.d = j;
            }
            k63 k63Var = z ? k63.h : k63.g;
            dn0Var.c = k63Var;
            if (ua4Var != null) {
                ua4Var.c = k63Var;
            }
        }
        dn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pl.M(6.0f) + ((int) this.c.f), pl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pl.M(48.0f);
        if (!qf6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pl.Q;
        l7 l7Var = this.r;
        rect.set(measuredWidth, 0, l7Var.getMeasuredWidth() - max, l7Var.getMeasuredHeight());
        l7Var.setClipBounds(rect);
        l7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((kk4) arrayList.get(i)).h) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.w.draw(canvas);
        }
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.setBounds(getPaddingLeft() - pl.M(4.0f), getPaddingTop() - pl.M(4.0f), pl.M(4.0f) + (getWidth() - getPaddingRight()), pl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((kk4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f() {
        ArrayList arrayList = this.H;
        boolean isEmpty = arrayList.isEmpty();
        byte b = 1;
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new h7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) k63.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, b));
        kub kubVar = this.I;
        TransitionManager.beginDelayedTransition(kubVar, transitionSet);
        int i = 0;
        while (i < kubVar.getChildCount()) {
            if (!arrayList2.remove(((q7) kubVar.getChildAt(i)).getFilter())) {
                kubVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            kk4 kk4Var = (kk4) arrayList2.get(i2);
            kk4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(kk4Var);
            q7Var.setOnClickListener(new jg3(this, q7Var, (byte) 14));
            boolean z = qf6.a0;
            kubVar.addView(q7Var, sye.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < kubVar.getChildCount()) {
            ((q7) kubVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        kubVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(kk4 kk4Var) {
        zk3 zk3Var;
        if (kk4Var.h) {
            this.H.remove(kk4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            jt4 jt4Var = this.J;
            if (jt4Var == null || (zk3Var = ((wk3) jt4Var).a.D0) == null) {
                return;
            }
            zk3Var.Q(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        hm0 hm0Var = this.s;
        boolean z2 = true;
        if (hm0Var == null || hm0Var.c == i2) {
            z = false;
        } else {
            hm0Var.setAlpha(i2);
            z = true;
        }
        Drawable drawable = this.w;
        if (drawable == null || drawable.getAlpha() == (i = 255 - i2)) {
            z2 = z;
        } else {
            this.w.setAlpha(i);
        }
        if (z2) {
            invalidate();
        }
    }

    public void setCloseButtonHideDuration(long j) {
        this.F = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(jt4 jt4Var) {
        this.J = jt4Var;
    }

    public void setupBlurredBackground(hm0 hm0Var) {
        op8.r(hm0Var, pl.M(20.0f), 4.0f);
        this.s = hm0Var;
    }

    @Override // ptb
    public final void updateColors() {
        int p1;
        Drawable b0;
        stb stbVar = this.d;
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        if (this.x) {
            b0 = wtb.d0(pl.M(20.0f), wtb.v0(wtb.d6, stbVar));
        } else {
            int M = pl.M(20.0f);
            if (this.y) {
                p1 = wtb.v0(wtb.d6, stbVar);
            } else {
                p1 = wtb.p1(b ? 0.07f : 0.05f, wtb.v0(wtb.G6, stbVar));
            }
            b0 = wtb.b0(M, p1);
        }
        this.w = b0;
        int i = wtb.G6;
        int p12 = wtb.p1(0.6f, wtb.v0(i, stbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = wtb.p1(0.6f, wtb.v0(i, stbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, pl.M(17.0f)));
        int p14 = wtb.p1(0.5f, wtb.v0(i, stbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(wtb.v0(i, stbVar));
        l7Var.setCursorColor(wtb.v0(wtb.Pi, stbVar));
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(wtb.p1(0.6f, wtb.v0(wtb.G6, stbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(wtb.f0(wtb.v0(wtb.i6, stbVar), 1, pl.M(17.0f)));
            }
        }
        kub kubVar = this.I;
        int childCount2 = kubVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (kubVar.getChildAt(i3) instanceof q7) {
                ((q7) kubVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
