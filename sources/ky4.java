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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ky4 extends FrameLayout implements df4, c6c {
    public Runnable H;
    public long I;
    public final ro J;
    public final ArrayList K;
    public final y6c L;
    public jy4 M;
    public int N;
    public final fo0 a;
    public final fo0 b;
    public final ef4 c;
    public final f6c d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public hn0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public ky4(Context context, f6c f6cVar) {
        super(context);
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, false);
        this.b = new fo0(1, this, i83Var, 380L, true);
        this.c = new ef4(2, this, wo.a, 280L);
        this.I = -1L;
        this.J = new ro((int[]) null);
        this.K = new ArrayList();
        this.d = f6cVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | v18.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(cm.M(48.0f), 0, cm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((on6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kk3(this, (byte) 21));
        addView(imageView2, zdf.d(24, 24.0f, (on6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        y6c y6cVar = new y6c((byte) 7, getContext(), this);
        this.L = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setVisibility(0);
        addView(y6cVar, zdf.d(-2, 32.0f, (on6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            sx4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            sx4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.Hi));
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
            ef4 ef4Var = fo0Var.h;
            if (ef4Var != null) {
                ef4Var.d = j;
            }
            i83 i83Var = z ? i83.h : i83.g;
            fo0Var.c = i83Var;
            if (ef4Var != null) {
                ef4Var.c = i83Var;
            }
        }
        fo0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(cm.M(6.0f) + ((int) this.c.f), cm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + cm.M(48.0f);
        if (!on6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = cm.Q;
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
            if (((hp4) arrayList.get(i)).h) {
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
        hn0 hn0Var = this.s;
        if (hn0Var != null) {
            hn0Var.setBounds(getPaddingLeft() - cm.M(4.0f), getPaddingTop() - cm.M(4.0f), cm.M(4.0f) + (getWidth() - getPaddingRight()), cm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.K;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((hp4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) i83.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        y6c y6cVar = this.L;
        TransitionManager.beginDelayedTransition(y6cVar, transitionSet);
        int i = 0;
        while (i < y6cVar.getChildCount()) {
            if (!arrayList2.remove(((s7) y6cVar.getChildAt(i)).getFilter())) {
                y6cVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            hp4 hp4Var = (hp4) arrayList2.get(i2);
            hp4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(hp4Var);
            s7Var.setOnClickListener(new tj3(this, s7Var, (byte) 15));
            boolean z = on6.a0;
            y6cVar.addView(s7Var, zdf.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < y6cVar.getChildCount()) {
            ((s7) y6cVar.getChildAt(i3)).setExpanded(i3 == this.N);
            i3++;
        }
        y6cVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(hp4 hp4Var) {
        io3 io3Var;
        if (hp4Var.h) {
            this.K.remove(hp4Var);
            int i = this.N;
            if (i < 0 || i > r0.size() - 1) {
                this.N = r0.size() - 1;
            }
            f();
            jy4 jy4Var = this.M;
            if (jy4Var == null || (io3Var = ((fo3) jy4Var).a.G0) == null) {
                return;
            }
            io3Var.R(false);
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
        hn0 hn0Var = this.s;
        boolean z2 = true;
        if (hn0Var == null || hn0Var.c == i2) {
            z = false;
        } else {
            hn0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(jy4 jy4Var) {
        this.M = jy4Var;
    }

    public void setupBlurredBackground(hn0 hn0Var) {
        wz8.s(hn0Var, cm.M(20.0f), 4.0f);
        this.s = hn0Var;
    }

    @Override // c6c
    public final void updateColors() {
        int p1;
        Drawable Y;
        f6c f6cVar = this.d;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        if (this.x) {
            Y = j6c.a0(cm.M(20.0f), j6c.u0(j6c.X5, f6cVar));
        } else {
            int M = cm.M(20.0f);
            if (this.y) {
                p1 = j6c.u0(j6c.X5, f6cVar);
            } else {
                p1 = j6c.p1(a ? 0.07f : 0.05f, j6c.u0(j6c.A6, f6cVar));
            }
            Y = j6c.Y(M, p1);
        }
        this.w = Y;
        int i = j6c.A6;
        int p12 = j6c.p1(0.6f, j6c.u0(i, f6cVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = j6c.p1(0.6f, j6c.u0(i, f6cVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, cm.M(17.0f)));
        int p14 = j6c.p1(0.5f, j6c.u0(i, f6cVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(p14);
        n7Var.setTextColor(j6c.u0(i, f6cVar));
        n7Var.setCursorColor(j6c.u0(j6c.Hi, f6cVar));
        hn0 hn0Var = this.s;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(j6c.p1(0.6f, j6c.u0(j6c.A6, f6cVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, cm.M(17.0f)));
            }
        }
        y6c y6cVar = this.L;
        int childCount2 = y6cVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (y6cVar.getChildAt(i3) instanceof s7) {
                ((s7) y6cVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
