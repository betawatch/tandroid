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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class tr4 extends FrameLayout implements d94, qrb {
    public Runnable E;
    public long F;
    public final pn G;
    public final ArrayList H;
    public final lsb I;
    public sr4 J;
    public int K;
    public final fm0 a;
    public final fm0 b;
    public final e94 c;
    public final trb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public jl0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public tr4(Context context, trb trbVar) {
        super(context);
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, false);
        this.b = new fm0(1, this, v43Var, 380L, true);
        this.c = new e94(2, this, un.a, 280L);
        this.F = -1L;
        this.G = new pn((int[]) null);
        this.H = new ArrayList();
        this.d = trbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | lq7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(hl.M(48.0f), 0, hl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((xd6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new yh3(this, (byte) 20));
        addView(imageView2, rwe.d(24, 24.0f, (xd6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        lsb lsbVar = new lsb((byte) 7, getContext(), this);
        this.I = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setVisibility(0);
        addView(lsbVar, rwe.d(-2, 32.0f, (xd6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            br4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            br4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.Pi));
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
            e94 e94Var = fm0Var.h;
            if (e94Var != null) {
                e94Var.d = j;
            }
            v43 v43Var = z ? v43.h : v43.g;
            fm0Var.c = v43Var;
            if (e94Var != null) {
                e94Var.c = v43Var;
            }
        }
        fm0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(hl.M(6.0f) + ((int) this.c.f), hl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + hl.M(48.0f);
        if (!xd6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = hl.Q;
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
            if (((ti4) arrayList.get(i)).h) {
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
            jl0Var.setBounds(getPaddingLeft() - hl.M(4.0f), getPaddingTop() - hl.M(4.0f), hl.M(4.0f) + (getWidth() - getPaddingRight()), hl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ti4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) v43.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, b));
        lsb lsbVar = this.I;
        TransitionManager.beginDelayedTransition(lsbVar, transitionSet);
        int i = 0;
        while (i < lsbVar.getChildCount()) {
            if (!arrayList2.remove(((q7) lsbVar.getChildAt(i)).getFilter())) {
                lsbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ti4 ti4Var = (ti4) arrayList2.get(i2);
            ti4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(ti4Var);
            q7Var.setOnClickListener(new ve3(this, q7Var, (byte) 14));
            boolean z = xd6.a0;
            lsbVar.addView(q7Var, rwe.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < lsbVar.getChildCount()) {
            ((q7) lsbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        lsbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(ti4 ti4Var) {
        mj3 mj3Var;
        if (ti4Var.h) {
            this.H.remove(ti4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            sr4 sr4Var = this.J;
            if (sr4Var == null || (mj3Var = ((jj3) sr4Var).a.D0) == null) {
                return;
            }
            mj3Var.S(false);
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

    public void setSearchFiltersListener(sr4 sr4Var) {
        this.J = sr4Var;
    }

    public void setupBlurredBackground(jl0 jl0Var) {
        tn8.r(jl0Var, hl.M(20.0f), 4.0f);
        this.s = jl0Var;
    }

    @Override // qrb
    public final void updateColors() {
        int p1;
        Drawable b0;
        trb trbVar = this.d;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        if (this.x) {
            b0 = xrb.d0(hl.M(20.0f), xrb.v0(xrb.d6, trbVar));
        } else {
            int M = hl.M(20.0f);
            if (this.y) {
                p1 = xrb.v0(xrb.d6, trbVar);
            } else {
                p1 = xrb.p1(a ? 0.07f : 0.05f, xrb.v0(xrb.G6, trbVar));
            }
            b0 = xrb.b0(M, p1);
        }
        this.w = b0;
        int i = xrb.G6;
        int p12 = xrb.p1(0.6f, xrb.v0(i, trbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = xrb.p1(0.6f, xrb.v0(i, trbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 1, hl.M(17.0f)));
        int p14 = xrb.p1(0.5f, xrb.v0(i, trbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(xrb.v0(i, trbVar));
        l7Var.setCursorColor(xrb.v0(xrb.Pi, trbVar));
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
                    r7Var.getIconView().setColorFilter(xrb.p1(0.6f, xrb.v0(xrb.G6, trbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 1, hl.M(17.0f)));
            }
        }
        lsb lsbVar = this.I;
        int childCount2 = lsbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (lsbVar.getChildAt(i3) instanceof q7) {
                ((q7) lsbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
