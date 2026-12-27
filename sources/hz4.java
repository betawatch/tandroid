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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class hz4 extends FrameLayout implements zf4, ypd {
    public Runnable H;
    public long I;
    public final pp J;
    public final ArrayList K;
    public final tqd L;
    public gz4 M;
    public int N;
    public final bp0 a;
    public final bp0 b;
    public final ag4 c;
    public final bqd d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public eo0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public hz4(Context context, bqd bqdVar) {
        super(context);
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 380L, false);
        this.b = new bp0(1, this, c93Var, 380L, true);
        this.c = new ag4(2, this, up.a, 280L);
        this.I = -1L;
        this.J = new pp((int[]) null);
        this.K = new ArrayList();
        this.d = bqdVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | q28.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(an.M(48.0f), 0, an.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((oo6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new ok3(this, (byte) 22));
        addView(imageView2, hyg.d(24, 24.0f, (oo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        tqd tqdVar = new tqd((byte) 7, getContext(), this);
        this.L = tqdVar;
        tqdVar.setOrientation(0);
        tqdVar.setVisibility(0);
        addView(tqdVar, hyg.d(-2, 32.0f, (oo6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            py4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            py4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.Hi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.I;
        bp0 bp0Var = this.a;
        if (j > 0 && z != bp0Var.f) {
            if (z) {
                j = 380;
            }
            bp0Var.d = j;
            ag4 ag4Var = bp0Var.h;
            if (ag4Var != null) {
                ag4Var.d = j;
            }
            c93 c93Var = z ? c93.h : c93.g;
            bp0Var.c = c93Var;
            if (ag4Var != null) {
                ag4Var.c = c93Var;
            }
        }
        bp0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(an.M(6.0f) + ((int) this.c.f), an.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + an.M(48.0f);
        if (!oo6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = an.Q;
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
            if (((dq4) arrayList.get(i)).h) {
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
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.setBounds(getPaddingLeft() - an.M(4.0f), getPaddingTop() - an.M(4.0f), an.M(4.0f) + (getWidth() - getPaddingRight()), an.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((dq4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) c93.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        tqd tqdVar = this.L;
        TransitionManager.beginDelayedTransition(tqdVar, transitionSet);
        int i = 0;
        while (i < tqdVar.getChildCount()) {
            if (!arrayList2.remove(((s7) tqdVar.getChildAt(i)).getFilter())) {
                tqdVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            dq4 dq4Var = (dq4) arrayList2.get(i2);
            dq4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(dq4Var);
            s7Var.setOnClickListener(new pk3(this, s7Var, (byte) 15));
            boolean z = oo6.a0;
            tqdVar.addView(s7Var, hyg.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < tqdVar.getChildCount()) {
            ((s7) tqdVar.getChildAt(i3)).setExpanded(i3 == this.N);
            i3++;
        }
        tqdVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(dq4 dq4Var) {
        fp3 fp3Var;
        if (dq4Var.h) {
            this.K.remove(dq4Var);
            int i = this.N;
            if (i < 0 || i > r0.size() - 1) {
                this.N = r0.size() - 1;
            }
            f();
            gz4 gz4Var = this.M;
            if (gz4Var == null || (fp3Var = ((cp3) gz4Var).a.G0) == null) {
                return;
            }
            fp3Var.R(false);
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
        eo0 eo0Var = this.s;
        boolean z2 = true;
        if (eo0Var == null || eo0Var.c == i2) {
            z = false;
        } else {
            eo0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(gz4 gz4Var) {
        this.M = gz4Var;
    }

    public void setupBlurredBackground(eo0 eo0Var) {
        g09.s(eo0Var, an.M(20.0f), 4.0f);
        this.s = eo0Var;
    }

    @Override // ypd
    public final void updateColors() {
        int q1;
        Drawable Z;
        bqd bqdVar = this.d;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        if (this.x) {
            Z = fqd.b0(an.M(20.0f), fqd.u0(fqd.X5, bqdVar));
        } else {
            int M = an.M(20.0f);
            if (this.y) {
                q1 = fqd.u0(fqd.X5, bqdVar);
            } else {
                q1 = fqd.q1(a ? 0.07f : 0.05f, fqd.u0(fqd.A6, bqdVar));
            }
            Z = fqd.Z(M, q1);
        }
        this.w = Z;
        int i = fqd.A6;
        int q12 = fqd.q1(0.6f, fqd.u0(i, bqdVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(q12, mode);
        int q13 = fqd.q1(0.6f, fqd.u0(i, bqdVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(q13, mode);
        imageView.setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 1, an.M(17.0f)));
        int q14 = fqd.q1(0.5f, fqd.u0(i, bqdVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(q14);
        n7Var.setTextColor(fqd.u0(i, bqdVar));
        n7Var.setCursorColor(fqd.u0(fqd.Hi, bqdVar));
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(fqd.q1(0.6f, fqd.u0(fqd.A6, bqdVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 1, an.M(17.0f)));
            }
        }
        tqd tqdVar = this.L;
        int childCount2 = tqdVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (tqdVar.getChildAt(i3) instanceof s7) {
                ((s7) tqdVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
