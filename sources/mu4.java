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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class mu4 extends FrameLayout implements nb4, oxb {
    public Runnable E;
    public long F;
    public final qo G;
    public final ArrayList H;
    public final jyb I;
    public lu4 J;
    public int K;
    public final on0 a;
    public final on0 b;
    public final ob4 c;
    public final rxb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public rm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public mu4(Context context, rxb rxbVar) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, true);
        this.c = new ob4(2, this, vo.a, 280L);
        this.F = -1L;
        this.G = new qo((int[]) null);
        this.H = new ArrayList();
        this.d = rxbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | ov7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((fi6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, x2f.d(24, 24.0f, (fi6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, x2f.d(-2, -1.0f, (fi6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new vh3(this, (byte) 21));
        addView(imageView2, x2f.d(24, 24.0f, (fi6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        jyb jybVar = new jyb((byte) 7, getContext(), this);
        this.I = jybVar;
        jybVar.setOrientation(0);
        jybVar.setVisibility(0);
        addView(jybVar, x2f.d(-2, 32.0f, (fi6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.X5));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.Hi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        on0 on0Var = this.a;
        if (j > 0 && z != on0Var.f) {
            if (z) {
                j = 380;
            }
            on0Var.d = j;
            ob4 ob4Var = on0Var.h;
            if (ob4Var != null) {
                ob4Var.d = j;
            }
            f73 f73Var = z ? f73.h : f73.g;
            on0Var.c = f73Var;
            if (ob4Var != null) {
                ob4Var.c = f73Var;
            }
        }
        on0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(bm.M(6.0f) + ((int) this.c.f), bm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + bm.M(48.0f);
        if (!fi6.a0) {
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
            if (((nl4) arrayList.get(i)).h) {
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
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.setBounds(getPaddingLeft() - bm.M(4.0f), getPaddingTop() - bm.M(4.0f), bm.M(4.0f) + (getWidth() - getPaddingRight()), bm.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((nl4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) f73.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        jyb jybVar = this.I;
        TransitionManager.beginDelayedTransition(jybVar, transitionSet);
        int i = 0;
        while (i < jybVar.getChildCount()) {
            if (!arrayList2.remove(((s7) jybVar.getChildAt(i)).getFilter())) {
                jybVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            nl4 nl4Var = (nl4) arrayList2.get(i2);
            nl4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(nl4Var);
            s7Var.setOnClickListener(new eh3(this, s7Var, (byte) 15));
            boolean z = fi6.a0;
            jybVar.addView(s7Var, x2f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < jybVar.getChildCount()) {
            ((s7) jybVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        jybVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(nl4 nl4Var) {
        ul3 ul3Var;
        if (nl4Var.h) {
            this.H.remove(nl4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            lu4 lu4Var = this.J;
            if (lu4Var == null || (ul3Var = ((rl3) lu4Var).a.D0) == null) {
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
        rm0 rm0Var = this.s;
        boolean z2 = true;
        if (rm0Var == null || rm0Var.c == i2) {
            z = false;
        } else {
            rm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(lu4 lu4Var) {
        this.J = lu4Var;
    }

    public void setupBlurredBackground(rm0 rm0Var) {
        zs8.s(rm0Var, bm.M(20.0f), 4.0f);
        this.s = rm0Var;
    }

    @Override // oxb
    public final void updateColors() {
        int p1;
        Drawable Y;
        rxb rxbVar = this.d;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        if (this.x) {
            Y = vxb.a0(bm.M(20.0f), vxb.u0(vxb.X5, rxbVar));
        } else {
            int M = bm.M(20.0f);
            if (this.y) {
                p1 = vxb.u0(vxb.X5, rxbVar);
            } else {
                p1 = vxb.p1(a ? 0.07f : 0.05f, vxb.u0(vxb.A6, rxbVar));
            }
            Y = vxb.Y(M, p1);
        }
        this.w = Y;
        int i = vxb.A6;
        int p12 = vxb.p1(0.6f, vxb.u0(i, rxbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = vxb.p1(0.6f, vxb.u0(i, rxbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, bm.M(17.0f)));
        int p14 = vxb.p1(0.5f, vxb.u0(i, rxbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(p14);
        n7Var.setTextColor(vxb.u0(i, rxbVar));
        n7Var.setCursorColor(vxb.u0(vxb.Hi, rxbVar));
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(vxb.p1(0.6f, vxb.u0(vxb.A6, rxbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, bm.M(17.0f)));
            }
        }
        jyb jybVar = this.I;
        int childCount2 = jybVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (jybVar.getChildAt(i3) instanceof s7) {
                ((s7) jybVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            tt4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            tt4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
