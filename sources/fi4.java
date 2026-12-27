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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fi4 extends FrameLayout implements ypd {
    public int H;
    public final bqd a;
    public int b;
    public final f08 c;
    public final FrameLayout d;
    public final lm2 e;
    public final jr7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fi4(Context context, f08 f08Var, bqd bqdVar, jr7 jr7Var) {
        super(context);
        int i;
        this.H = -1;
        this.c = f08Var;
        this.f = jr7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(f08Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = an.M(20.0f);
        int i2 = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        frameLayout.setBackground(Z);
        hrd.j(frameLayout, Z, M2, null, bqdVar);
        frameLayout.setElevation(an.M(4.0f));
        addView(frameLayout, hyg.e(40, 40, 49));
        lm2 lm2Var = new lm2(context);
        this.e = lm2Var;
        float f = lm2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        jm2 jm2Var = lm2Var.a;
        jm2Var.h = f2;
        jm2Var.b.setStrokeWidth(f2);
        jm2Var.q = 7.5f * f;
        jm2Var.a(0);
        jm2Var.r = (int) (10.0f * f);
        jm2Var.s = (int) (5.0f * f);
        lm2Var.invalidateSelf();
        float M3 = an.M(2.25f);
        jm2Var.h = M3;
        jm2Var.b.setStrokeWidth(M3);
        lm2Var.invalidateSelf();
        this.a = bqdVar;
        int u0 = fqd.u0(fqd.xi, bqdVar);
        this.b = u0;
        jm2Var.i = new int[]{u0};
        jm2Var.a(0);
        jm2Var.a(0);
        lm2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(lm2Var);
        frameLayout.addView(imageView, hyg.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = oo6.M0(2131745904, null);
        i04 i04Var = new i04((zz7) this, jr7Var, (byte) 3);
        ArrayList f3 = dme.f(f08Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = dme.d;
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
            s4 s4Var = new s4(null, i, M0, i04Var, null);
            View.AccessibilityDelegate e = dme.e(f08Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            dme.l(f08Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = dme.f(f08Var);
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
            dme.f(f08Var).add(s4Var);
            dme.h(0, f08Var);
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
            lm2 lm2Var = this.e;
            if (lm2Var.d.isRunning()) {
                return;
            }
            lm2Var.start();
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
        f08 f08Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !f08Var.canScrollVertically(-1)) {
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
            this.w = (this.y || f08Var.canScrollVertically(-1)) ? false : true;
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
        f08 f08Var = this.c;
        f08Var.animate().cancel();
        f08Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / an.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        lm2 lm2Var = this.e;
        jm2 jm2Var = lm2Var.a;
        jm2 jm2Var2 = lm2Var.a;
        if (!jm2Var.n) {
            jm2Var.n = true;
        }
        lm2Var.invalidateSelf();
        if (max != jm2Var2.p) {
            jm2Var2.p = max;
        }
        lm2Var.invalidateSelf();
        jm2Var2.e = 0.0f;
        jm2Var2.f = 0.8f * max;
        lm2Var.invalidateSelf();
        jm2Var2.g = wr1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - an.M(72.0f)) / an.M(80.0f));
        lm2Var.invalidateSelf();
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
        f08 f08Var = this.c;
        f08Var.animate().cancel();
        if (!z) {
            f08Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-an.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new f24((Object) this, (byte) 19)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(an.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        f08Var.animate().translationY(an.M(72.0f)).setDuration(180L).start();
    }

    @Override // ypd
    public final void updateColors() {
        lm2 lm2Var = this.e;
        if (lm2Var != null) {
            try {
                int u0 = fqd.u0(fqd.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    jm2 jm2Var = lm2Var.a;
                    jm2Var.i = iArr;
                    jm2Var.a(0);
                    jm2Var.a(0);
                    lm2Var.invalidateSelf();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
