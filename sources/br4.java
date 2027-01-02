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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class br4 extends FrameLayout implements s84, xue {
    public Runnable H;
    public long I;
    public final ep J;
    public final ArrayList K;
    public final rve L;
    public ar4 M;
    public int N;
    public final wn0 a;
    public final wn0 b;
    public final t84 c;
    public final ave d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public zm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public br4(Context context, ave aveVar) {
        super(context);
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 380L, false);
        this.b = new wn0(1, this, q33Var, 380L, true);
        this.c = new t84(2, this, jp.a, 280L);
        this.I = -1L;
        this.J = new ep((int[]) null);
        this.K = new ArrayList();
        this.d = aveVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | jq7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(pm.M(48.0f), 0, pm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((md6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new u(this, (byte) 29));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new af3(this, (byte) 22));
        addView(imageView2, f2i.d(24, 24.0f, (md6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        rve rveVar = new rve((byte) 8, getContext(), this);
        this.L = rveVar;
        rveVar.setOrientation(0);
        rveVar.setVisibility(0);
        addView(rveVar, f2i.d(-2, 32.0f, (md6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            jq4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            jq4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.Hi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.I;
        wn0 wn0Var = this.a;
        if (j > 0 && z != wn0Var.f) {
            if (z) {
                j = 380;
            }
            wn0Var.d = j;
            t84 t84Var = wn0Var.h;
            if (t84Var != null) {
                t84Var.d = j;
            }
            q33 q33Var = z ? q33.h : q33.g;
            wn0Var.c = q33Var;
            if (t84Var != null) {
                t84Var.c = q33Var;
            }
        }
        wn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pm.M(6.0f) + ((int) this.c.f), pm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pm.M(48.0f);
        if (!md6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pm.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((ei4) arrayList.get(i)).h) {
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
        zm0 zm0Var = this.s;
        if (zm0Var != null) {
            zm0Var.setBounds(getPaddingLeft() - pm.M(4.0f), getPaddingTop() - pm.M(4.0f), pm.M(4.0f) + (getWidth() - getPaddingRight()), pm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ei4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new j7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) q33.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        rve rveVar = this.L;
        TransitionManager.beginDelayedTransition(rveVar, transitionSet);
        int i = 0;
        while (i < rveVar.getChildCount()) {
            if (!arrayList2.remove(((s7) rveVar.getChildAt(i)).getFilter())) {
                rveVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ei4 ei4Var = (ei4) arrayList2.get(i2);
            ei4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(ei4Var);
            s7Var.setOnClickListener(new sf3(this, s7Var, (byte) 14));
            boolean z = md6.a0;
            rveVar.addView(s7Var, f2i.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < rveVar.getChildCount()) {
            ((s7) rveVar.getChildAt(i3)).setExpanded(i3 == this.N);
            i3++;
        }
        rveVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(ei4 ei4Var) {
        mj3 mj3Var;
        if (ei4Var.h) {
            this.K.remove(ei4Var);
            int i = this.N;
            if (i < 0 || i > r0.size() - 1) {
                this.N = r0.size() - 1;
            }
            f();
            ar4 ar4Var = this.M;
            if (ar4Var == null || (mj3Var = ((lj3) ar4Var).a.G0) == null) {
                return;
            }
            mj3Var.R(false);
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
        zm0 zm0Var = this.s;
        boolean z2 = true;
        if (zm0Var == null || zm0Var.c == i2) {
            z = false;
        } else {
            zm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(ar4 ar4Var) {
        this.M = ar4Var;
    }

    public void setupBlurredBackground(zm0 zm0Var) {
        qm8.s(zm0Var, pm.M(20.0f), 4.0f);
        this.s = zm0Var;
    }

    @Override // xue
    public final void updateColors() {
        int q1;
        Drawable Z;
        ave aveVar = this.d;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        if (this.x) {
            Z = eve.b0(pm.M(20.0f), eve.u0(eve.X5, aveVar));
        } else {
            int M = pm.M(20.0f);
            if (this.y) {
                q1 = eve.u0(eve.X5, aveVar);
            } else {
                q1 = eve.q1(a ? 0.07f : 0.05f, eve.u0(eve.A6, aveVar));
            }
            Z = eve.Z(M, q1);
        }
        this.w = Z;
        int i = eve.A6;
        int q12 = eve.q1(0.6f, eve.u0(i, aveVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = eve.q1(0.6f, eve.u0(i, aveVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(eve.d0(eve.u0(eve.c6, aveVar), 1, pm.M(17.0f)));
        int q14 = eve.q1(0.5f, eve.u0(i, aveVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(eve.u0(i, aveVar));
        n7Var.setCursorColor(eve.u0(eve.Hi, aveVar));
        zm0 zm0Var = this.s;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(eve.q1(0.6f, eve.u0(eve.A6, aveVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(eve.d0(eve.u0(eve.c6, aveVar), 1, pm.M(17.0f)));
            }
        }
        rve rveVar = this.L;
        int childCount2 = rveVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (rveVar.getChildAt(i3) instanceof s7) {
                ((s7) rveVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
