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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u73 {
    public qm0 A;
    public boolean D;
    public final t73 a;
    public final WindowManager b;
    public final k9a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final q73 m;
    public final hf9 n;
    public final ArrayList p;
    public j69 q;
    public boolean r;
    public final e s;
    public final k0c t;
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
    public u73(int i, e eVar, ArrayList arrayList, HashSet hashSet, hf9 hf9Var, k0c k0cVar, boolean z) {
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = k0cVar;
        Context context = eVar != null ? eVar.getContext() : hf9Var.getContext();
        k9a k9aVar = new k9a(this, context);
        this.c = k9aVar;
        k9aVar.setOnClickListener(new u81(this, (byte) 25));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        t73 t73Var = new t73(this, context);
        this.a = t73Var;
        boolean z3 = z2;
        q73 q73Var = new q73(this, eVar, context, hf9Var.getWindowType(), i != 1, k0cVar, hf9Var, eVar);
        this.m = q73Var;
        q73Var.setOutlineProvider(new r73(this));
        q73Var.setClipToOutline(true);
        boolean z4 = hf9Var.h1;
        boolean z5 = hf9Var.i1;
        if (q73Var.M1 != z4) {
            q73Var.M1 = z4;
            q73Var.N1 = z5;
            gba gbaVar = q73Var.i0;
            if (gbaVar != null) {
                gbaVar.invalidate();
            }
            waa waaVar = q73Var.j0;
            if (waaVar != null) {
                waaVar.invalidate();
            }
        }
        byte b2 = 20;
        q73Var.setOnLongPressedListener(new cq6(hf9Var, b2));
        byte b3 = 16;
        q73Var.setOnRecentClearedListener(new qof(b3));
        q73Var.setRecentReactions(arrayList);
        q73Var.setSelectedReactions((HashSet<vf9>) hashSet);
        q73Var.setDrawBackground(false);
        q73Var.q(null);
        t73Var.addView(q73Var, n6f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            t73Var.setClipChildren(false);
            t73Var.setClipToPadding(false);
            k9aVar.setClipChildren(false);
            k9aVar.setClipToPadding(false);
            b3 = 2;
        }
        float f = b3;
        k9aVar.addView(t73Var, n6f.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        k9aVar.setClipChildren(false);
        if (i == 1 || (hf9Var.getDelegate() != null && hf9Var.getDelegate().B())) {
            q73Var.setBackgroundDelegate(new g92((Object) this, (Object) hf9Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) hf9Var.getParent()).addView(k9aVar);
        } else {
            WindowManager.LayoutParams b4 = b(false);
            WindowManager windowManager = bm.X(context).getWindowManager();
            this.b = windowManager;
            bm.w3(windowManager, k9aVar, b4);
            windowManager.addView(k9aVar, b4);
        }
        this.n = hf9Var;
        hf9Var.setOnSwitchedToLoopView(new o73(this, b));
        hf9Var.d1 = true;
        hf9Var.invalidate();
        bm.h3(new qy2(this, hf9Var, b2), 50L);
        if (i != 5) {
            xw7.e().k(xw7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof sba) {
            ((sba) view).setAnimatedScale(f);
        } else if (view instanceof u14) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            op5.a();
            this.C.e();
            q73 q73Var = this.m;
            q73Var.setEnterAnimationInProgress(false);
            gba gbaVar = q73Var.i0;
            if (z) {
                q73Var.e0.m(false);
                gbaVar.invalidate();
                gbaVar.n1();
                q73Var.g0.a();
                q73Var.sendAccessibilityEvent(32);
                hf9 hf9Var = this.n;
                hf9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= gbaVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (gbaVar.getChildAt(i) instanceof sba) {
                            view = gbaVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    q73Var.performAccessibilityAction(64, null);
                }
                if (hf9Var.getPullingLeftProgress() > 0.0f) {
                    hf9Var.P0 = false;
                    ValueAnimator valueAnimator = hf9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    hf9Var.C0 = 0.0f;
                    k9a k9aVar = hf9Var.T;
                    if (k9aVar != null) {
                        k9aVar.invalidate();
                    }
                    hf9Var.invalidate();
                } else {
                    hf9Var.P0 = true;
                    ValueAnimator valueAnimator2 = hf9Var.z0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    hf9Var.C0 = 0.0f;
                    k9a k9aVar2 = hf9Var.T;
                    if (k9aVar2 != null) {
                        k9aVar2.invalidate();
                    }
                    hf9Var.invalidate();
                }
                waa waaVar = q73Var.j0;
                for (int i2 = 0; i2 < gbaVar.f3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) gbaVar.f3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((sba) arrayList.get(i3)).b) {
                            ((sba) arrayList.get(i3)).b = false;
                            ((sba) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                gbaVar.invalidate();
                for (int i4 = 0; i4 < waaVar.f3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) waaVar.f3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((sba) arrayList2.get(i5)).b) {
                            ((sba) arrayList2.get(i5)).b = false;
                            ((sba) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                waaVar.invalidate();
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
        t1b t1bVar;
        boolean z4;
        q73 q73Var = this.m;
        byte b = this.z;
        k9a k9aVar = this.c;
        int[] iArr = this.B;
        t73 t73Var = this.a;
        RectF rectF = this.f;
        hf9 hf9Var = this.n;
        rectF.set(hf9Var.x);
        this.e = hf9Var.E;
        int[] iArr2 = new int[2];
        if (z) {
            hf9Var.getLocationOnScreen(iArr);
        }
        k9aVar.getLocationOnScreen(iArr2);
        float topOffset = hf9Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - bm.M(44.0f)) - bm.M(52.0f)) - (q73Var.P0 ? bm.M(26.0f) : 0));
        if (hf9Var.G0) {
            topOffset = (iArr[1] - iArr2[1]) - bm.M(12.0f);
        }
        if (t73Var.getMeasuredHeight() + topOffset > k9aVar.getMeasuredHeight() - bm.M(32.0f)) {
            topOffset = (k9aVar.getMeasuredHeight() - bm.M(32.0f)) - t73Var.getMeasuredHeight();
        }
        if (topOffset < bm.M(16.0f)) {
            topOffset = bm.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            t73Var.setTranslationX(((k9aVar.getMeasuredWidth() - t73Var.getMeasuredWidth()) / 2.0f) - bm.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                t73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(18.0f));
                r18 = z5;
            } else {
                t73Var.setTranslationX((iArr[0] - iArr2[0]) - bm.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            t73Var.setTranslationY(topOffset);
        } else {
            this.u = t73Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - t73Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - t73Var.getY();
        this.h = y;
        rectF.offset(x, y);
        hf9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (hqa.o() < 2 || !nf6.e(8200)) ? false : r18;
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
        q73Var.setEnterAnimationInProgress(z3);
        q73Var.e0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            t1bVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            t1b t1bVar2 = new t1b();
            t1bVar2.a = 0;
            t1bVar2.b = 0;
            t1bVar2.setFloatValues(fArr);
            t1bVar = t1bVar2;
        }
        this.y = t1bVar;
        t1bVar.addUpdateListener(new k30((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 26, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(a73.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                o40.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(a73.f);
            }
        }
        t73Var.invalidate();
        h(true);
        if (z) {
            hf9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            pe2 pe2Var = new pe2(valueAnimator3, (byte) 24);
            op5.f = this.x;
            op5.e = true;
            op5.g = false;
            if (op5.d) {
                op5.d = false;
            }
            op5.c = pe2Var;
        } else {
            hf9Var.P0 = true;
            hf9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = op5.a;
        gz2 gz2Var = fu5.z().p;
        if (((CountDownLatch) gz2Var.c) == null) {
            z4 = true;
            gz2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        op5.b = z4;
        op5.e = false;
        op5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        hf9 hf9Var = this.n;
        if (hf9Var != null) {
            ValueAnimator valueAnimator = hf9Var.z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            hf9Var.C0 = 0.0f;
            k9a k9aVar = hf9Var.T;
            if (k9aVar != null) {
                k9aVar.invalidate();
            }
            hf9Var.invalidate();
        }
        b41.e();
        this.r = true;
        bm.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof zv1) {
                ((zv1) eVar).ha(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        b41.e();
        this.r = true;
        k9a k9aVar = this.c;
        bm.x1(k9aVar);
        k9aVar.animate().alpha(0.0f).setDuration(150L).setListener(new s73(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof zv1) {
                ((zv1) eVar).ha(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            xw7.e().k(xw7.m1, 7);
        }
        bm.g3(new o73(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        q73 q73Var = this.m;
        q73Var.i0.setLayerType(i, null);
        q73Var.g0.setLayerType(i, null);
        if (!this.x) {
            q73Var.f0.setLayerType(i, null);
            q73Var.e0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(q73Var.e0.b.getChildCount(), 16); i2++) {
                q73Var.e0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            q73 q73Var = this.m;
            gba gbaVar = q73Var.i0;
            gba gbaVar2 = q73Var.i0;
            if (i >= gbaVar.getChildCount()) {
                return;
            }
            if (gbaVar2.getChildAt(i) instanceof sba) {
                sba sbaVar = (sba) gbaVar2.getChildAt(i);
                if (sbaVar.x != null) {
                    sbaVar.b = false;
                    sbaVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        q73 q73Var = this.m;
        float y = q73Var.getY();
        dba dbaVar = q73Var.b0;
        float y2 = dbaVar.getY() + y;
        gba gbaVar = q73Var.i0;
        int y3 = (int) (gbaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = gbaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = gbaVar.getChildAt(i);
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
        int y4 = (int) (q73Var.e0.getY() + dbaVar.getY() + q73Var.getY());
        for (int i2 = 0; i2 < q73Var.e0.b.getChildCount(); i2++) {
            View childAt2 = q73Var.e0.b.getChildAt(i2);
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
            q73Var.l0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new nx((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(a73.h);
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
        q73 q73Var = this.m;
        q73Var.g0.setAlpha(this.j);
        q73Var.i0.setAlpha(this.j);
        q73Var.j0.setAlpha(this.j);
        q73Var.e0.setAlpha(this.j);
        q73Var.f0.setAlpha(this.j);
    }

    public final void l() {
        q73 q73Var = this.m;
        dba dbaVar = q73Var.b0;
        dba dbaVar2 = q73Var.b0;
        boolean z = this.x;
        t73 t73Var = this.a;
        dbaVar.setTranslationX(z ? 0.0f : t73Var.f);
        dbaVar2.setTranslationY(t73Var.h);
        dbaVar2.setPivotX(t73Var.r);
        dbaVar2.setPivotY(t73Var.s);
        dbaVar2.setScaleX(t73Var.n);
        dbaVar2.setScaleY(t73Var.n);
    }
}
