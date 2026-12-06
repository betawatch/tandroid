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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class cd4 extends FrameLayout implements kvb {
    public int E;
    public final nvb a;
    public int b;
    public final mr7 c;
    public final FrameLayout d;
    public final yj2 e;
    public final ej7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public cd4(Context context, mr7 mr7Var, nvb nvbVar, ej7 ej7Var) {
        super(context);
        int i;
        this.E = -1;
        this.c = mr7Var;
        this.f = ej7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(mr7Var, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = ul.M(20.0f);
        int i2 = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setElevation(ul.M(4.0f));
        addView(frameLayout, n0f.e(40, 40, 49));
        yj2 yj2Var = new yj2(context);
        this.e = yj2Var;
        float f = yj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        wj2 wj2Var = yj2Var.a;
        wj2Var.h = f2;
        wj2Var.b.setStrokeWidth(f2);
        wj2Var.q = 7.5f * f;
        wj2Var.a(0);
        wj2Var.r = (int) (10.0f * f);
        wj2Var.s = (int) (5.0f * f);
        yj2Var.invalidateSelf();
        float M3 = ul.M(2.25f);
        wj2Var.h = M3;
        wj2Var.b.setStrokeWidth(M3);
        yj2Var.invalidateSelf();
        this.a = nvbVar;
        int w0 = svb.w0(svb.Di, nvbVar);
        this.b = w0;
        wj2Var.i = new int[]{w0};
        wj2Var.a(0);
        wj2Var.a(0);
        yj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(yj2Var);
        frameLayout.addView(imageView, n0f.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = fg6.M0(2131746015, null);
        c64 c64Var = new c64((fr7) this, ej7Var, (byte) 1);
        ArrayList f3 = gpc.f(mr7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = gpc.d;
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
            s4 s4Var = new s4(null, i, M0, c64Var, null);
            View.AccessibilityDelegate e = gpc.e(mr7Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            gpc.l(mr7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = gpc.f(mr7Var);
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
            gpc.f(mr7Var).add(s4Var);
            gpc.h(0, mr7Var);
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
        frameLayout.setTranslationY(-ul.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            yj2 yj2Var = this.e;
            if (yj2Var.d.isRunning()) {
                return;
            }
            yj2Var.start();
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
        mr7 mr7Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !mr7Var.canScrollVertically(-1)) {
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
            this.w = (this.y || mr7Var.canScrollVertically(-1)) ? false : true;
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
            a(this.s >= ((float) ul.M(72.0f)));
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
        this.s = Math.min(ul.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / ul.M(48.0f)));
        frameLayout.setTranslationY((this.s - ul.M(40.0f)) / 2.0f);
        mr7 mr7Var = this.c;
        mr7Var.animate().cancel();
        mr7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / ul.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        yj2 yj2Var = this.e;
        wj2 wj2Var = yj2Var.a;
        wj2 wj2Var2 = yj2Var.a;
        if (!wj2Var.n) {
            wj2Var.n = true;
        }
        yj2Var.invalidateSelf();
        if (max != wj2Var2.p) {
            wj2Var2.p = max;
        }
        yj2Var.invalidateSelf();
        wj2Var2.e = 0.0f;
        wj2Var2.f = 0.8f * max;
        yj2Var.invalidateSelf();
        wj2Var2.g = iq1.i(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - ul.M(72.0f)) / ul.M(80.0f));
        yj2Var.invalidateSelf();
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
        mr7 mr7Var = this.c;
        mr7Var.animate().cancel();
        if (!z) {
            mr7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-ul.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new dy3((Object) this, (byte) 16)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(ul.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        mr7Var.animate().translationY(ul.M(72.0f)).setDuration(180L).start();
    }

    @Override // kvb
    public final void updateColors() {
        yj2 yj2Var = this.e;
        if (yj2Var != null) {
            try {
                int w0 = svb.w0(svb.Di, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    int[] iArr = {w0};
                    wj2 wj2Var = yj2Var.a;
                    wj2Var.i = iArr;
                    wj2Var.a(0);
                    wj2Var.a(0);
                    yj2Var.invalidateSelf();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
