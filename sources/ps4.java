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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class ps4 extends FrameLayout implements y94, xsb {
    public Runnable E;
    public long F;
    public final on G;
    public final ArrayList H;
    public final stb I;
    public os4 J;
    public int K;
    public final qm0 a;
    public final qm0 b;
    public final z94 c;
    public final atb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final l7 r;
    public ul0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public ps4(Context context, atb atbVar) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, false);
        this.b = new qm0(1, this, q53Var, 380L, true);
        this.c = new z94(2, this, tn.a, 280L);
        this.F = -1L;
        this.G = new on((int[]) null);
        this.H = new ArrayList();
        this.d = atbVar;
        l7 l7Var = new l7((byte) 3, context, this);
        this.r = l7Var;
        l7Var.setTextSize(1, 15.0f);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | or7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackground(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setPadding(gl.M(48.0f), 0, gl.M(48.0f), 0);
        l7Var.setClipToPadding(true);
        l7Var.setImeOptions(268435459);
        l7Var.setGravity((ue6.a0 ? 5 : 3) | 16);
        l7Var.addTextChangedListener(new b7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            l7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(l7Var, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new ri3(this, (byte) 20));
        addView(imageView2, vxe.d(24, 24.0f, (ue6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        stb stbVar = new stb((byte) 7, getContext(), this);
        this.I = stbVar;
        stbVar.setOrientation(0);
        stbVar.setVisibility(0);
        addView(stbVar, vxe.d(-2, 32.0f, (ue6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(r7 r7Var) {
        this.h.addView(r7Var);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.d6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.Pi));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        qm0 qm0Var = this.a;
        if (j > 0 && z != qm0Var.f) {
            if (z) {
                j = 380;
            }
            qm0Var.d = j;
            z94 z94Var = qm0Var.h;
            if (z94Var != null) {
                z94Var.d = j;
            }
            q53 q53Var = z ? q53.h : q53.g;
            qm0Var.c = q53Var;
            if (z94Var != null) {
                z94Var.c = q53Var;
            }
        }
        qm0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(gl.M(6.0f) + ((int) this.c.f), gl.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + gl.M(48.0f);
        if (!ue6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = gl.Q;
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
            if (((qj4) arrayList.get(i)).h) {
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
        ul0 ul0Var = this.s;
        if (ul0Var != null) {
            ul0Var.setBounds(getPaddingLeft() - gl.M(4.0f), getPaddingTop() - gl.M(4.0f), gl.M(4.0f) + (getWidth() - getPaddingRight()), gl.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((qj4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) q53.g);
        transitionSet.addListener((Transition.TransitionListener) new i7(this, b));
        stb stbVar = this.I;
        TransitionManager.beginDelayedTransition(stbVar, transitionSet);
        int i = 0;
        while (i < stbVar.getChildCount()) {
            if (!arrayList2.remove(((q7) stbVar.getChildAt(i)).getFilter())) {
                stbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            qj4 qj4Var = (qj4) arrayList2.get(i2);
            qj4Var.getClass();
            q7 q7Var = new q7(getContext(), this.d);
            q7Var.r = true;
            q7Var.updateColors();
            q7Var.setData(qj4Var);
            q7Var.setOnClickListener(new pf3(this, q7Var, (byte) 14));
            boolean z = ue6.a0;
            stbVar.addView(q7Var, vxe.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < stbVar.getChildCount()) {
            ((q7) stbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        stbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(qj4 qj4Var) {
        fk3 fk3Var;
        if (qj4Var.h) {
            this.H.remove(qj4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            os4 os4Var = this.J;
            if (os4Var == null || (fk3Var = ((ck3) os4Var).a.D0) == null) {
                return;
            }
            fk3Var.R(false);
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
        ul0 ul0Var = this.s;
        boolean z2 = true;
        if (ul0Var == null || ul0Var.c == i2) {
            z = false;
        } else {
            ul0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(os4 os4Var) {
        this.J = os4Var;
    }

    public void setupBlurredBackground(ul0 ul0Var) {
        zo8.r(ul0Var, gl.M(20.0f), 4.0f);
        this.s = ul0Var;
    }

    @Override // xsb
    public final void updateColors() {
        int p1;
        Drawable b0;
        atb atbVar = this.d;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        if (this.x) {
            b0 = etb.d0(gl.M(20.0f), etb.v0(etb.d6, atbVar));
        } else {
            int M = gl.M(20.0f);
            if (this.y) {
                p1 = etb.v0(etb.d6, atbVar);
            } else {
                p1 = etb.p1(b ? 0.07f : 0.05f, etb.v0(etb.G6, atbVar));
            }
            b0 = etb.b0(M, p1);
        }
        this.w = b0;
        int i = etb.G6;
        int p12 = etb.p1(0.6f, etb.v0(i, atbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(p12, mode);
        int p13 = etb.p1(0.6f, etb.v0(i, atbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(p13, mode);
        imageView.setBackground(etb.f0(etb.v0(etb.i6, atbVar), 1, gl.M(17.0f)));
        int p14 = etb.p1(0.5f, etb.v0(i, atbVar));
        l7 l7Var = this.r;
        l7Var.setHintTextColor(p14);
        l7Var.setTextColor(etb.v0(i, atbVar));
        l7Var.setCursorColor(etb.v0(etb.Pi, atbVar));
        ul0 ul0Var = this.s;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.getIconView() != null) {
                    r7Var.getIconView().setColorFilter(etb.p1(0.6f, etb.v0(etb.G6, atbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(etb.f0(etb.v0(etb.i6, atbVar), 1, gl.M(17.0f)));
            }
        }
        stb stbVar = this.I;
        int childCount2 = stbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (stbVar.getChildAt(i3) instanceof q7) {
                ((q7) stbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            xr4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            xr4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
