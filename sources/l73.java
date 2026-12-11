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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l73 {
    public rm0 A;
    public boolean D;
    public final k73 a;
    public final WindowManager b;
    public final f6a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final h73 m;
    public final ec9 n;
    public final ArrayList p;
    public b59 q;
    public boolean r;
    public final e s;
    public final ewb t;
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
    public final po C = new po((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public l73(int i, e eVar, ArrayList arrayList, HashSet hashSet, ec9 ec9Var, ewb ewbVar, boolean z) {
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = ewbVar;
        Context context = eVar != null ? eVar.getContext() : ec9Var.getContext();
        f6a f6aVar = new f6a(this, context);
        this.c = f6aVar;
        f6aVar.setOnClickListener(new u81(this, (byte) 25));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        k73 k73Var = new k73(this, context);
        this.a = k73Var;
        boolean z3 = z2;
        h73 h73Var = new h73(this, eVar, context, ec9Var.getWindowType(), i != 1, ewbVar, ec9Var, eVar);
        this.m = h73Var;
        h73Var.setOutlineProvider(new i73(this));
        h73Var.setClipToOutline(true);
        boolean z4 = ec9Var.h1;
        boolean z5 = ec9Var.i1;
        if (h73Var.M1 != z4) {
            h73Var.M1 = z4;
            h73Var.N1 = z5;
            b8a b8aVar = h73Var.i0;
            if (b8aVar != null) {
                b8aVar.invalidate();
            }
            r7a r7aVar = h73Var.j0;
            if (r7aVar != null) {
                r7aVar.invalidate();
            }
        }
        h73Var.setOnLongPressedListener(new ou9((Object) ec9Var, (byte) 27));
        byte b2 = 16;
        h73Var.setOnRecentClearedListener(new cjf(b2));
        h73Var.setRecentReactions(arrayList);
        h73Var.setSelectedReactions((HashSet<sc9>) hashSet);
        h73Var.setDrawBackground(false);
        h73Var.r(null);
        k73Var.addView(h73Var, b1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            k73Var.setClipChildren(false);
            k73Var.setClipToPadding(false);
            f6aVar.setClipChildren(false);
            f6aVar.setClipToPadding(false);
            b2 = 2;
        }
        float f = b2;
        f6aVar.addView(k73Var, b1f.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        f6aVar.setClipChildren(false);
        if (i == 1 || (ec9Var.getDelegate() != null && ec9Var.getDelegate().y())) {
            h73Var.setBackgroundDelegate(new l92((Object) this, (Object) ec9Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) ec9Var.getParent()).addView(f6aVar);
        } else {
            WindowManager.LayoutParams b3 = b(false);
            WindowManager windowManager = am.X(context).getWindowManager();
            this.b = windowManager;
            am.v3(windowManager, f6aVar, b3);
            windowManager.addView(f6aVar, b3);
        }
        this.n = ec9Var;
        ec9Var.setOnSwitchedToLoopView(new f73(this, b));
        ec9Var.d1 = true;
        ec9Var.invalidate();
        am.g3(new gx2((Object) this, (Object) ec9Var, (byte) 22), 50L);
        if (i != 5) {
            ru7.e().k(ru7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof n8a) {
            ((n8a) view).setAnimatedScale(f);
        } else if (view instanceof f14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            do5.a();
            this.C.e();
            h73 h73Var = this.m;
            h73Var.setEnterAnimationInProgress(false);
            b8a b8aVar = h73Var.i0;
            if (z) {
                h73Var.e0.m(false);
                b8aVar.invalidate();
                b8aVar.m1();
                h73Var.g0.a();
                h73Var.sendAccessibilityEvent(32);
                ec9 ec9Var = this.n;
                ec9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= b8aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (b8aVar.getChildAt(i) instanceof n8a) {
                            view = b8aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    h73Var.performAccessibilityAction(64, null);
                }
                if (ec9Var.getPullingLeftProgress() > 0.0f) {
                    ec9Var.P0 = false;
                    ValueAnimator valueAnimator = ec9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ec9Var.C0 = 0.0f;
                    f6a f6aVar = ec9Var.T;
                    if (f6aVar != null) {
                        f6aVar.invalidate();
                    }
                    ec9Var.invalidate();
                } else {
                    ec9Var.P0 = true;
                    ValueAnimator valueAnimator2 = ec9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ec9Var.C0 = 0.0f;
                    f6a f6aVar2 = ec9Var.T;
                    if (f6aVar2 != null) {
                        f6aVar2.invalidate();
                    }
                    ec9Var.invalidate();
                }
                r7a r7aVar = h73Var.j0;
                for (int i2 = 0; i2 < b8aVar.j3.size(); i2++) {
                    f8a f8aVar = (f8a) b8aVar.j3.get(i2);
                    for (int i3 = 0; i3 < f8aVar.P.size(); i3++) {
                        if (((n8a) f8aVar.P.get(i3)).b) {
                            ((n8a) f8aVar.P.get(i3)).b = false;
                            ((n8a) f8aVar.P.get(i3)).invalidate();
                            f8aVar.k();
                        }
                    }
                }
                b8aVar.invalidate();
                for (int i4 = 0; i4 < r7aVar.j3.size(); i4++) {
                    f8a f8aVar2 = (f8a) r7aVar.j3.get(i4);
                    for (int i5 = 0; i5 < f8aVar2.P.size(); i5++) {
                        if (((n8a) f8aVar2.P.get(i5)).b) {
                            ((n8a) f8aVar2.P.get(i5)).b = false;
                            ((n8a) f8aVar2.P.get(i5)).invalidate();
                            f8aVar2.k();
                        }
                    }
                }
                r7aVar.invalidate();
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
        hya hyaVar;
        boolean z4;
        h73 h73Var = this.m;
        byte b = this.z;
        f6a f6aVar = this.c;
        int[] iArr = this.B;
        k73 k73Var = this.a;
        RectF rectF = this.f;
        ec9 ec9Var = this.n;
        rectF.set(ec9Var.x);
        this.e = ec9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            ec9Var.getLocationOnScreen(iArr);
        }
        f6aVar.getLocationOnScreen(iArr2);
        float topOffset = ec9Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - am.M(44.0f)) - am.M(52.0f)) - (h73Var.P0 ? am.M(26.0f) : 0));
        if (ec9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - am.M(12.0f);
        }
        if (k73Var.getMeasuredHeight() + topOffset > f6aVar.getMeasuredHeight() - am.M(32.0f)) {
            topOffset = (f6aVar.getMeasuredHeight() - am.M(32.0f)) - k73Var.getMeasuredHeight();
        }
        if (topOffset < am.M(16.0f)) {
            topOffset = am.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            k73Var.setTranslationX(((f6aVar.getMeasuredWidth() - k73Var.getMeasuredWidth()) / 2.0f) - am.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                k73Var.setTranslationX((iArr[0] - iArr2[0]) - am.M(18.0f));
                r18 = z5;
            } else {
                k73Var.setTranslationX((iArr[0] - iArr2[0]) - am.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            k73Var.setTranslationY(topOffset);
        } else {
            this.u = k73Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - k73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - k73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        ec9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (uma.o() < 2 || !ae6.e(8200)) ? false : r18;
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
        h73Var.setEnterAnimationInProgress(z3);
        h73Var.e0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            hyaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            hya hyaVar2 = new hya();
            hyaVar2.a = 0;
            hyaVar2.b = 0;
            hyaVar2.setFloatValues(fArr);
            hyaVar = hyaVar2;
        }
        this.y = hyaVar;
        hyaVar.addUpdateListener(new k30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 27, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(r63.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                j10.o(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(r63.f);
            }
        }
        k73Var.invalidate();
        h(true);
        if (z) {
            ec9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            je2 je2Var = new je2(valueAnimator3, (byte) 24);
            do5.f = this.x;
            do5.e = true;
            do5.g = false;
            if (do5.d) {
                do5.d = false;
            }
            do5.c = je2Var;
        } else {
            ec9Var.P0 = true;
            ec9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = do5.a;
        wy2 wy2Var = us5.z().p;
        if (((CountDownLatch) wy2Var.c) == null) {
            z4 = true;
            wy2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        do5.b = z4;
        do5.e = false;
        do5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        ec9 ec9Var = this.n;
        if (ec9Var != null) {
            ValueAnimator valueAnimator = ec9Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ec9Var.C0 = 0.0f;
            f6a f6aVar = ec9Var.T;
            if (f6aVar != null) {
                f6aVar.invalidate();
            }
            ec9Var.invalidate();
        }
        e41.e();
        this.r = true;
        am.w1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof hw1) {
                ((hw1) eVar).ja(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        e41.e();
        this.r = true;
        f6a f6aVar = this.c;
        am.w1(f6aVar);
        f6aVar.animate().alpha(0.0f).setDuration(150L).setListener(new j73(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof hw1) {
                ((hw1) eVar).ja(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            ru7.e().k(ru7.m1, 7);
        }
        am.f3(new f73(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        h73 h73Var = this.m;
        h73Var.i0.setLayerType(i, null);
        h73Var.g0.setLayerType(i, null);
        if (!this.x) {
            h73Var.f0.setLayerType(i, null);
            h73Var.e0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(h73Var.e0.b.getChildCount(), 16); i2++) {
                h73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            h73 h73Var = this.m;
            b8a b8aVar = h73Var.i0;
            b8a b8aVar2 = h73Var.i0;
            if (i >= b8aVar.getChildCount()) {
                return;
            }
            if (b8aVar2.getChildAt(i) instanceof n8a) {
                n8a n8aVar = (n8a) b8aVar2.getChildAt(i);
                if (n8aVar.y != null) {
                    n8aVar.b = false;
                    n8aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        h73 h73Var = this.m;
        float y = h73Var.getY();
        y7a y7aVar = h73Var.b0;
        float y2 = y7aVar.getY() + y;
        b8a b8aVar = h73Var.i0;
        int y3 = (int) (b8aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = b8aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = b8aVar.getChildAt(i);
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
        int y4 = (int) (h73Var.e0.getY() + y7aVar.getY() + h73Var.getY());
        for (int i2 = 0; i2 < h73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = h73Var.e0.b.getChildAt(i2);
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
            h73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new el(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new mx((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r63.h);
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
        h73 h73Var = this.m;
        h73Var.g0.setAlpha(this.j);
        h73Var.i0.setAlpha(this.j);
        h73Var.j0.setAlpha(this.j);
        h73Var.e0.setAlpha(this.j);
        h73Var.f0.setAlpha(this.j);
    }

    public final void l() {
        h73 h73Var = this.m;
        y7a y7aVar = h73Var.b0;
        y7a y7aVar2 = h73Var.b0;
        boolean z = this.x;
        k73 k73Var = this.a;
        y7aVar.setTranslationX(z ? 0.0f : k73Var.f);
        y7aVar2.setTranslationY(k73Var.h);
        y7aVar2.setPivotX(k73Var.r);
        y7aVar2.setPivotY(k73Var.s);
        y7aVar2.setScaleX(k73Var.n);
        y7aVar2.setScaleY(k73Var.n);
    }
}
