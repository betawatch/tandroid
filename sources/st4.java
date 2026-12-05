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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class st4 extends FrameLayout implements sa4, evb {
    public Runnable E;
    public long F;
    public final co G;
    public final ArrayList H;
    public final zvb I;
    public rt4 J;
    public int K;
    public final dn0 a;
    public final dn0 b;
    public final ta4 c;
    public final hvb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final m7 r;
    public hm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public st4(Context context, hvb hvbVar) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new dn0(0, this, j63Var, 380L, false);
        this.b = new dn0(1, this, j63Var, 380L, true);
        this.c = new ta4(2, this, io.a, 280L);
        this.F = -1L;
        this.G = new co((int[]) null);
        this.H = new ArrayList();
        this.d = hvbVar;
        m7 m7Var = new m7((byte) 3, context, this);
        this.r = m7Var;
        m7Var.setTextSize(1, 15.0f);
        m7Var.setCursorWidth(1.5f);
        m7Var.setInputType(m7Var.getInputType() | rt7.F2);
        m7Var.setSingleLine(true);
        m7Var.setBackground(null);
        m7Var.setVerticalScrollBarEnabled(false);
        m7Var.setHorizontalScrollBarEnabled(false);
        m7Var.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        m7Var.setClipToPadding(true);
        m7Var.setImeOptions(268435459);
        m7Var.setGravity((ag6.a0 ? 5 : 3) | 16);
        m7Var.addTextChangedListener(new c7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            m7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(m7Var, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kj3(this, (byte) 20));
        addView(imageView2, j0f.d(24, 24.0f, (ag6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        zvb zvbVar = new zvb((byte) 7, getContext(), this);
        this.I = zvbVar;
        zvbVar.setOrientation(0);
        zvbVar.setVisibility(0);
        addView(zvbVar, j0f.d(-2, 32.0f, (ag6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            at4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            at4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public final void a(s7 s7Var) {
        this.h.addView(s7Var);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.Pi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        dn0 dn0Var = this.a;
        if (j > 0 && z != dn0Var.f) {
            if (z) {
                j = 380;
            }
            dn0Var.d = j;
            ta4 ta4Var = dn0Var.h;
            if (ta4Var != null) {
                ta4Var.d = j;
            }
            j63 j63Var = z ? j63.h : j63.g;
            dn0Var.c = j63Var;
            if (ta4Var != null) {
                ta4Var.c = j63Var;
            }
        }
        dn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(pl.M(6.0f) + ((int) this.c.f), pl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + pl.M(48.0f);
        if (!ag6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = pl.Q;
        m7 m7Var = this.r;
        rect.set(measuredWidth, 0, m7Var.getMeasuredWidth() - max, m7Var.getMeasuredHeight());
        m7Var.setClipBounds(rect);
        m7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((vk4) arrayList.get(i)).h) {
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
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.setBounds(getPaddingLeft() - pl.M(4.0f), getPaddingTop() - pl.M(4.0f), pl.M(4.0f) + (getWidth() - getPaddingRight()), pl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((vk4) arrayList.get(i)).h) {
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
        transitionSet.addTransition(new i7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) j63.g);
        transitionSet.addListener((Transition.TransitionListener) new j7(this, b));
        zvb zvbVar = this.I;
        TransitionManager.beginDelayedTransition(zvbVar, transitionSet);
        int i = 0;
        while (i < zvbVar.getChildCount()) {
            if (!arrayList2.remove(((r7) zvbVar.getChildAt(i)).getFilter())) {
                zvbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            vk4 vk4Var = (vk4) arrayList2.get(i2);
            vk4Var.getClass();
            r7 r7Var = new r7(getContext(), this.d);
            r7Var.r = true;
            r7Var.updateColors();
            r7Var.setData(vk4Var);
            r7Var.setOnClickListener(new ig3(this, r7Var, (byte) 15));
            boolean z = ag6.a0;
            zvbVar.addView(r7Var, j0f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < zvbVar.getChildCount()) {
            ((r7) zvbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        zvbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(vk4 vk4Var) {
        yk3 yk3Var;
        if (vk4Var.h) {
            this.H.remove(vk4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            rt4 rt4Var = this.J;
            if (rt4Var == null || (yk3Var = ((vk3) rt4Var).a.D0) == null) {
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
        hm0 hm0Var = this.s;
        boolean z2 = true;
        if (hm0Var == null || hm0Var.c == i2) {
            z = false;
        } else {
            hm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(rt4 rt4Var) {
        this.J = rt4Var;
    }

    public void setupBlurredBackground(hm0 hm0Var) {
        xq8.r(hm0Var, pl.M(20.0f), 4.0f);
        this.s = hm0Var;
    }

    @Override // evb
    public final void updateColors() {
        int p1;
        Drawable b0;
        hvb hvbVar = this.d;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        if (this.x) {
            b0 = lvb.d0(pl.M(20.0f), lvb.v0(lvb.d6, hvbVar));
        } else {
            int M = pl.M(20.0f);
            if (this.y) {
                p1 = lvb.v0(lvb.d6, hvbVar);
            } else {
                p1 = lvb.p1(b ? 0.07f : 0.05f, lvb.v0(lvb.G6, hvbVar));
            }
            b0 = lvb.b0(M, p1);
        }
        this.w = b0;
        int i = lvb.G6;
        int p12 = lvb.p1(0.6f, lvb.v0(i, hvbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = lvb.p1(0.6f, lvb.v0(i, hvbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, pl.M(17.0f)));
        int p14 = lvb.p1(0.5f, lvb.v0(i, hvbVar));
        m7 m7Var = this.r;
        m7Var.setHintTextColor(p14);
        m7Var.setTextColor(lvb.v0(i, hvbVar));
        m7Var.setCursorColor(lvb.v0(lvb.Pi, hvbVar));
        hm0 hm0Var = this.s;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof s7) {
                s7 s7Var = (s7) childAt;
                if (s7Var.getIconView() != null) {
                    s7Var.getIconView().setColorFilter(lvb.p1(0.6f, lvb.v0(lvb.G6, hvbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, pl.M(17.0f)));
            }
        }
        zvb zvbVar = this.I;
        int childCount2 = zvbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (zvbVar.getChildAt(i3) instanceof r7) {
                ((r7) zvbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
