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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class or4 extends FrameLayout implements b94, hqb {
    public Runnable E;
    public long F;
    public final on G;
    public final ArrayList H;
    public final drb I;
    public nr4 J;
    public int K;
    public final fm0 a;
    public final fm0 b;
    public final c94 c;
    public final kqb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public jl0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public or4(Context context, kqb kqbVar) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 380L, false);
        this.b = new fm0(1, this, t43Var, 380L, true);
        this.c = new c94(2, this, tn.a, 280L);
        this.F = -1L;
        this.G = new on(null);
        this.H = new ArrayList();
        this.d = kqbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | ep7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(gl.M(48.0f), 0, gl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((sc6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new vh3(this, (byte) 20));
        addView(imageView2, que.d(24, 24.0f, (sc6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        drb drbVar = new drb((byte) 7, getContext(), this);
        this.I = drbVar;
        drbVar.setOrientation(0);
        drbVar.setVisibility(0);
        addView(drbVar, que.d(-2, 32.0f, (sc6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.Pi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        fm0 fm0Var = this.a;
        if (j > 0 && z != fm0Var.f) {
            if (z) {
                j = 380;
            }
            fm0Var.d = j;
            c94 c94Var = fm0Var.h;
            if (c94Var != null) {
                c94Var.d = j;
            }
            t43 t43Var = z ? t43.h : t43.g;
            fm0Var.c = t43Var;
            if (c94Var != null) {
                c94Var.c = t43Var;
            }
        }
        fm0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(gl.M(6.0f) + ((int) this.c.f), gl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + gl.M(48.0f);
        if (!sc6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = gl.Q;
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
            if (((mi4) arrayList.get(i)).h) {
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
        jl0 jl0Var = this.s;
        if (jl0Var != null) {
            jl0Var.setBounds(getPaddingLeft() - gl.M(4.0f), getPaddingTop() - gl.M(4.0f), gl.M(4.0f) + (getWidth() - getPaddingRight()), gl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((mi4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) t43.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, b));
        drb drbVar = this.I;
        TransitionManager.beginDelayedTransition(drbVar, transitionSet);
        int i = 0;
        while (i < drbVar.getChildCount()) {
            if (!arrayList2.remove(((q7) drbVar.getChildAt(i)).getFilter())) {
                drbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            mi4 mi4Var = (mi4) arrayList2.get(i2);
            mi4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(mi4Var);
            q7Var.setOnClickListener(new se3(this, q7Var, (byte) 14));
            boolean z = sc6.a0;
            drbVar.addView(q7Var, que.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < drbVar.getChildCount()) {
            ((q7) drbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        drbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(mi4 mi4Var) {
        kj3 kj3Var;
        if (mi4Var.h) {
            this.H.remove(mi4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            nr4 nr4Var = this.J;
            if (nr4Var == null || (kj3Var = ((gj3) nr4Var).a.D0) == null) {
                return;
            }
            kj3Var.S(false);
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
        jl0 jl0Var = this.s;
        boolean z2 = true;
        if (jl0Var == null || jl0Var.c == i2) {
            z = false;
        } else {
            jl0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(nr4 nr4Var) {
        this.J = nr4Var;
    }

    public void setupBlurredBackground(jl0 jl0Var) {
        km8.r(jl0Var, gl.M(20.0f), 4.0f);
        this.s = jl0Var;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            wq4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            wq4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override // hqb
    public final void updateColors() {
        int p1;
        Drawable b0;
        kqb kqbVar = this.d;
        boolean a = kqbVar != null ? kqbVar.a() : pqb.I.o();
        if (this.x) {
            b0 = pqb.d0(gl.M(20.0f), pqb.v0(pqb.d6, kqbVar));
        } else {
            int M = gl.M(20.0f);
            if (this.y) {
                p1 = pqb.v0(pqb.d6, kqbVar);
            } else {
                p1 = pqb.p1(a ? 0.07f : 0.05f, pqb.v0(pqb.G6, kqbVar));
            }
            b0 = pqb.b0(M, p1);
        }
        this.w = b0;
        int i = pqb.G6;
        int p12 = pqb.p1(0.6f, pqb.v0(i, kqbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = pqb.p1(0.6f, pqb.v0(i, kqbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(pqb.f0(pqb.v0(pqb.i6, kqbVar), 1, gl.M(17.0f)));
        int p14 = pqb.p1(0.5f, pqb.v0(i, kqbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(pqb.v0(i, kqbVar));
        l7Var.setCursorColor(pqb.v0(pqb.Pi, kqbVar));
        jl0 jl0Var = this.s;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(pqb.p1(0.6f, pqb.v0(pqb.G6, kqbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(pqb.f0(pqb.v0(pqb.i6, kqbVar), 1, gl.M(17.0f)));
            }
        }
        drb drbVar = this.I;
        int childCount2 = drbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (drbVar.getChildAt(i3) instanceof q7) {
                ((q7) drbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
