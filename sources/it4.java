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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class it4 extends FrameLayout implements sa4, otb {
    public Runnable E;
    public long F;
    public final bo G;
    public final ArrayList H;
    public final kub I;
    public ht4 J;
    public int K;
    public final cn0 a;
    public final cn0 b;
    public final ta4 c;
    public final rtb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public gm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public it4(Context context, rtb rtbVar) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, false);
        this.b = new cn0(1, this, j63Var, 380L, true);
        this.c = new ta4(2, this, ho.a, 280L);
        this.F = -1L;
        this.G = new bo((int[]) null);
        this.H = new ArrayList();
        this.d = rtbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | ds7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(ol.M(48.0f), 0, ol.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((of6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, sye.d(-1, -1.0f, ds7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kj3(this, (byte) 20));
        addView(imageView2, sye.d(24, 24.0f, (of6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        kub kubVar = new kub((byte) 7, getContext(), this);
        this.I = kubVar;
        kubVar.setOrientation(0);
        kubVar.setVisibility(0);
        addView(kubVar, sye.d(-2, 32.0f, (of6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            qs4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            qs4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.Pi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        cn0 cn0Var = this.a;
        if (j > 0 && z != cn0Var.f) {
            if (z) {
                j = 380;
            }
            cn0Var.d = j;
            ta4 ta4Var = cn0Var.h;
            if (ta4Var != null) {
                ta4Var.d = j;
            }
            j63 j63Var = z ? j63.h : j63.g;
            cn0Var.c = j63Var;
            if (ta4Var != null) {
                ta4Var.c = j63Var;
            }
        }
        cn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(ol.M(6.0f) + ((int) this.c.f), ol.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + ol.M(48.0f);
        if (!of6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = ol.Q;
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
            if (((jk4) arrayList.get(i)).h) {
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
        gm0 gm0Var = this.s;
        if (gm0Var != null) {
            gm0Var.setBounds(getPaddingLeft() - ol.M(4.0f), getPaddingTop() - ol.M(4.0f), ol.M(4.0f) + (getWidth() - getPaddingRight()), ol.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((jk4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) j63.g);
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
            jk4 jk4Var = (jk4) arrayList2.get(i2);
            jk4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(jk4Var);
            q7Var.setOnClickListener(new ig3(this, q7Var, (byte) 14));
            boolean z = of6.a0;
            kubVar.addView(q7Var, sye.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < kubVar.getChildCount()) {
            ((q7) kubVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        kubVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(jk4 jk4Var) {
        yk3 yk3Var;
        if (jk4Var.h) {
            this.H.remove(jk4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            ht4 ht4Var = this.J;
            if (ht4Var == null || (yk3Var = ((vk3) ht4Var).a.D0) == null) {
                return;
            }
            yk3Var.Q(false);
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
        gm0 gm0Var = this.s;
        boolean z2 = true;
        if (gm0Var == null || gm0Var.c == i2) {
            z = false;
        } else {
            gm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(ht4 ht4Var) {
        this.J = ht4Var;
    }

    public void setupBlurredBackground(gm0 gm0Var) {
        np8.r(gm0Var, ol.M(20.0f), 4.0f);
        this.s = gm0Var;
    }

    @Override // otb
    public final void updateColors() {
        int p1;
        Drawable b0;
        rtb rtbVar = this.d;
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        if (this.x) {
            b0 = wtb.d0(ol.M(20.0f), wtb.v0(wtb.d6, rtbVar));
        } else {
            int M = ol.M(20.0f);
            if (this.y) {
                p1 = wtb.v0(wtb.d6, rtbVar);
            } else {
                p1 = wtb.p1(b ? 0.07f : 0.05f, wtb.v0(wtb.G6, rtbVar));
            }
            b0 = wtb.b0(M, p1);
        }
        this.w = b0;
        int i = wtb.G6;
        int p12 = wtb.p1(0.6f, wtb.v0(i, rtbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = wtb.p1(0.6f, wtb.v0(i, rtbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, rtbVar), 1, ol.M(17.0f)));
        int p14 = wtb.p1(0.5f, wtb.v0(i, rtbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(wtb.v0(i, rtbVar));
        l7Var.setCursorColor(wtb.v0(wtb.Pi, rtbVar));
        gm0 gm0Var = this.s;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(wtb.p1(0.6f, wtb.v0(wtb.G6, rtbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(wtb.f0(wtb.v0(wtb.i6, rtbVar), 1, ol.M(17.0f)));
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

    @Override // sa4
    public final void G(float f, int i) {
    }
}
