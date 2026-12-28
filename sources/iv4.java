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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class iv4 extends FrameLayout implements kc4, tie {
    public Runnable H;
    public long I;
    public final cp J;
    public final ArrayList K;
    public final oje L;
    public hv4 M;
    public int N;
    public final fo0 a;
    public final fo0 b;
    public final lc4 c;
    public final wie d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public in0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public iv4(Context context, wie wieVar) {
        super(context);
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, false);
        this.b = new fo0(1, this, h63Var, 380L, true);
        this.c = new lc4(2, this, hp.a, 280L);
        this.I = -1L;
        this.J = new cp((int[]) null);
        this.K = new ArrayList();
        this.d = wieVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | yv7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(nm.M(48.0f), 0, nm.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((ki6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new u(this, (byte) 28));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new th3(this, (byte) 22));
        addView(imageView2, nqh.d(24, 24.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        oje ojeVar = new oje((byte) 8, getContext(), this);
        this.L = ojeVar;
        ojeVar.setOrientation(0);
        ojeVar.setVisibility(0);
        addView(ojeVar, nqh.d(-2, 32.0f, (ki6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            qu4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            qu4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.Hi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.I;
        fo0 fo0Var = this.a;
        if (j > 0 && z != fo0Var.f) {
            if (z) {
                j = 380;
            }
            fo0Var.d = j;
            lc4 lc4Var = fo0Var.h;
            if (lc4Var != null) {
                lc4Var.d = j;
            }
            h63 h63Var = z ? h63.h : h63.g;
            fo0Var.c = h63Var;
            if (lc4Var != null) {
                lc4Var.c = h63Var;
            }
        }
        fo0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(nm.M(6.0f) + ((int) this.c.f), nm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + nm.M(48.0f);
        if (!ki6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = nm.Q;
        l7 l7Var = this.r;
        rect.set(measuredWidth, 0, l7Var.getMeasuredWidth() - max, l7Var.getMeasuredHeight());
        l7Var.setClipBounds(rect);
        l7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((km4) arrayList.get(i)).h) {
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
        in0 in0Var = this.s;
        if (in0Var != null) {
            in0Var.setBounds(getPaddingLeft() - nm.M(4.0f), getPaddingTop() - nm.M(4.0f), nm.M(4.0f) + (getWidth() - getPaddingRight()), nm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((km4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f() {
        ArrayList arrayList = this.K;
        boolean isEmpty = arrayList.isEmpty();
        byte b = 1;
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new h7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) h63.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, b));
        oje ojeVar = this.L;
        TransitionManager.beginDelayedTransition(ojeVar, transitionSet);
        int i = 0;
        while (i < ojeVar.getChildCount()) {
            if (!arrayList2.remove(((q7) ojeVar.getChildAt(i)).getFilter())) {
                ojeVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            km4 km4Var = (km4) arrayList2.get(i2);
            km4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(km4Var);
            q7Var.setOnClickListener(new uh3(this, q7Var, (byte) 15));
            boolean z = ki6.a0;
            ojeVar.addView(q7Var, nqh.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < ojeVar.getChildCount()) {
            ((q7) ojeVar.getChildAt(i3)).setExpanded(i3 == this.N);
            i3++;
        }
        ojeVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(km4 km4Var) {
        hm3 hm3Var;
        if (km4Var.h) {
            this.K.remove(km4Var);
            int i = this.N;
            if (i < 0 || i > r0.size() - 1) {
                this.N = r0.size() - 1;
            }
            f();
            hv4 hv4Var = this.M;
            if (hv4Var == null || (hm3Var = ((gm3) hv4Var).a.G0) == null) {
                return;
            }
            hm3Var.R(false);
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
        in0 in0Var = this.s;
        boolean z2 = true;
        if (in0Var == null || in0Var.c == i2) {
            z = false;
        } else {
            in0Var.setAlpha(i2);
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
        this.I = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.H = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(hv4 hv4Var) {
        this.M = hv4Var;
    }

    public void setupBlurredBackground(in0 in0Var) {
        vs8.s(in0Var, nm.M(20.0f), 4.0f);
        this.s = in0Var;
    }

    @Override // tie
    public final void updateColors() {
        int q1;
        Drawable Z;
        wie wieVar = this.d;
        boolean a = wieVar != null ? wieVar.a() : aje.I.o();
        if (this.x) {
            Z = aje.b0(nm.M(20.0f), aje.u0(aje.X5, wieVar));
        } else {
            int M = nm.M(20.0f);
            if (this.y) {
                q1 = aje.u0(aje.X5, wieVar);
            } else {
                q1 = aje.q1(a ? 0.07f : 0.05f, aje.u0(aje.A6, wieVar));
            }
            Z = aje.Z(M, q1);
        }
        this.w = Z;
        int i = aje.A6;
        int q12 = aje.q1(0.6f, aje.u0(i, wieVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = aje.q1(0.6f, aje.u0(i, wieVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(aje.d0(aje.u0(aje.c6, wieVar), 1, nm.M(17.0f)));
        int q14 = aje.q1(0.5f, aje.u0(i, wieVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(q14);
        l7Var.setTextColor(aje.u0(i, wieVar));
        l7Var.setCursorColor(aje.u0(aje.Hi, wieVar));
        in0 in0Var = this.s;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(aje.q1(0.6f, aje.u0(aje.A6, wieVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(aje.d0(aje.u0(aje.c6, wieVar), 1, nm.M(17.0f)));
            }
        }
        oje ojeVar = this.L;
        int childCount2 = ojeVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (ojeVar.getChildAt(i3) instanceof q7) {
                ((q7) ojeVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
