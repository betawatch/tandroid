// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class nc4 extends FrameLayout implements tue {
    public int H;
    public final wue a;
    public int b;
    public final mq7 c;
    public final FrameLayout d;
    public final ni2 e;
    public final uh7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public nc4(Context context, mq7 mq7Var, wue wueVar, uh7 uh7Var) {
        super(context);
        int i;
        this.H = -1;
        this.c = mq7Var;
        this.f = uh7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(mq7Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = pm.M(20.0f);
        int i2 = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        frameLayout.setElevation(pm.M(4.0f));
        addView(frameLayout, g2i.e(40, 40, 49));
        ni2 ni2Var = new ni2(context);
        this.e = ni2Var;
        float f = ni2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        li2 li2Var = ni2Var.a;
        li2Var.h = f2;
        li2Var.b.setStrokeWidth(f2);
        li2Var.q = 7.5f * f;
        li2Var.a(0);
        li2Var.r = (int) (10.0f * f);
        li2Var.s = (int) (5.0f * f);
        ni2Var.invalidateSelf();
        float M3 = pm.M(2.25f);
        li2Var.h = M3;
        li2Var.b.setStrokeWidth(M3);
        ni2Var.invalidateSelf();
        this.a = wueVar;
        int u0 = ave.u0(ave.xi, wueVar);
        this.b = u0;
        li2Var.i = new int[]{u0};
        li2Var.a(0);
        li2Var.a(0);
        ni2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ni2Var);
        frameLayout.addView(imageView, g2i.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = rf6.M0(2131745871, null);
        sv3 sv3Var = new sv3((gq7) this, uh7Var, (byte) 3);
        ArrayList f3 = fqf.f(mq7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = fqf.d;
                    if (i5 >= 32 || i4 != -1) {
                        break;
                    }
                    int i6 = iArr[i5];
                    boolean z = true;
                    for (int i7 = 0; i7 < f3.size(); i7++) {
                        z &= ((u4) f3.get(i7)).a() != i6;
                    }
                    if (z) {
                        i4 = i6;
                    }
                    i5++;
                }
                i = i4;
            } else {
                if (TextUtils.equals(M0, ((AccessibilityNodeInfo.AccessibilityAction) ((u4) f3.get(i3)).a).getLabel())) {
                    i = ((u4) f3.get(i3)).a();
                    break;
                }
                i3++;
            }
        }
        if (i != -1) {
            u4 u4Var = new u4(null, i, M0, sv3Var, null);
            View.AccessibilityDelegate e = fqf.e(mq7Var);
            t4 t4Var = e != null ? e instanceof s4 ? ((s4) e).a : new t4(e) : null;
            fqf.l(mq7Var, t4Var == null ? new t4() : t4Var);
            int a = u4Var.a();
            ArrayList f4 = fqf.f(mq7Var);
            int i8 = 0;
            while (true) {
                if (i8 >= f4.size()) {
                    break;
                }
                if (((u4) f4.get(i8)).a() == a) {
                    f4.remove(i8);
                    break;
                }
                i8++;
            }
            fqf.f(mq7Var).add(u4Var);
            fqf.h(0, mq7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.H = -1;
        getParent().requestDisallowInterceptTouchEvent(false);
        if (!z) {
            setRefreshing(false);
        } else {
            setRefreshing(true);
            this.f.run();
        }
    }

    public final void b() {
        FrameLayout frameLayout = this.d;
        frameLayout.setVisibility(4);
        frameLayout.setTranslationY(-pm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ni2 ni2Var = this.e;
            if (ni2Var.d.isRunning()) {
                return;
            }
            ni2Var.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.e.stop();
        this.d.animate().cancel();
        this.c.animate().cancel();
        this.w = false;
        this.x = false;
        this.H = -1;
        if (!this.y) {
            b();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r0 != 3) goto L35;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        mq7 mq7Var = this.c;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.H);
                    if (this.w && findPointerIndex >= 0) {
                        float x = motionEvent.getX(findPointerIndex) - this.n;
                        float y = motionEvent.getY(findPointerIndex) - this.r;
                        float abs = Math.abs(x);
                        float f = this.h;
                        if ((abs > f && Math.abs(x) > Math.abs(y)) || y < (-r6)) {
                            this.w = false;
                        } else if (y > f && y > Math.abs(x) && !mq7Var.canScrollVertically(-1)) {
                            this.x = true;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    }
                }
            }
            this.w = false;
            this.H = -1;
        } else {
            this.H = motionEvent.getPointerId(0);
            this.n = motionEvent.getX();
            this.r = motionEvent.getY();
            this.w = (this.y || mq7Var.canScrollVertically(-1)) ? false : true;
            this.x = false;
        }
        return this.x;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.H);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            a(this.s >= ((float) pm.M(72.0f)));
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3 && actionMasked != 5 && actionMasked != 6) {
                return true;
            }
            a(false);
            return true;
        }
        if (findPointerIndex < 0) {
            a(false);
            return true;
        }
        this.s = Math.min(pm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / pm.M(48.0f)));
        frameLayout.setTranslationY((this.s - pm.M(40.0f)) / 2.0f);
        mq7 mq7Var = this.c;
        mq7Var.animate().cancel();
        mq7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / pm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        ni2 ni2Var = this.e;
        li2 li2Var = ni2Var.a;
        li2 li2Var2 = ni2Var.a;
        if (!li2Var.n) {
            li2Var.n = true;
        }
        ni2Var.invalidateSelf();
        if (max != li2Var2.p) {
            li2Var2.p = max;
        }
        ni2Var.invalidateSelf();
        li2Var2.e = 0.0f;
        li2Var2.f = 0.8f * max;
        ni2Var.invalidateSelf();
        li2Var2.g = vp1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - pm.M(72.0f)) / pm.M(80.0f));
        ni2Var.invalidateSelf();
        return true;
    }

    public void setIndicatorTop(int i) {
        FrameLayout frameLayout = this.d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.topMargin == i) {
            return;
        }
        layoutParams.topMargin = i;
        frameLayout.requestLayout();
    }

    public void setRefreshing(boolean z) {
        boolean z2 = this.y;
        this.y = z;
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        mq7 mq7Var = this.c;
        mq7Var.animate().cancel();
        if (!z) {
            mq7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-pm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new xx3((Object) this, (byte) 18)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(pm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        mq7Var.animate().translationY(pm.M(72.0f)).setDuration(180L).start();
    }

    @Override // tue
    public final void updateColors() {
        ni2 ni2Var = this.e;
        if (ni2Var != null) {
            try {
                int u0 = ave.u0(ave.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    li2 li2Var = ni2Var.a;
                    li2Var.i = iArr;
                    li2Var.a(0);
                    li2Var.a(0);
                    ni2Var.invalidateSelf();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
