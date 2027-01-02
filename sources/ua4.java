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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ua4 extends FrameLayout implements xue {
    public int H;
    public final ave a;
    public int b;
    public final zn7 c;
    public final FrameLayout d;
    public final rh2 e;
    public final ff7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ua4(Context context, zn7 zn7Var, ave aveVar, ff7 ff7Var) {
        super(context);
        int i;
        this.H = -1;
        this.c = zn7Var;
        this.f = ff7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(zn7Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = pm.M(20.0f);
        int i2 = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        frameLayout.setBackground(Z);
        fwe.j(frameLayout, Z, M2, null, aveVar);
        frameLayout.setElevation(pm.M(4.0f));
        addView(frameLayout, f2i.e(40, 40, 49));
        rh2 rh2Var = new rh2(context);
        this.e = rh2Var;
        float f = rh2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        ph2 ph2Var = rh2Var.a;
        ph2Var.h = f2;
        ph2Var.b.setStrokeWidth(f2);
        ph2Var.q = 7.5f * f;
        ph2Var.a(0);
        ph2Var.r = (int) (10.0f * f);
        ph2Var.s = (int) (5.0f * f);
        rh2Var.invalidateSelf();
        float M3 = pm.M(2.25f);
        ph2Var.h = M3;
        ph2Var.b.setStrokeWidth(M3);
        rh2Var.invalidateSelf();
        this.a = aveVar;
        int u0 = eve.u0(eve.xi, aveVar);
        this.b = u0;
        ph2Var.i = new int[]{u0};
        ph2Var.a(0);
        ph2Var.a(0);
        rh2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(rh2Var);
        frameLayout.addView(imageView, f2i.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = md6.M0(2131745871, null);
        ju3 ju3Var = new ju3((tn7) this, ff7Var, (byte) 3);
        ArrayList f3 = eqf.f(zn7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = eqf.d;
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
            u4 u4Var = new u4(null, i, M0, ju3Var, null);
            View.AccessibilityDelegate e = eqf.e(zn7Var);
            t4 t4Var = e != null ? e instanceof s4 ? ((s4) e).a : new t4(e) : null;
            eqf.l(zn7Var, t4Var == null ? new t4() : t4Var);
            int a = u4Var.a();
            ArrayList f4 = eqf.f(zn7Var);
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
            eqf.f(zn7Var).add(u4Var);
            eqf.h(0, zn7Var);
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
            rh2 rh2Var = this.e;
            if (rh2Var.d.isRunning()) {
                return;
            }
            rh2Var.start();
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
        zn7 zn7Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !zn7Var.canScrollVertically(-1)) {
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
            this.w = (this.y || zn7Var.canScrollVertically(-1)) ? false : true;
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
        zn7 zn7Var = this.c;
        zn7Var.animate().cancel();
        zn7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / pm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        rh2 rh2Var = this.e;
        ph2 ph2Var = rh2Var.a;
        ph2 ph2Var2 = rh2Var.a;
        if (!ph2Var.n) {
            ph2Var.n = true;
        }
        rh2Var.invalidateSelf();
        if (max != ph2Var2.p) {
            ph2Var2.p = max;
        }
        rh2Var.invalidateSelf();
        ph2Var2.e = 0.0f;
        ph2Var2.f = 0.8f * max;
        rh2Var.invalidateSelf();
        ph2Var2.g = op1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - pm.M(72.0f)) / pm.M(80.0f));
        rh2Var.invalidateSelf();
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
        zn7 zn7Var = this.c;
        zn7Var.animate().cancel();
        if (!z) {
            zn7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-pm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new mw3((Object) this, (byte) 18)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(pm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        zn7Var.animate().translationY(pm.M(72.0f)).setDuration(180L).start();
    }

    @Override // xue
    public final void updateColors() {
        rh2 rh2Var = this.e;
        if (rh2Var != null) {
            try {
                int u0 = eve.u0(eve.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    ph2 ph2Var = rh2Var.a;
                    ph2Var.i = iArr;
                    ph2Var.a(0);
                    ph2Var.a(0);
                    rh2Var.invalidateSelf();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
