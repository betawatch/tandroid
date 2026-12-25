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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class li4 extends FrameLayout implements w6c {
    public int H;
    public final z6c a;
    public int b;
    public final j08 c;
    public final FrameLayout d;
    public final sm2 e;
    public final pr7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public li4(Context context, j08 j08Var, z6c z6cVar, pr7 pr7Var) {
        super(context);
        int i;
        this.H = -1;
        this.c = j08Var;
        this.f = pr7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(j08Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = cn.M(20.0f);
        int i2 = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setElevation(cn.M(4.0f));
        addView(frameLayout, eff.e(40, 40, 49));
        sm2 sm2Var = new sm2(context);
        this.e = sm2Var;
        float f = sm2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        qm2 qm2Var = sm2Var.a;
        qm2Var.h = f2;
        qm2Var.b.setStrokeWidth(f2);
        qm2Var.q = 7.5f * f;
        qm2Var.a(0);
        qm2Var.r = (int) (10.0f * f);
        qm2Var.s = (int) (5.0f * f);
        sm2Var.invalidateSelf();
        float M3 = cn.M(2.25f);
        qm2Var.h = M3;
        qm2Var.b.setStrokeWidth(M3);
        sm2Var.invalidateSelf();
        this.a = z6cVar;
        int u0 = d7c.u0(d7c.xi, z6cVar);
        this.b = u0;
        qm2Var.i = new int[]{u0};
        qm2Var.a(0);
        qm2Var.a(0);
        sm2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(sm2Var);
        frameLayout.addView(imageView, eff.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = uo6.M0(2131745904, null);
        v44 v44Var = new v44((d08) this, pr7Var, (byte) 2);
        ArrayList f3 = b3d.f(j08Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = b3d.d;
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
            s4 s4Var = new s4(null, i, M0, v44Var, null);
            View.AccessibilityDelegate e = b3d.e(j08Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            b3d.l(j08Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = b3d.f(j08Var);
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
            b3d.f(j08Var).add(s4Var);
            b3d.h(0, j08Var);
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
        frameLayout.setTranslationY(-cn.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            sm2 sm2Var = this.e;
            if (sm2Var.d.isRunning()) {
                return;
            }
            sm2Var.start();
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
        j08 j08Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !j08Var.canScrollVertically(-1)) {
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
            this.w = (this.y || j08Var.canScrollVertically(-1)) ? false : true;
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
            a(this.s >= ((float) cn.M(72.0f)));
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
        this.s = Math.min(cn.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / cn.M(48.0f)));
        frameLayout.setTranslationY((this.s - cn.M(40.0f)) / 2.0f);
        j08 j08Var = this.c;
        j08Var.animate().cancel();
        j08Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / cn.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        sm2 sm2Var = this.e;
        qm2 qm2Var = sm2Var.a;
        qm2 qm2Var2 = sm2Var.a;
        if (!qm2Var.n) {
            qm2Var.n = true;
        }
        sm2Var.invalidateSelf();
        if (max != qm2Var2.p) {
            qm2Var2.p = max;
        }
        sm2Var.invalidateSelf();
        qm2Var2.e = 0.0f;
        qm2Var2.f = 0.8f * max;
        sm2Var.invalidateSelf();
        qm2Var2.g = bs1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - cn.M(72.0f)) / cn.M(80.0f));
        sm2Var.invalidateSelf();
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
        j08 j08Var = this.c;
        j08Var.animate().cancel();
        if (!z) {
            j08Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-cn.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new b24((Object) this, (byte) 21)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(cn.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        j08Var.animate().translationY(cn.M(72.0f)).setDuration(180L).start();
    }

    @Override // w6c
    public final void updateColors() {
        sm2 sm2Var = this.e;
        if (sm2Var != null) {
            try {
                int u0 = d7c.u0(d7c.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    qm2 qm2Var = sm2Var.a;
                    qm2Var.i = iArr;
                    qm2Var.a(0);
                    qm2Var.a(0);
                    sm2Var.invalidateSelf();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
