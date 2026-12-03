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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d73 {
    public gm0 A;
    public boolean D;
    public final c73 a;
    public final WindowManager b;
    public final eu c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final z63 m;
    public final r99 n;
    public final ArrayList p;
    public rj8 q;
    public boolean r;
    public final e s;
    public final stb t;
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
    public final bo C = new bo((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public d73(int i, e eVar, ArrayList arrayList, HashSet hashSet, r99 r99Var, stb stbVar, boolean z) {
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = stbVar;
        Context context = eVar != null ? eVar.getContext() : r99Var.getContext();
        eu euVar = new eu(this, context);
        this.c = euVar;
        byte b2 = 24;
        euVar.setOnClickListener(new r91(this, b2));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        c73 c73Var = new c73(this, context);
        this.a = c73Var;
        boolean z3 = z2;
        z63 z63Var = new z63(this, eVar, context, r99Var.getWindowType(), i != 1, stbVar, r99Var, eVar);
        this.m = z63Var;
        z63Var.setOutlineProvider(new a73(this));
        z63Var.setClipToOutline(true);
        boolean z4 = r99Var.h1;
        boolean z5 = r99Var.i1;
        if (z63Var.M1 != z4) {
            z63Var.M1 = z4;
            z63Var.N1 = z5;
            v5a v5aVar = z63Var.i0;
            if (v5aVar != null) {
                v5aVar.invalidate();
            }
            l5a l5aVar = z63Var.j0;
            if (l5aVar != null) {
                l5aVar.invalidate();
            }
        }
        z63Var.setOnLongPressedListener(new ls9(r99Var, b2));
        byte b3 = 16;
        z63Var.setOnRecentClearedListener(new xgf(b3));
        z63Var.setRecentReactions(arrayList);
        z63Var.setSelectedReactions((HashSet<fa9>) hashSet);
        z63Var.setDrawBackground(false);
        z63Var.r(null);
        c73Var.addView(z63Var, tye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            c73Var.setClipChildren(false);
            c73Var.setClipToPadding(false);
            euVar.setClipChildren(false);
            euVar.setClipToPadding(false);
            b3 = 2;
        }
        float f = b3;
        euVar.addView(c73Var, tye.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        euVar.setClipChildren(false);
        if (i == 1 || (r99Var.getDelegate() != null && r99Var.getDelegate().u())) {
            z63Var.setBackgroundDelegate(new e92((Object) this, (Object) r99Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) r99Var.getParent()).addView(euVar);
        } else {
            WindowManager.LayoutParams b4 = b(false);
            WindowManager windowManager = ol.X(context).getWindowManager();
            this.b = windowManager;
            ol.t3(windowManager, euVar, b4);
            windowManager.addView(euVar, b4);
        }
        this.n = r99Var;
        r99Var.setOnSwitchedToLoopView(new x63(this, b));
        r99Var.d1 = true;
        r99Var.invalidate();
        ol.e3(new yw2((Object) this, (Object) r99Var, (byte) 21), 50L);
        if (i != 5) {
            es7.e().k(es7.j1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof h6a) {
            ((h6a) view).setAnimatedScale(f);
        } else if (view instanceof x04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            mm5.a();
            this.C.e();
            z63 z63Var = this.m;
            z63Var.setEnterAnimationInProgress(false);
            v5a v5aVar = z63Var.i0;
            if (z) {
                z63Var.e0.m(false);
                v5aVar.invalidate();
                v5aVar.m1();
                z63Var.g0.a();
                z63Var.sendAccessibilityEvent(32);
                r99 r99Var = this.n;
                r99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= v5aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (v5aVar.getChildAt(i) instanceof h6a) {
                            view = v5aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    z63Var.performAccessibilityAction(64, null);
                }
                if (r99Var.getPullingLeftProgress() > 0.0f) {
                    r99Var.P0 = false;
                    ValueAnimator valueAnimator = r99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    r99Var.C0 = 0.0f;
                    eu euVar = r99Var.T;
                    if (euVar != null) {
                        euVar.invalidate();
                    }
                    r99Var.invalidate();
                } else {
                    r99Var.P0 = true;
                    ValueAnimator valueAnimator2 = r99Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    r99Var.C0 = 0.0f;
                    eu euVar2 = r99Var.T;
                    if (euVar2 != null) {
                        euVar2.invalidate();
                    }
                    r99Var.invalidate();
                }
                l5a l5aVar = z63Var.j0;
                for (int i2 = 0; i2 < v5aVar.i3.size(); i2++) {
                    z5a z5aVar = (z5a) v5aVar.i3.get(i2);
                    for (int i3 = 0; i3 < z5aVar.P.size(); i3++) {
                        if (((h6a) z5aVar.P.get(i3)).b) {
                            ((h6a) z5aVar.P.get(i3)).b = false;
                            ((h6a) z5aVar.P.get(i3)).invalidate();
                            z5aVar.k();
                        }
                    }
                }
                v5aVar.invalidate();
                for (int i4 = 0; i4 < l5aVar.i3.size(); i4++) {
                    z5a z5aVar2 = (z5a) l5aVar.i3.get(i4);
                    for (int i5 = 0; i5 < z5aVar2.P.size(); i5++) {
                        if (((h6a) z5aVar2.P.get(i5)).b) {
                            ((h6a) z5aVar2.P.get(i5)).b = false;
                            ((h6a) z5aVar2.P.get(i5)).invalidate();
                            z5aVar2.k();
                        }
                    }
                }
                l5aVar.invalidate();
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
        vva vvaVar;
        boolean z4;
        z63 z63Var = this.m;
        byte b = this.z;
        eu euVar = this.c;
        int[] iArr = this.B;
        c73 c73Var = this.a;
        RectF rectF = this.f;
        r99 r99Var = this.n;
        rectF.set(r99Var.x);
        this.e = r99Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            r99Var.getLocationOnScreen(iArr);
        }
        euVar.getLocationOnScreen(iArr2);
        float topOffset = r99Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - ol.M(44.0f)) - ol.M(52.0f)) - (z63Var.P0 ? ol.M(26.0f) : 0));
        if (r99Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - ol.M(12.0f);
        }
        if (c73Var.getMeasuredHeight() + topOffset > euVar.getMeasuredHeight() - ol.M(32.0f)) {
            topOffset = (euVar.getMeasuredHeight() - ol.M(32.0f)) - c73Var.getMeasuredHeight();
        }
        if (topOffset < ol.M(16.0f)) {
            topOffset = ol.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            c73Var.setTranslationX(((euVar.getMeasuredWidth() - c73Var.getMeasuredWidth()) / 2.0f) - ol.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - ol.M(18.0f));
                r18 = z5;
            } else {
                c73Var.setTranslationX((iArr[0] - iArr2[0]) - ol.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            c73Var.setTranslationY(topOffset);
        } else {
            this.u = c73Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - c73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - c73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        r99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (mka.o() < 2 || !gc6.e(8200)) ? false : r18;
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
        z63Var.setEnterAnimationInProgress(z3);
        z63Var.e0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            vvaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            vva vvaVar2 = new vva();
            vvaVar2.a = 0;
            vvaVar2.b = 0;
            vvaVar2.setFloatValues(fArr);
            vvaVar = vvaVar2;
        }
        this.y = vvaVar;
        vvaVar.addUpdateListener(new a30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new y7((byte) 27, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(j63.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                z00.o(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(j63.f);
            }
        }
        c73Var.invalidate();
        h(true);
        if (z) {
            r99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            be2 be2Var = new be2(valueAnimator3, (byte) 24);
            mm5.f = this.x;
            mm5.e = true;
            mm5.g = false;
            if (mm5.d) {
                mm5.d = false;
            }
            mm5.c = be2Var;
        } else {
            r99Var.P0 = true;
            r99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = mm5.a;
        py2 py2Var = cr5.z().p;
        if (((CountDownLatch) py2Var.c) == null) {
            z4 = true;
            py2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        mm5.b = z4;
        mm5.e = false;
        mm5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        r99 r99Var = this.n;
        if (r99Var != null) {
            ValueAnimator valueAnimator = r99Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            r99Var.C0 = 0.0f;
            eu euVar = r99Var.T;
            if (euVar != null) {
                euVar.invalidate();
            }
            r99Var.invalidate();
        }
        t31.e();
        this.r = true;
        ol.u1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof bw1) {
                ((bw1) eVar).ia(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        t31.e();
        this.r = true;
        eu euVar = this.c;
        ol.u1(euVar);
        euVar.animate().alpha(0.0f).setDuration(150L).setListener(new b73(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof bw1) {
                ((bw1) eVar).ia(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            es7.e().k(es7.k1, 7);
        }
        ol.d3(new x63(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        z63 z63Var = this.m;
        z63Var.i0.setLayerType(i, null);
        z63Var.g0.setLayerType(i, null);
        if (!this.x) {
            z63Var.f0.setLayerType(i, null);
            z63Var.e0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(z63Var.e0.b.getChildCount(), 16); i2++) {
                z63Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            z63 z63Var = this.m;
            v5a v5aVar = z63Var.i0;
            v5a v5aVar2 = z63Var.i0;
            if (i >= v5aVar.getChildCount()) {
                return;
            }
            if (v5aVar2.getChildAt(i) instanceof h6a) {
                h6a h6aVar = (h6a) v5aVar2.getChildAt(i);
                if (h6aVar.y != null) {
                    h6aVar.b = false;
                    h6aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        z63 z63Var = this.m;
        float y = z63Var.getY();
        s5a s5aVar = z63Var.b0;
        float y2 = s5aVar.getY() + y;
        v5a v5aVar = z63Var.i0;
        int y3 = (int) (v5aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = v5aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = v5aVar.getChildAt(i);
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
        int y4 = (int) (z63Var.e0.getY() + s5aVar.getY() + z63Var.getY());
        for (int i2 = 0; i2 < z63Var.e0.b.getChildCount(); i2++) {
            View childAt2 = z63Var.e0.b.getChildAt(i2);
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
            z63Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new sk(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new cx((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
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
        z63 z63Var = this.m;
        z63Var.g0.setAlpha(this.j);
        z63Var.i0.setAlpha(this.j);
        z63Var.j0.setAlpha(this.j);
        z63Var.e0.setAlpha(this.j);
        z63Var.f0.setAlpha(this.j);
    }

    public final void l() {
        z63 z63Var = this.m;
        s5a s5aVar = z63Var.b0;
        s5a s5aVar2 = z63Var.b0;
        boolean z = this.x;
        c73 c73Var = this.a;
        s5aVar.setTranslationX(z ? 0.0f : c73Var.f);
        s5aVar2.setTranslationY(c73Var.h);
        s5aVar2.setPivotX(c73Var.r);
        s5aVar2.setPivotY(c73Var.s);
        s5aVar2.setScaleX(c73Var.n);
        s5aVar2.setScaleY(c73Var.n);
    }
}
