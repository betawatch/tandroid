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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class gi4 extends FrameLayout implements hrd {
    public int H;
    public final krd a;
    public int b;
    public final t08 c;
    public final FrameLayout d;
    public final mm2 e;
    public final xr7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public gi4(Context context, t08 t08Var, krd krdVar, xr7 xr7Var) {
        super(context);
        int i;
        this.H = -1;
        this.c = t08Var;
        this.f = xr7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(t08Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = an.M(20.0f);
        int i2 = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar);
        frameLayout.setElevation(an.M(4.0f));
        addView(frameLayout, tzg.e(40, 40, 49));
        mm2 mm2Var = new mm2(context);
        this.e = mm2Var;
        float f = mm2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        km2 km2Var = mm2Var.a;
        km2Var.h = f2;
        km2Var.b.setStrokeWidth(f2);
        km2Var.q = 7.5f * f;
        km2Var.a(0);
        km2Var.r = (int) (10.0f * f);
        km2Var.s = (int) (5.0f * f);
        mm2Var.invalidateSelf();
        float M3 = an.M(2.25f);
        km2Var.h = M3;
        km2Var.b.setStrokeWidth(M3);
        mm2Var.invalidateSelf();
        this.a = krdVar;
        int u0 = ord.u0(ord.xi, krdVar);
        this.b = u0;
        km2Var.i = new int[]{u0};
        km2Var.a(0);
        km2Var.a(0);
        mm2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(mm2Var);
        frameLayout.addView(imageView, tzg.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = qo6.M0(2131745904, null);
        j04 j04Var = new j04((n08) this, xr7Var, (byte) 3);
        ArrayList f3 = sne.f(t08Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = sne.d;
                    if (i5 >= 32 || i4 != -1) {
                        break;
                    }
                    int i6 = iArr[i5];
                    boolean z = true;
                    for (int i7 = 0; i7 < f3.size(); i7++) {
                        z &= ((s4) f3.get(i7)).a() != i6;
                    }
                    if (z) {
                        i4 = i6;
                    }
                    i5++;
                }
                i = i4;
            } else {
                if (TextUtils.equals(M0, ((AccessibilityNodeInfo.AccessibilityAction) ((s4) f3.get(i3)).a).getLabel())) {
                    i = ((s4) f3.get(i3)).a();
                    break;
                }
                i3++;
            }
        }
        if (i != -1) {
            s4 s4Var = new s4(null, i, M0, j04Var, null);
            View.AccessibilityDelegate e = sne.e(t08Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            sne.l(t08Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = sne.f(t08Var);
            int i8 = 0;
            while (true) {
                if (i8 >= f4.size()) {
                    break;
                }
                if (((s4) f4.get(i8)).a() == a) {
                    f4.remove(i8);
                    break;
                }
                i8++;
            }
            sne.f(t08Var).add(s4Var);
            sne.h(0, t08Var);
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
        frameLayout.setTranslationY(-an.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            mm2 mm2Var = this.e;
            if (mm2Var.d.isRunning()) {
                return;
            }
            mm2Var.start();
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
        t08 t08Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !t08Var.canScrollVertically(-1)) {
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
            this.w = (this.y || t08Var.canScrollVertically(-1)) ? false : true;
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
            a(this.s >= ((float) an.M(72.0f)));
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
        this.s = Math.min(an.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / an.M(48.0f)));
        frameLayout.setTranslationY((this.s - an.M(40.0f)) / 2.0f);
        t08 t08Var = this.c;
        t08Var.animate().cancel();
        t08Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / an.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        mm2 mm2Var = this.e;
        km2 km2Var = mm2Var.a;
        km2 km2Var2 = mm2Var.a;
        if (!km2Var.n) {
            km2Var.n = true;
        }
        mm2Var.invalidateSelf();
        if (max != km2Var2.p) {
            km2Var2.p = max;
        }
        mm2Var.invalidateSelf();
        km2Var2.e = 0.0f;
        km2Var2.f = 0.8f * max;
        mm2Var.invalidateSelf();
        km2Var2.g = xr1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - an.M(72.0f)) / an.M(80.0f));
        mm2Var.invalidateSelf();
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
        t08 t08Var = this.c;
        t08Var.animate().cancel();
        if (!z) {
            t08Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-an.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new g24((Object) this, (byte) 19)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(an.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        t08Var.animate().translationY(an.M(72.0f)).setDuration(180L).start();
    }

    @Override // hrd
    public final void updateColors() {
        mm2 mm2Var = this.e;
        if (mm2Var != null) {
            try {
                int u0 = ord.u0(ord.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    km2 km2Var = mm2Var.a;
                    km2Var.i = iArr;
                    km2Var.a(0);
                    km2Var.a(0);
                    mm2Var.invalidateSelf();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
