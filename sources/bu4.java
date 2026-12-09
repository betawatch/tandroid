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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class bu4 extends FrameLayout implements ab4, fwb {
    public Runnable E;
    public long F;
    public final po G;
    public final ArrayList H;
    public final bxb I;
    public au4 J;
    public int K;
    public final nn0 a;
    public final nn0 b;
    public final bb4 c;
    public final iwb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public qm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public bu4(Context context, iwb iwbVar) {
        super(context);
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, false);
        this.b = new nn0(1, this, t63Var, 380L, true);
        this.c = new bb4(2, this, uo.a, 280L);
        this.F = -1L;
        this.G = new po((int[]) null);
        this.H = new ArrayList();
        this.d = iwbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | dv7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((kh6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.d(-2, -1.0f, (kh6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new kh3(this, (byte) 21));
        addView(imageView2, k1f.d(24, 24.0f, (kh6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        bxb bxbVar = new bxb((byte) 7, getContext(), this);
        this.I = bxbVar;
        bxbVar.setOrientation(0);
        bxbVar.setVisibility(0);
        addView(bxbVar, k1f.d(-2, 32.0f, (kh6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.Ni));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        nn0 nn0Var = this.a;
        if (j > 0 && z != nn0Var.f) {
            if (z) {
                j = 380;
            }
            nn0Var.d = j;
            bb4 bb4Var = nn0Var.h;
            if (bb4Var != null) {
                bb4Var.d = j;
            }
            t63 t63Var = z ? t63.h : t63.g;
            nn0Var.c = t63Var;
            if (bb4Var != null) {
                bb4Var.c = t63Var;
            }
        }
        nn0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(bm.M(6.0f) + ((int) this.c.f), bm.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + bm.M(48.0f);
        if (!kh6.a0) {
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
            if (((bl4) arrayList.get(i)).h) {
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
                if (((bl4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) t63.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        bxb bxbVar = this.I;
        TransitionManager.beginDelayedTransition(bxbVar, transitionSet);
        int i = 0;
        while (i < bxbVar.getChildCount()) {
            if (!arrayList2.remove(((s7) bxbVar.getChildAt(i)).getFilter())) {
                bxbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            bl4 bl4Var = (bl4) arrayList2.get(i2);
            bl4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(bl4Var);
            s7Var.setOnClickListener(new tg3(this, s7Var, (byte) 15));
            boolean z = kh6.a0;
            bxbVar.addView(s7Var, k1f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < bxbVar.getChildCount()) {
            ((s7) bxbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        bxbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(bl4 bl4Var) {
        il3 il3Var;
        if (bl4Var.h) {
            this.H.remove(bl4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            au4 au4Var = this.J;
            if (au4Var == null || (il3Var = ((fl3) au4Var).a.D0) == null) {
                return;
            }
            il3Var.R(false);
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

    public void setSearchFiltersListener(au4 au4Var) {
        this.J = au4Var;
    }

    public void setupBlurredBackground(qm0 qm0Var) {
        js8.r(qm0Var, bm.M(20.0f), 4.0f);
        this.s = qm0Var;
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            it4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            it4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override // fwb
    public final void updateColors() {
        int r1;
        Drawable b0;
        iwb iwbVar = this.d;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        if (this.x) {
            b0 = nwb.d0(bm.M(20.0f), nwb.w0(nwb.d6, iwbVar));
        } else {
            int M = bm.M(20.0f);
            if (this.y) {
                r1 = nwb.w0(nwb.d6, iwbVar);
            } else {
                r1 = nwb.r1(b ? 0.07f : 0.05f, nwb.w0(nwb.G6, iwbVar));
            }
            b0 = nwb.b0(M, r1);
        }
        this.w = b0;
        int i = nwb.G6;
        int r12 = nwb.r1(0.6f, nwb.w0(i, iwbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(r12, mode);
        int r13 = nwb.r1(0.6f, nwb.w0(i, iwbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(r13, mode);
        imageView.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, bm.M(17.0f)));
        int r14 = nwb.r1(0.5f, nwb.w0(i, iwbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(r14);
        n7Var.setTextColor(nwb.w0(i, iwbVar));
        n7Var.setCursorColor(nwb.w0(nwb.Ni, iwbVar));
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
                    t7Var.getIconView().setColorFilter(nwb.r1(0.6f, nwb.w0(nwb.G6, iwbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, bm.M(17.0f)));
            }
        }
        bxb bxbVar = this.I;
        int childCount2 = bxbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (bxbVar.getChildAt(i3) instanceof s7) {
                ((s7) bxbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
