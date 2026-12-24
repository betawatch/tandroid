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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class ou4 extends FrameLayout implements nb4, h0c {
    public Runnable E;
    public long F;
    public final qo G;
    public final ArrayList H;
    public final d1c I;
    public nu4 J;
    public int K;
    public final mn0 a;
    public final mn0 b;
    public final ob4 c;
    public final k0c d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public qm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public ou4(Context context, k0c k0cVar) {
        super(context);
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, false);
        this.b = new mn0(1, this, a73Var, 380L, true);
        this.c = new ob4(2, this, vo.a, 280L);
        this.F = -1L;
        this.G = new qo((int[]) null);
        this.H = new ArrayList();
        this.d = k0cVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | xw7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((wi6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, o6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, o6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new th3(this, (byte) 21));
        addView(imageView2, o6f.d(24, 24.0f, (wi6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        d1c d1cVar = new d1c((byte) 7, getContext(), this);
        this.I = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setVisibility(0);
        addView(d1cVar, o6f.d(-2, 32.0f, (wi6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.Hi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        mn0 mn0Var = this.a;
        if (j > 0 && z != mn0Var.f) {
            if (z) {
                j = 380;
            }
            mn0Var.d = j;
            ob4 ob4Var = mn0Var.h;
            if (ob4Var != null) {
                ob4Var.d = j;
            }
            a73 a73Var = z ? a73.h : a73.g;
            mn0Var.c = a73Var;
            if (ob4Var != null) {
                ob4Var.c = a73Var;
            }
        }
        mn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(bm.M(6.0f) + ((int) this.c.f), bm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + bm.M(48.0f);
        if (!wi6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = bm.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((ml4) arrayList.get(i)).h) {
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
        qm0 qm0Var = this.s;
        if (qm0Var != null) {
            qm0Var.setBounds(getPaddingLeft() - bm.M(4.0f), getPaddingTop() - bm.M(4.0f), bm.M(4.0f) + (getWidth() - getPaddingRight()), bm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ml4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new j7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) a73.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        d1c d1cVar = this.I;
        TransitionManager.beginDelayedTransition(d1cVar, transitionSet);
        int i = 0;
        while (i < d1cVar.getChildCount()) {
            if (!arrayList2.remove(((s7) d1cVar.getChildAt(i)).getFilter())) {
                d1cVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ml4 ml4Var = (ml4) arrayList2.get(i2);
            ml4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(ml4Var);
            s7Var.setOnClickListener(new bh3(this, s7Var, (byte) 15));
            boolean z = wi6.a0;
            d1cVar.addView(s7Var, o6f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < d1cVar.getChildCount()) {
            ((s7) d1cVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        d1cVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(ml4 ml4Var) {
        ul3 ul3Var;
        if (ml4Var.h) {
            this.H.remove(ml4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            nu4 nu4Var = this.J;
            if (nu4Var == null || (ul3Var = ((rl3) nu4Var).a.D0) == null) {
                return;
            }
            ul3Var.R(false);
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
        qm0 qm0Var = this.s;
        boolean z2 = true;
        if (qm0Var == null || qm0Var.c == i2) {
            z = false;
        } else {
            qm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(nu4 nu4Var) {
        this.J = nu4Var;
    }

    public void setupBlurredBackground(qm0 qm0Var) {
        vu8.s(qm0Var, bm.M(20.0f), 4.0f);
        this.s = qm0Var;
    }

    @Override // h0c
    public final void updateColors() {
        int p1;
        Drawable Z;
        k0c k0cVar = this.d;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        if (this.x) {
            Z = p0c.b0(bm.M(20.0f), p0c.u0(p0c.X5, k0cVar));
        } else {
            int M = bm.M(20.0f);
            if (this.y) {
                p1 = p0c.u0(p0c.X5, k0cVar);
            } else {
                p1 = p0c.p1(a ? 0.07f : 0.05f, p0c.u0(p0c.A6, k0cVar));
            }
            Z = p0c.Z(M, p1);
        }
        this.w = Z;
        int i = p0c.A6;
        int p12 = p0c.p1(0.6f, p0c.u0(i, k0cVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = p0c.p1(0.6f, p0c.u0(i, k0cVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, bm.M(17.0f)));
        int p14 = p0c.p1(0.5f, p0c.u0(i, k0cVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(p14);
        n7Var.setTextColor(p0c.u0(i, k0cVar));
        n7Var.setCursorColor(p0c.u0(p0c.Hi, k0cVar));
        qm0 qm0Var = this.s;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(p0c.p1(0.6f, p0c.u0(p0c.A6, k0cVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, bm.M(17.0f)));
            }
        }
        d1c d1cVar = this.I;
        int childCount2 = d1cVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (d1cVar.getChildAt(i3) instanceof s7) {
                ((s7) d1cVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            wt4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            wt4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
