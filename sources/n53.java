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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n53 {
    public cn0 A;
    public boolean D;
    public final m53 a;
    public final WindowManager b;
    public final o2a c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final j53 m;
    public final c99 n;
    public final ArrayList p;
    public nv8 q;
    public boolean r;
    public final e s;
    public final wue t;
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
    public final ep C = new ep((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public n53(int i, e eVar, ArrayList arrayList, HashSet hashSet, c99 c99Var, wue wueVar, boolean z) {
        int i2;
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = wueVar;
        Context context = eVar != null ? eVar.getContext() : c99Var.getContext();
        o2a o2aVar = new o2a(this, context);
        this.c = o2aVar;
        o2aVar.setOnClickListener(new d81(this, (byte) 26));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        m53 m53Var = new m53(this, context);
        this.a = m53Var;
        boolean z3 = z2;
        j53 j53Var = new j53(this, eVar, context, c99Var.getWindowType(), i != 1, wueVar, c99Var, eVar);
        this.m = j53Var;
        j53Var.setOutlineProvider(new k53(this));
        j53Var.setClipToOutline(true);
        boolean z4 = c99Var.k1;
        boolean z5 = c99Var.l1;
        if (j53Var.P1 != z4) {
            j53Var.P1 = z4;
            j53Var.Q1 = z5;
            n4a n4aVar = j53Var.l0;
            if (n4aVar != null) {
                n4aVar.invalidate();
            }
            d4a d4aVar = j53Var.m0;
            if (d4aVar != null) {
                d4aVar.invalidate();
            }
        }
        j53Var.setOnLongPressedListener(new jt2((Object) c99Var, (byte) 28));
        j53Var.setOnRecentClearedListener(new ojh((byte) 17));
        j53Var.setRecentReactions(arrayList);
        j53Var.setSelectedReactions((HashSet<p99>) hashSet);
        j53Var.setDrawBackground(false);
        j53Var.q(null);
        m53Var.addView(j53Var, g2i.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            m53Var.setClipChildren(false);
            m53Var.setClipToPadding(false);
            o2aVar.setClipChildren(false);
            o2aVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        float f = i2;
        o2aVar.addView(m53Var, g2i.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        o2aVar.setClipChildren(false);
        if (i == 1 || (c99Var.getDelegate() != null && c99Var.getDelegate().O1())) {
            j53Var.setBackgroundDelegate(new y72((Object) this, (Object) c99Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) c99Var.getParent()).addView(o2aVar);
        } else {
            WindowManager.LayoutParams b2 = b(false);
            WindowManager windowManager = pm.X(context).getWindowManager();
            this.b = windowManager;
            pm.x3(windowManager, o2aVar, b2);
            windowManager.addView(o2aVar, b2);
        }
        this.n = c99Var;
        c99Var.setOnSwitchedToLoopView(new h53(this, b));
        c99Var.g1 = true;
        c99Var.invalidate();
        pm.i3(new kv2((Object) this, (Object) c99Var, (byte) 22), 50L);
        if (i != 5) {
            ws7.e().k(ws7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof z4a) {
            ((z4a) view).setAnimatedScale(f);
        } else if (view instanceof u04) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            cm5.a();
            this.C.e();
            j53 j53Var = this.m;
            j53Var.setEnterAnimationInProgress(false);
            n4a n4aVar = j53Var.l0;
            if (z) {
                j53Var.h0.m(false);
                n4aVar.invalidate();
                n4aVar.n1();
                j53Var.j0.a();
                j53Var.sendAccessibilityEvent(32);
                c99 c99Var = this.n;
                c99Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= n4aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (n4aVar.getChildAt(i) instanceof z4a) {
                            view = n4aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    j53Var.performAccessibilityAction(64, null);
                }
                if (c99Var.getPullingLeftProgress() > 0.0f) {
                    c99Var.S0 = false;
                    ValueAnimator valueAnimator = c99Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    c99Var.F0 = 0.0f;
                    o2a o2aVar = c99Var.W;
                    if (o2aVar != null) {
                        o2aVar.invalidate();
                    }
                    c99Var.invalidate();
                } else {
                    c99Var.S0 = true;
                    ValueAnimator valueAnimator2 = c99Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    c99Var.F0 = 0.0f;
                    o2a o2aVar2 = c99Var.W;
                    if (o2aVar2 != null) {
                        o2aVar2.invalidate();
                    }
                    c99Var.invalidate();
                }
                d4a d4aVar = j53Var.m0;
                for (int i2 = 0; i2 < n4aVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) n4aVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((z4a) arrayList.get(i3)).b) {
                            ((z4a) arrayList.get(i3)).b = false;
                            ((z4a) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                n4aVar.invalidate();
                for (int i4 = 0; i4 < d4aVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) d4aVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((z4a) arrayList2.get(i5)).b) {
                            ((z4a) arrayList2.get(i5)).b = false;
                            ((z4a) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                d4aVar.invalidate();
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
        ita itaVar;
        boolean z4;
        j53 j53Var = this.m;
        byte b = this.z;
        o2a o2aVar = this.c;
        int[] iArr = this.B;
        m53 m53Var = this.a;
        RectF rectF = this.f;
        c99 c99Var = this.n;
        rectF.set(c99Var.x);
        this.e = c99Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            c99Var.getLocationOnScreen(iArr);
        }
        o2aVar.getLocationOnScreen(iArr2);
        float topOffset = c99Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - pm.M(44.0f)) - pm.M(52.0f)) - (j53Var.S0 ? pm.M(26.0f) : 0));
        if (c99Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - pm.M(12.0f);
        }
        if (m53Var.getMeasuredHeight() + topOffset > o2aVar.getMeasuredHeight() - pm.M(32.0f)) {
            topOffset = (o2aVar.getMeasuredHeight() - pm.M(32.0f)) - m53Var.getMeasuredHeight();
        }
        if (topOffset < pm.M(16.0f)) {
            topOffset = pm.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            m53Var.setTranslationX(((o2aVar.getMeasuredWidth() - m53Var.getMeasuredWidth()) / 2.0f) - pm.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(18.0f));
                r18 = z5;
            } else {
                m53Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            m53Var.setTranslationY(topOffset);
        } else {
            this.u = m53Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - m53Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - m53Var.getY();
        this.h = y;
        rectF.offset(x, y);
        c99Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (oia.o() < 2 || !a3i.e(8200)) ? false : r18;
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
        j53Var.setEnterAnimationInProgress(z3);
        j53Var.h0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            itaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            ita itaVar2 = new ita();
            itaVar2.a = 0;
            itaVar2.b = 0;
            itaVar2.setFloatValues(fArr);
            itaVar = itaVar2;
        }
        this.y = itaVar;
        itaVar.addUpdateListener(new z30(this, z, (byte) 3));
        if (!z) {
            i();
        }
        byte b2 = 26;
        this.y.addListener(new a8(this, z, b2));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(t43.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                c50.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(t43.f);
            }
        }
        m53Var.invalidate();
        h(true);
        if (z) {
            c99Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            p92 p92Var = new p92(valueAnimator3, b2);
            cm5.f = this.x;
            cm5.e = true;
            cm5.g = false;
            if (cm5.d) {
                cm5.d = false;
            }
            cm5.c = p92Var;
        } else {
            c99Var.S0 = true;
            c99Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = cm5.a;
        ax2 ax2Var = sq5.z().p;
        if (((CountDownLatch) ax2Var.c) == null) {
            z4 = true;
            ax2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        cm5.b = z4;
        cm5.e = false;
        cm5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        c99 c99Var = this.n;
        if (c99Var != null) {
            ValueAnimator valueAnimator = c99Var.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c99Var.F0 = 0.0f;
            o2a o2aVar = c99Var.W;
            if (o2aVar != null) {
                o2aVar.invalidate();
            }
            c99Var.invalidate();
        }
        c41.e();
        this.r = true;
        pm.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof wu1) {
                ((wu1) eVar).ta(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        c41.e();
        this.r = true;
        o2a o2aVar = this.c;
        pm.x1(o2aVar);
        o2aVar.animate().alpha(0.0f).setDuration(150L).setListener(new l53(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof wu1) {
                ((wu1) eVar).ta(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            ws7.e().k(ws7.m1, 7);
        }
        pm.h3(new h53(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        j53 j53Var = this.m;
        j53Var.l0.setLayerType(i, null);
        j53Var.j0.setLayerType(i, null);
        if (!this.x) {
            j53Var.i0.setLayerType(i, null);
            j53Var.h0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(j53Var.h0.b.getChildCount(), 16); i2++) {
                j53Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            j53 j53Var = this.m;
            n4a n4aVar = j53Var.l0;
            n4a n4aVar2 = j53Var.l0;
            if (i >= n4aVar.getChildCount()) {
                return;
            }
            if (n4aVar2.getChildAt(i) instanceof z4a) {
                z4a z4aVar = (z4a) n4aVar2.getChildAt(i);
                if (z4aVar.x != null) {
                    z4aVar.b = false;
                    z4aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        j53 j53Var = this.m;
        float y = j53Var.getY();
        k4a k4aVar = j53Var.e0;
        float y2 = k4aVar.getY() + y;
        n4a n4aVar = j53Var.l0;
        int y3 = (int) (n4aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = n4aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = n4aVar.getChildAt(i);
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
        int y4 = (int) (j53Var.h0.getY() + k4aVar.getY() + j53Var.getY());
        for (int i2 = 0; i2 < j53Var.h0.b.getChildCount(); i2++) {
            View childAt2 = j53Var.h0.b.getChildAt(i2);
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
            j53Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new ux((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t43.h);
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
        j53 j53Var = this.m;
        j53Var.j0.setAlpha(this.j);
        j53Var.l0.setAlpha(this.j);
        j53Var.m0.setAlpha(this.j);
        j53Var.h0.setAlpha(this.j);
        j53Var.i0.setAlpha(this.j);
    }

    public final void l() {
        j53 j53Var = this.m;
        k4a k4aVar = j53Var.e0;
        k4a k4aVar2 = j53Var.e0;
        boolean z = this.x;
        m53 m53Var = this.a;
        k4aVar.setTranslationX(z ? 0.0f : m53Var.f);
        k4aVar2.setTranslationY(m53Var.h);
        k4aVar2.setPivotX(m53Var.r);
        k4aVar2.setPivotY(m53Var.s);
        k4aVar2.setScaleX(m53Var.n);
        k4aVar2.setScaleY(m53Var.n);
    }
}
