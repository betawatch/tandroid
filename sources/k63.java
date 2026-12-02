// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class k63 {
    public ul0 A;
    public boolean D;
    public final j63 a;
    public final WindowManager b;
    public final rt c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final g63 m;
    public final a99 n;
    public final ArrayList p;
    public bj8 q;
    public boolean r;
    public final e s;
    public final atb t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public ValueAnimator y;
    public final byte z;
    public final RectF f = new RectF();
    public final RectF i = new RectF();
    private final Path o = new Path();
    public final int[] B = new int[2];
    public final on C = new on((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public k63(int i, e eVar, ArrayList arrayList, HashSet hashSet, a99 a99Var, atb atbVar, boolean z) {
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = atbVar;
        Context context = eVar != null ? eVar.getContext() : a99Var.getContext();
        rt rtVar = new rt(this, context);
        this.c = rtVar;
        rtVar.setOnClickListener(new f91(this, (byte) 24));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        j63 j63Var = new j63(this, context);
        this.a = j63Var;
        boolean z3 = z2;
        g63 g63Var = new g63(this, eVar, context, a99Var.getWindowType(), i != 1, atbVar, a99Var, eVar);
        this.m = g63Var;
        g63Var.setOutlineProvider(new h63(this));
        g63Var.setClipToOutline(true);
        boolean z4 = a99Var.h1;
        boolean z5 = a99Var.i1;
        if (g63Var.M1 != z4) {
            g63Var.M1 = z4;
            g63Var.N1 = z5;
            f5a f5aVar = g63Var.i0;
            if (f5aVar != null) {
                f5aVar.invalidate();
            }
            v4a v4aVar = g63Var.j0;
            if (v4aVar != null) {
                v4aVar.invalidate();
            }
        }
        g63Var.setOnLongPressedListener(new vr9((Object) a99Var, (byte) 25));
        byte b2 = 16;
        g63Var.setOnRecentClearedListener(new xff(b2));
        g63Var.setRecentReactions(arrayList);
        g63Var.setSelectedReactions((HashSet<o99>) hashSet);
        g63Var.setDrawBackground(false);
        g63Var.r(null);
        j63Var.addView(g63Var, vxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            j63Var.setClipChildren(false);
            j63Var.setClipToPadding(false);
            rtVar.setClipChildren(false);
            rtVar.setClipToPadding(false);
            b2 = 2;
        }
        float f = b2;
        rtVar.addView(j63Var, vxe.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        rtVar.setClipChildren(false);
        if (i == 1 || (a99Var.getDelegate() != null && a99Var.getDelegate().t())) {
            g63Var.setBackgroundDelegate(new r82((Object) this, (Object) a99Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) a99Var.getParent()).addView(rtVar);
        } else {
            WindowManager.LayoutParams b3 = b(false);
            WindowManager windowManager = gl.X(context).getWindowManager();
            this.b = windowManager;
            gl.t3(windowManager, rtVar, b3);
            windowManager.addView(rtVar, b3);
        }
        this.n = a99Var;
        a99Var.setOnSwitchedToLoopView(new e63(this, b));
        a99Var.d1 = true;
        a99Var.invalidate();
        gl.e3(new fw2((Object) this, (Object) a99Var, (byte) 21), 50L);
        if (i != 5) {
            or7.e().k(or7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof r5a) {
            ((r5a) view).setAnimatedScale(f);
        } else if (view instanceof c04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            rl5.a();
            this.C.e();
            g63 g63Var = this.m;
            g63Var.setEnterAnimationInProgress(false);
            f5a f5aVar = g63Var.i0;
            if (z) {
                g63Var.e0.m(false);
                f5aVar.invalidate();
                f5aVar.l1();
                g63Var.g0.a();
                g63Var.sendAccessibilityEvent(32);
                a99 a99Var = this.n;
                a99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= f5aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (f5aVar.getChildAt(i) instanceof r5a) {
                            view = f5aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    g63Var.performAccessibilityAction(64, null);
                }
                if (a99Var.getPullingLeftProgress() > 0.0f) {
                    a99Var.P0 = false;
                    ValueAnimator valueAnimator = a99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    a99Var.C0 = 0.0f;
                    rt rtVar = a99Var.T;
                    if (rtVar != null) {
                        rtVar.invalidate();
                    }
                    a99Var.invalidate();
                } else {
                    a99Var.P0 = true;
                    ValueAnimator valueAnimator2 = a99Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    a99Var.C0 = 0.0f;
                    rt rtVar2 = a99Var.T;
                    if (rtVar2 != null) {
                        rtVar2.invalidate();
                    }
                    a99Var.invalidate();
                }
                v4a v4aVar = g63Var.j0;
                for (int i2 = 0; i2 < f5aVar.i3.size(); i2++) {
                    j5a j5aVar = (j5a) f5aVar.i3.get(i2);
                    for (int i3 = 0; i3 < j5aVar.P.size(); i3++) {
                        if (((r5a) j5aVar.P.get(i3)).b) {
                            ((r5a) j5aVar.P.get(i3)).b = false;
                            ((r5a) j5aVar.P.get(i3)).invalidate();
                            j5aVar.k();
                        }
                    }
                }
                f5aVar.invalidate();
                for (int i4 = 0; i4 < v4aVar.i3.size(); i4++) {
                    j5a j5aVar2 = (j5a) v4aVar.i3.get(i4);
                    for (int i5 = 0; i5 < j5aVar2.P.size(); i5++) {
                        if (((r5a) j5aVar2.P.get(i5)).b) {
                            ((r5a) j5aVar2.P.get(i5)).b = false;
                            ((r5a) j5aVar2.P.get(i5)).invalidate();
                            j5aVar2.k();
                        }
                    }
                }
                v4aVar.invalidate();
                i();
                this.a.invalidate();
            }
        }
    }

    public final WindowManager.LayoutParams b(boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        byte b = this.z;
        layoutParams.type = (b == 0 || b == 3) ? 1000 : 99;
        layoutParams.softInputMode = 16;
        if (z) {
            layoutParams.flags = 65792;
        } else {
            layoutParams.flags = 65800;
        }
        layoutParams.format = -3;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.animation.ValueAnimator] */
    public final void c(boolean z) {
        ?? r18;
        boolean z2;
        boolean z3;
        cva cvaVar;
        boolean z4;
        g63 g63Var = this.m;
        byte b = this.z;
        rt rtVar = this.c;
        int[] iArr = this.B;
        j63 j63Var = this.a;
        RectF rectF = this.f;
        a99 a99Var = this.n;
        rectF.set(a99Var.x);
        this.e = a99Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            a99Var.getLocationOnScreen(iArr);
        }
        rtVar.getLocationOnScreen(iArr2);
        float topOffset = a99Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - gl.M(44.0f)) - gl.M(52.0f)) - (g63Var.P0 ? gl.M(26.0f) : 0));
        if (a99Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - gl.M(12.0f);
        }
        if (j63Var.getMeasuredHeight() + topOffset > rtVar.getMeasuredHeight() - gl.M(32.0f)) {
            topOffset = (rtVar.getMeasuredHeight() - gl.M(32.0f)) - j63Var.getMeasuredHeight();
        }
        if (topOffset < gl.M(16.0f)) {
            topOffset = gl.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            j63Var.setTranslationX(((rtVar.getMeasuredWidth() - j63Var.getMeasuredWidth()) / 2.0f) - gl.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                j63Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(18.0f));
                r18 = z5;
            } else {
                j63Var.setTranslationX((iArr[0] - iArr2[0]) - gl.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            j63Var.setTranslationY(topOffset);
        } else {
            this.u = j63Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - j63Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - j63Var.getY();
        this.h = y;
        rectF.offset(x, y);
        a99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (wja.o() < 2 || !mb6.e(8200)) ? false : r18;
            this.x = z2;
            this.k = false;
        } else {
            this.x = false;
            z2 = false;
        }
        if (z2) {
            z3 = r18;
            j(z3, 0.0f);
        } else {
            z3 = r18;
        }
        k();
        g63Var.setEnterAnimationInProgress(z3);
        g63Var.e0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            cvaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            cva cvaVar2 = new cva();
            cvaVar2.a = 0;
            cvaVar2.b = 0;
            cvaVar2.setFloatValues(fArr);
            cvaVar = cvaVar2;
        }
        this.y = cvaVar;
        cvaVar.addUpdateListener(new n20((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(q53.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                m00.o(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(q53.f);
            }
        }
        j63Var.invalidate();
        h(true);
        if (z) {
            a99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            od2 od2Var = new od2(valueAnimator3, (byte) 24);
            rl5.f = this.x;
            rl5.e = true;
            rl5.g = false;
            if (rl5.d) {
                rl5.d = false;
            }
            rl5.c = od2Var;
        } else {
            a99Var.P0 = true;
            a99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = rl5.a;
        wx2 wx2Var = hq5.z().p;
        if (((CountDownLatch) wx2Var.c) == null) {
            z4 = true;
            wx2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        rl5.b = z4;
        rl5.e = false;
        rl5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        a99 a99Var = this.n;
        if (a99Var != null) {
            ValueAnimator valueAnimator = a99Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            a99Var.C0 = 0.0f;
            rt rtVar = a99Var.T;
            if (rtVar != null) {
                rtVar.invalidate();
            }
            a99Var.invalidate();
        }
        h31.e();
        this.r = true;
        gl.u1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof ov1) {
                ((ov1) eVar).ia(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        h31.e();
        this.r = true;
        rt rtVar = this.c;
        gl.u1(rtVar);
        rtVar.animate().alpha(0.0f).setDuration(150L).setListener(new i63(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof ov1) {
                ((ov1) eVar).ia(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            or7.e().k(or7.k1, 7);
        }
        gl.d3(new e63(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        g63 g63Var = this.m;
        g63Var.i0.setLayerType(i, null);
        g63Var.g0.setLayerType(i, null);
        if (!this.x) {
            g63Var.f0.setLayerType(i, null);
            g63Var.e0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(g63Var.e0.b.getChildCount(), 16); i2++) {
                g63Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            g63 g63Var = this.m;
            f5a f5aVar = g63Var.i0;
            f5a f5aVar2 = g63Var.i0;
            if (i >= f5aVar.getChildCount()) {
                return;
            }
            if (f5aVar2.getChildAt(i) instanceof r5a) {
                r5a r5aVar = (r5a) f5aVar2.getChildAt(i);
                if (r5aVar.y != null) {
                    r5aVar.b = false;
                    r5aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        g63 g63Var = this.m;
        float y = g63Var.getY();
        c5a c5aVar = g63Var.b0;
        float y2 = c5aVar.getY() + y;
        f5a f5aVar = g63Var.i0;
        int y3 = (int) (f5aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = f5aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = f5aVar.getChildAt(i);
            if (!hashSet.contains(childAt)) {
                float measuredHeight = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop() + y3;
                if (measuredHeight >= rectF.bottom || measuredHeight <= rectF.top || f == 0.0f) {
                    g(childAt, 0.0f);
                    z2 = true;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt);
                    hashSet.add(childAt);
                }
            }
            i++;
        }
        int y4 = (int) (g63Var.e0.getY() + c5aVar.getY() + g63Var.getY());
        for (int i2 = 0; i2 < g63Var.e0.b.getChildCount(); i2++) {
            View childAt2 = g63Var.e0.b.getChildAt(i2);
            if (!hashSet.contains(childAt2)) {
                float measuredHeight2 = (childAt2.getMeasuredHeight() / 2.0f) + childAt2.getTop() + y4;
                if (measuredHeight2 >= rectF.bottom || measuredHeight2 <= rectF.top || f == 0.0f) {
                    g(childAt2, 0.0f);
                    z2 = true;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt2);
                    hashSet.add(childAt2);
                }
            }
        }
        if (z2) {
            g63Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new pw((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q53.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (this.x) {
            return;
        }
        g63 g63Var = this.m;
        g63Var.g0.setAlpha(this.j);
        g63Var.i0.setAlpha(this.j);
        g63Var.j0.setAlpha(this.j);
        g63Var.e0.setAlpha(this.j);
        g63Var.f0.setAlpha(this.j);
    }

    public final void l() {
        g63 g63Var = this.m;
        c5a c5aVar = g63Var.b0;
        c5a c5aVar2 = g63Var.b0;
        boolean z = this.x;
        j63 j63Var = this.a;
        c5aVar.setTranslationX(z ? 0.0f : j63Var.f);
        c5aVar2.setTranslationY(j63Var.h);
        c5aVar2.setPivotX(j63Var.r);
        c5aVar2.setPivotY(j63Var.s);
        c5aVar2.setScaleX(j63Var.n);
        c5aVar2.setScaleY(j63Var.n);
    }
}
