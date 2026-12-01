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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class tb4 extends FrameLayout implements xsb {
    public int E;
    public final atb a;
    public int b;
    public final dq7 c;
    public final FrameLayout d;
    public final gj2 e;
    public final xh7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tb4(Context context, dq7 dq7Var, atb atbVar, xh7 xh7Var) {
        super(context);
        int i;
        this.E = -1;
        this.c = dq7Var;
        this.f = xh7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(dq7Var, vxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = gl.M(20.0f);
        int i2 = etb.d6;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i2, atbVar));
        ytb M2 = cub.M(i2);
        frameLayout.setBackground(b0);
        cub.j(frameLayout, b0, M2, null, atbVar);
        frameLayout.setElevation(gl.M(4.0f));
        addView(frameLayout, vxe.e(40, 40, 49));
        gj2 gj2Var = new gj2(context);
        this.e = gj2Var;
        float f = gj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        ej2 ej2Var = gj2Var.a;
        ej2Var.h = f2;
        ej2Var.b.setStrokeWidth(f2);
        ej2Var.q = 7.5f * f;
        ej2Var.a(0);
        ej2Var.r = (int) (10.0f * f);
        ej2Var.s = (int) (5.0f * f);
        gj2Var.invalidateSelf();
        float M3 = gl.M(2.25f);
        ej2Var.h = M3;
        ej2Var.b.setStrokeWidth(M3);
        gj2Var.invalidateSelf();
        this.a = atbVar;
        int v0 = etb.v0(etb.Fi, atbVar);
        this.b = v0;
        ej2Var.i = new int[]{v0};
        ej2Var.a(0);
        ej2Var.a(0);
        gj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(gj2Var);
        frameLayout.addView(imageView, vxe.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = ue6.M0(2131746057, null);
        c54 c54Var = new c54((wp7) this, xh7Var, (byte) 1);
        ArrayList f3 = pmc.f(dq7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = pmc.d;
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
            s4 s4Var = new s4(null, i, M0, c54Var, null);
            View.AccessibilityDelegate e = pmc.e(dq7Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            pmc.l(dq7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = pmc.f(dq7Var);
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
            pmc.f(dq7Var).add(s4Var);
            pmc.h(0, dq7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.E = -1;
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
        frameLayout.setTranslationY(-gl.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            gj2 gj2Var = this.e;
            if (gj2Var.d.isRunning()) {
                return;
            }
            gj2Var.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.e.stop();
        this.d.animate().cancel();
        this.c.animate().cancel();
        this.w = false;
        this.x = false;
        this.E = -1;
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
        dq7 dq7Var = this.c;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.E);
                    if (this.w && findPointerIndex >= 0) {
                        float x = motionEvent.getX(findPointerIndex) - this.n;
                        float y = motionEvent.getY(findPointerIndex) - this.r;
                        float abs = Math.abs(x);
                        float f = this.h;
                        if ((abs > f && Math.abs(x) > Math.abs(y)) || y < (-r6)) {
                            this.w = false;
                        } else if (y > f && y > Math.abs(x) && !dq7Var.canScrollVertically(-1)) {
                            this.x = true;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    }
                }
            }
            this.w = false;
            this.E = -1;
        } else {
            this.E = motionEvent.getPointerId(0);
            this.n = motionEvent.getX();
            this.r = motionEvent.getY();
            this.w = (this.y || dq7Var.canScrollVertically(-1)) ? false : true;
            this.x = false;
        }
        return this.x;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.E);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            a(this.s >= ((float) gl.M(72.0f)));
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
        this.s = Math.min(gl.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / gl.M(48.0f)));
        frameLayout.setTranslationY((this.s - gl.M(40.0f)) / 2.0f);
        dq7 dq7Var = this.c;
        dq7Var.animate().cancel();
        dq7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / gl.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        gj2 gj2Var = this.e;
        ej2 ej2Var = gj2Var.a;
        ej2 ej2Var2 = gj2Var.a;
        if (!ej2Var.n) {
            ej2Var.n = true;
        }
        gj2Var.invalidateSelf();
        if (max != ej2Var2.p) {
            ej2Var2.p = max;
        }
        gj2Var.invalidateSelf();
        ej2Var2.e = 0.0f;
        ej2Var2.f = 0.8f * max;
        gj2Var.invalidateSelf();
        ej2Var2.g = pp1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - gl.M(72.0f)) / gl.M(80.0f));
        gj2Var.invalidateSelf();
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
        dq7 dq7Var = this.c;
        dq7Var.animate().cancel();
        if (!z) {
            dq7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-gl.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new zw3((Object) this, (byte) 16)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(gl.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        dq7Var.animate().translationY(gl.M(72.0f)).setDuration(180L).start();
    }

    @Override // xsb
    public final void updateColors() {
        gj2 gj2Var = this.e;
        if (gj2Var != null) {
            try {
                int v0 = etb.v0(etb.Fi, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    int[] iArr = {v0};
                    ej2 ej2Var = gj2Var.a;
                    ej2Var.i = iArr;
                    ej2Var.a(0);
                    ej2Var.a(0);
                    gj2Var.invalidateSelf();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
