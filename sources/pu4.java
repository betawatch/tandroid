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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class pu4 extends FrameLayout implements qb4, zxb {
    public Runnable E;
    public long F;
    public final qo G;
    public final ArrayList H;
    public final uyb I;
    public ou4 J;
    public int K;
    public final on0 a;
    public final on0 b;
    public final rb4 c;
    public final cyb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public rm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public pu4(Context context, cyb cybVar) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, true);
        this.c = new rb4(2, this, vo.a, 280L);
        this.F = -1L;
        this.G = new qo((int[]) null);
        this.H = new ArrayList();
        this.d = cybVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | uv7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((ki6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, l3f.d(-1, -1.0f, uv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, l3f.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new vh3(this, (byte) 21));
        addView(imageView2, l3f.d(24, 24.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        uyb uybVar = new uyb((byte) 7, getContext(), this);
        this.I = uybVar;
        uybVar.setOrientation(0);
        uybVar.setVisibility(0);
        addView(uybVar, l3f.d(-2, 32.0f, (ki6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.Hi));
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
            rb4 rb4Var = on0Var.h;
            if (rb4Var != null) {
                rb4Var.d = j;
            }
            f73 f73Var = z ? f73.h : f73.g;
            on0Var.c = f73Var;
            if (rb4Var != null) {
                rb4Var.c = f73Var;
            }
        }
        on0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(bm.M(6.0f) + ((int) this.c.f), bm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + bm.M(48.0f);
        if (!ki6.a0) {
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
            if (((ql4) arrayList.get(i)).h) {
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
                if (((ql4) arrayList.get(i)).h) {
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
        uyb uybVar = this.I;
        TransitionManager.beginDelayedTransition(uybVar, transitionSet);
        int i = 0;
        while (i < uybVar.getChildCount()) {
            if (!arrayList2.remove(((s7) uybVar.getChildAt(i)).getFilter())) {
                uybVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ql4 ql4Var = (ql4) arrayList2.get(i2);
            ql4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(ql4Var);
            s7Var.setOnClickListener(new eh3(this, s7Var, (byte) 15));
            boolean z = ki6.a0;
            uybVar.addView(s7Var, l3f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < uybVar.getChildCount()) {
            ((s7) uybVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        uybVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(ql4 ql4Var) {
        vl3 vl3Var;
        if (ql4Var.h) {
            this.H.remove(ql4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            ou4 ou4Var = this.J;
            if (ou4Var == null || (vl3Var = ((sl3) ou4Var).a.D0) == null) {
                return;
            }
            vl3Var.R(false);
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

    public void setSearchFiltersListener(ou4 ou4Var) {
        this.J = ou4Var;
    }

    public void setupBlurredBackground(rm0 rm0Var) {
        ft8.s(rm0Var, bm.M(20.0f), 4.0f);
        this.s = rm0Var;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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

    @Override // zxb
    public final void updateColors() {
        int p1;
        Drawable Y;
        cyb cybVar = this.d;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        if (this.x) {
            Y = gyb.a0(bm.M(20.0f), gyb.u0(gyb.X5, cybVar));
        } else {
            int M = bm.M(20.0f);
            if (this.y) {
                p1 = gyb.u0(gyb.X5, cybVar);
            } else {
                p1 = gyb.p1(a ? 0.07f : 0.05f, gyb.u0(gyb.A6, cybVar));
            }
            Y = gyb.Y(M, p1);
        }
        this.w = Y;
        int i = gyb.A6;
        int p12 = gyb.p1(0.6f, gyb.u0(i, cybVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = gyb.p1(0.6f, gyb.u0(i, cybVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, bm.M(17.0f)));
        int p14 = gyb.p1(0.5f, gyb.u0(i, cybVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(p14);
        n7Var.setTextColor(gyb.u0(i, cybVar));
        n7Var.setCursorColor(gyb.u0(gyb.Hi, cybVar));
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
                    t7Var.getIconView().setColorFilter(gyb.p1(0.6f, gyb.u0(gyb.A6, cybVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, bm.M(17.0f)));
            }
        }
        uyb uybVar = this.I;
        int childCount2 = uybVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (uybVar.getChildAt(i3) instanceof s7) {
                ((s7) uybVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
