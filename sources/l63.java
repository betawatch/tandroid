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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l63 {
    public jm0 A;
    public boolean D;
    public final k63 a;
    public final WindowManager b;
    public final su c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final h63 m;
    public final x69 n;
    public final ArrayList p;
    public aj8 q;
    public boolean r;
    public final e s;
    public final wqb t;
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
    public final qo C = new qo((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public l63(int i, e eVar, ArrayList arrayList, HashSet hashSet, x69 x69Var, wqb wqbVar, boolean z) {
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = wqbVar;
        Context context = eVar != null ? eVar.getContext() : x69Var.getContext();
        su suVar = new su(this, context);
        this.c = suVar;
        suVar.setOnClickListener(new l81(this, (byte) 25));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        k63 k63Var = new k63(this, context);
        this.a = k63Var;
        boolean z3 = z2;
        h63 h63Var = new h63(this, eVar, context, x69Var.getWindowType(), i != 1, wqbVar, x69Var, eVar);
        this.m = h63Var;
        h63Var.setOutlineProvider(new i63(this));
        h63Var.setClipToOutline(true);
        boolean z4 = x69Var.h1;
        boolean z5 = x69Var.i1;
        if (h63Var.M1 != z4) {
            h63Var.M1 = z4;
            h63Var.N1 = z5;
            d3a d3aVar = h63Var.i0;
            if (d3aVar != null) {
                d3aVar.invalidate();
            }
            t2a t2aVar = h63Var.j0;
            if (t2aVar != null) {
                t2aVar.invalidate();
            }
        }
        h63Var.setOnLongPressedListener(new rk6(x69Var, (byte) 21));
        byte b2 = 16;
        h63Var.setOnRecentClearedListener(new odf(b2));
        h63Var.setRecentReactions(arrayList);
        h63Var.setSelectedReactions((HashSet<l79>) hashSet);
        h63Var.setDrawBackground(false);
        h63Var.r(null);
        k63Var.addView(h63Var, dve.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            k63Var.setClipChildren(false);
            k63Var.setClipToPadding(false);
            suVar.setClipChildren(false);
            suVar.setClipToPadding(false);
            b2 = 2;
        }
        float f = b2;
        suVar.addView(k63Var, dve.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        suVar.setClipChildren(false);
        if (i == 1 || (x69Var.getDelegate() != null && x69Var.getDelegate().n())) {
            h63Var.setBackgroundDelegate(new t82((Object) this, (Object) x69Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) x69Var.getParent()).addView(suVar);
        } else {
            WindowManager.LayoutParams b3 = b(false);
            WindowManager windowManager = hm.W(context).getWindowManager();
            this.b = windowManager;
            hm.s3(windowManager, suVar, b3);
            windowManager.addView(suVar, b3);
        }
        this.n = x69Var;
        x69Var.setOnSwitchedToLoopView(new f63(this, b));
        x69Var.d1 = true;
        x69Var.invalidate();
        hm.d3(new hw2((Object) this, (Object) x69Var, (byte) 23), 50L);
        if (i != 5) {
            op7.e().k(op7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof p3a) {
            ((p3a) view).setAnimatedScale(f);
        } else if (view instanceof zz3) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            lk5.a();
            this.C.e();
            h63 h63Var = this.m;
            h63Var.setEnterAnimationInProgress(false);
            d3a d3aVar = h63Var.i0;
            if (z) {
                h63Var.e0.m(false);
                d3aVar.invalidate();
                d3aVar.j1();
                h63Var.g0.a();
                h63Var.sendAccessibilityEvent(32);
                x69 x69Var = this.n;
                x69Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= d3aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (d3aVar.getChildAt(i) instanceof p3a) {
                            view = d3aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    h63Var.performAccessibilityAction(64, null);
                }
                if (x69Var.getPullingLeftProgress() > 0.0f) {
                    x69Var.P0 = false;
                    ValueAnimator valueAnimator = x69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    x69Var.C0 = 0.0f;
                    su suVar = x69Var.T;
                    if (suVar != null) {
                        suVar.invalidate();
                    }
                    x69Var.invalidate();
                } else {
                    x69Var.P0 = true;
                    ValueAnimator valueAnimator2 = x69Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    x69Var.C0 = 0.0f;
                    su suVar2 = x69Var.T;
                    if (suVar2 != null) {
                        suVar2.invalidate();
                    }
                    x69Var.invalidate();
                }
                t2a t2aVar = h63Var.j0;
                for (int i2 = 0; i2 < d3aVar.i3.size(); i2++) {
                    h3a h3aVar = (h3a) d3aVar.i3.get(i2);
                    for (int i3 = 0; i3 < h3aVar.P.size(); i3++) {
                        if (((p3a) h3aVar.P.get(i3)).b) {
                            ((p3a) h3aVar.P.get(i3)).b = false;
                            ((p3a) h3aVar.P.get(i3)).invalidate();
                            h3aVar.k();
                        }
                    }
                }
                d3aVar.invalidate();
                for (int i4 = 0; i4 < t2aVar.i3.size(); i4++) {
                    h3a h3aVar2 = (h3a) t2aVar.i3.get(i4);
                    for (int i5 = 0; i5 < h3aVar2.P.size(); i5++) {
                        if (((p3a) h3aVar2.P.get(i5)).b) {
                            ((p3a) h3aVar2.P.get(i5)).b = false;
                            ((p3a) h3aVar2.P.get(i5)).invalidate();
                            h3aVar2.k();
                        }
                    }
                }
                t2aVar.invalidate();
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
        ysa ysaVar;
        boolean z4;
        h63 h63Var = this.m;
        byte b = this.z;
        su suVar = this.c;
        int[] iArr = this.B;
        k63 k63Var = this.a;
        RectF rectF = this.f;
        x69 x69Var = this.n;
        rectF.set(x69Var.x);
        this.e = x69Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            x69Var.getLocationOnScreen(iArr);
        }
        suVar.getLocationOnScreen(iArr2);
        float topOffset = x69Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - hm.L(44.0f)) - hm.L(52.0f)) - (h63Var.P0 ? hm.L(26.0f) : 0));
        if (x69Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - hm.L(12.0f);
        }
        if (k63Var.getMeasuredHeight() + topOffset > suVar.getMeasuredHeight() - hm.L(32.0f)) {
            topOffset = (suVar.getMeasuredHeight() - hm.L(32.0f)) - k63Var.getMeasuredHeight();
        }
        if (topOffset < hm.L(16.0f)) {
            topOffset = hm.L(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            k63Var.setTranslationX(((suVar.getMeasuredWidth() - k63Var.getMeasuredWidth()) / 2.0f) - hm.L(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                k63Var.setTranslationX((iArr[0] - iArr2[0]) - hm.L(18.0f));
                r18 = z5;
            } else {
                k63Var.setTranslationX((iArr[0] - iArr2[0]) - hm.L(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            k63Var.setTranslationY(topOffset);
        } else {
            this.u = k63Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - k63Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - k63Var.getY();
        this.h = y;
        rectF.offset(x, y);
        x69Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (rha.o() < 2 || !ga6.e(8200)) ? false : r18;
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
        h63Var.setEnterAnimationInProgress(z3);
        h63Var.e0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            ysaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            ysa ysaVar2 = new ysa();
            ysaVar2.a = 0;
            ysaVar2.b = 0;
            ysaVar2.setFloatValues(fArr);
            ysaVar = ysaVar2;
        }
        this.y = ysaVar;
        ysaVar.addUpdateListener(new d30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(r53.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                b10.o(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(r53.f);
            }
        }
        k63Var.invalidate();
        h(true);
        if (z) {
            x69Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            rd2 rd2Var = new rd2(valueAnimator3, (byte) 24);
            lk5.f = this.x;
            lk5.e = true;
            lk5.g = false;
            if (lk5.d) {
                lk5.d = false;
            }
            lk5.c = rd2Var;
        } else {
            x69Var.P0 = true;
            x69Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = lk5.a;
        yx2 yx2Var = dp5.z().p;
        if (((CountDownLatch) yx2Var.c) == null) {
            z4 = true;
            yx2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        lk5.b = z4;
        lk5.e = false;
        lk5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        x69 x69Var = this.n;
        if (x69Var != null) {
            ValueAnimator valueAnimator = x69Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            x69Var.C0 = 0.0f;
            su suVar = x69Var.T;
            if (suVar != null) {
                suVar.invalidate();
            }
            x69Var.invalidate();
        }
        v31.e();
        this.r = true;
        hm.t1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof zv1) {
                ((zv1) eVar).ja(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        v31.e();
        this.r = true;
        su suVar = this.c;
        hm.t1(suVar);
        suVar.animate().alpha(0.0f).setDuration(150L).setListener(new j63(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof zv1) {
                ((zv1) eVar).ja(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            op7.e().k(op7.k1, 7);
        }
        hm.c3(new f63(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        h63 h63Var = this.m;
        h63Var.i0.setLayerType(i, null);
        h63Var.g0.setLayerType(i, null);
        if (!this.x) {
            h63Var.f0.setLayerType(i, null);
            h63Var.e0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(h63Var.e0.b.getChildCount(), 16); i2++) {
                h63Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            h63 h63Var = this.m;
            d3a d3aVar = h63Var.i0;
            d3a d3aVar2 = h63Var.i0;
            if (i >= d3aVar.getChildCount()) {
                return;
            }
            if (d3aVar2.getChildAt(i) instanceof p3a) {
                p3a p3aVar = (p3a) d3aVar2.getChildAt(i);
                if (p3aVar.y != null) {
                    p3aVar.b = false;
                    p3aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        h63 h63Var = this.m;
        float y = h63Var.getY();
        a3a a3aVar = h63Var.b0;
        float y2 = a3aVar.getY() + y;
        d3a d3aVar = h63Var.i0;
        int y3 = (int) (d3aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = d3aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = d3aVar.getChildAt(i);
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
        int y4 = (int) (h63Var.e0.getY() + a3aVar.getY() + h63Var.getY());
        for (int i2 = 0; i2 < h63Var.e0.b.getChildCount(); i2++) {
            View childAt2 = h63Var.e0.b.getChildAt(i2);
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
            h63Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ll(this, arrayList, (byte) 10));
            this.F.add(ofFloat);
            ofFloat.addListener(new qx((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r53.h);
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
        h63 h63Var = this.m;
        h63Var.g0.setAlpha(this.j);
        h63Var.i0.setAlpha(this.j);
        h63Var.j0.setAlpha(this.j);
        h63Var.e0.setAlpha(this.j);
        h63Var.f0.setAlpha(this.j);
    }

    public final void l() {
        h63 h63Var = this.m;
        a3a a3aVar = h63Var.b0;
        a3a a3aVar2 = h63Var.b0;
        boolean z = this.x;
        k63 k63Var = this.a;
        a3aVar.setTranslationX(z ? 0.0f : k63Var.f);
        a3aVar2.setTranslationY(k63Var.h);
        a3aVar2.setPivotX(k63Var.r);
        a3aVar2.setPivotY(k63Var.s);
        a3aVar2.setScaleX(k63Var.n);
        a3aVar2.setScaleY(k63Var.n);
    }
}
