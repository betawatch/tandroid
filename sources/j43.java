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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j43 {
    public zm0 A;
    public boolean D;
    public final i43 a;
    public final WindowManager b;
    public final ey9 c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final wh1 m;
    public final o59 n;
    public final ArrayList p;
    public xs8 q;
    public boolean r;
    public final e s;
    public final ave t;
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
    public j43(int i, e eVar, ArrayList arrayList, HashSet hashSet, o59 o59Var, ave aveVar, boolean z) {
        int i2;
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = aveVar;
        Context context = eVar != null ? eVar.getContext() : o59Var.getContext();
        ey9 ey9Var = new ey9(this, context);
        this.c = ey9Var;
        ey9Var.setOnClickListener(new x71(this, (byte) 26));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        i43 i43Var = new i43(this, context);
        this.a = i43Var;
        boolean z3 = z2;
        wh1 wh1Var = new wh1(this, eVar, context, o59Var.getWindowType(), i != 1, aveVar, o59Var, eVar);
        this.m = wh1Var;
        wh1Var.setOutlineProvider(new g43(this));
        wh1Var.setClipToOutline(true);
        boolean z4 = o59Var.k1;
        boolean z5 = o59Var.l1;
        if (wh1Var.P1 != z4) {
            wh1Var.P1 = z4;
            wh1Var.Q1 = z5;
            c0a c0aVar = wh1Var.l0;
            if (c0aVar != null) {
                c0aVar.invalidate();
            }
            tz9 tz9Var = wh1Var.m0;
            if (tz9Var != null) {
                tz9Var.invalidate();
            }
        }
        wh1Var.setOnLongPressedListener(new pk6(o59Var, (byte) 25));
        wh1Var.setOnRecentClearedListener(new hjh((byte) 17));
        wh1Var.setRecentReactions(arrayList);
        wh1Var.setSelectedReactions((HashSet<a69>) hashSet);
        wh1Var.setDrawBackground(false);
        wh1Var.q(null);
        i43Var.addView(wh1Var, f2i.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            i43Var.setClipChildren(false);
            i43Var.setClipToPadding(false);
            ey9Var.setClipChildren(false);
            ey9Var.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        float f = i2;
        ey9Var.addView(i43Var, f2i.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        ey9Var.setClipChildren(false);
        if (i == 1 || (o59Var.getDelegate() != null && o59Var.getDelegate().e1())) {
            wh1Var.setBackgroundDelegate(new i72((Object) this, (Object) o59Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) o59Var.getParent()).addView(ey9Var);
        } else {
            WindowManager.LayoutParams b2 = b(false);
            WindowManager windowManager = pm.X(context).getWindowManager();
            this.b = windowManager;
            pm.x3(windowManager, ey9Var, b2);
            windowManager.addView(ey9Var, b2);
        }
        this.n = o59Var;
        o59Var.setOnSwitchedToLoopView(new e43(this, b));
        o59Var.g1 = true;
        o59Var.invalidate();
        pm.i3(new mu2((Object) this, (Object) o59Var, (byte) 22), 50L);
        if (i != 5) {
            jq7.e().k(jq7.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof n0a) {
            ((n0a) view).setAnimatedScale(f);
        } else if (view instanceof ez3) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            ek5.a();
            this.C.e();
            wh1 wh1Var = this.m;
            wh1Var.setEnterAnimationInProgress(false);
            c0a c0aVar = wh1Var.l0;
            if (z) {
                wh1Var.h0.m(false);
                c0aVar.invalidate();
                c0aVar.n1();
                wh1Var.j0.a();
                wh1Var.sendAccessibilityEvent(32);
                o59 o59Var = this.n;
                o59Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= c0aVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (c0aVar.getChildAt(i) instanceof n0a) {
                            view = c0aVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    wh1Var.performAccessibilityAction(64, null);
                }
                if (o59Var.getPullingLeftProgress() > 0.0f) {
                    o59Var.S0 = false;
                    ValueAnimator valueAnimator = o59Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    o59Var.F0 = 0.0f;
                    ey9 ey9Var = o59Var.W;
                    if (ey9Var != null) {
                        ey9Var.invalidate();
                    }
                    o59Var.invalidate();
                } else {
                    o59Var.S0 = true;
                    ValueAnimator valueAnimator2 = o59Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    o59Var.F0 = 0.0f;
                    ey9 ey9Var2 = o59Var.W;
                    if (ey9Var2 != null) {
                        ey9Var2.invalidate();
                    }
                    o59Var.invalidate();
                }
                tz9 tz9Var = wh1Var.m0;
                for (int i2 = 0; i2 < c0aVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) c0aVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((n0a) arrayList.get(i3)).b) {
                            ((n0a) arrayList.get(i3)).b = false;
                            ((n0a) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                c0aVar.invalidate();
                for (int i4 = 0; i4 < tz9Var.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) tz9Var.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((n0a) arrayList2.get(i5)).b) {
                            ((n0a) arrayList2.get(i5)).b = false;
                            ((n0a) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                tz9Var.invalidate();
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
        moa moaVar;
        boolean z4;
        wh1 wh1Var = this.m;
        byte b = this.z;
        ey9 ey9Var = this.c;
        int[] iArr = this.B;
        i43 i43Var = this.a;
        RectF rectF = this.f;
        o59 o59Var = this.n;
        rectF.set(o59Var.x);
        this.e = o59Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            o59Var.getLocationOnScreen(iArr);
        }
        ey9Var.getLocationOnScreen(iArr2);
        float topOffset = o59Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - pm.M(44.0f)) - pm.M(52.0f)) - (wh1Var.S0 ? pm.M(26.0f) : 0));
        if (o59Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - pm.M(12.0f);
        }
        if (i43Var.getMeasuredHeight() + topOffset > ey9Var.getMeasuredHeight() - pm.M(32.0f)) {
            topOffset = (ey9Var.getMeasuredHeight() - pm.M(32.0f)) - i43Var.getMeasuredHeight();
        }
        if (topOffset < pm.M(16.0f)) {
            topOffset = pm.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            i43Var.setTranslationX(((ey9Var.getMeasuredWidth() - i43Var.getMeasuredWidth()) / 2.0f) - pm.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                i43Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(18.0f));
                r18 = z5;
            } else {
                i43Var.setTranslationX((iArr[0] - iArr2[0]) - pm.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            i43Var.setTranslationY(topOffset);
        } else {
            this.u = i43Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - i43Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - i43Var.getY();
        this.h = y;
        rectF.offset(x, y);
        o59Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (yda.o() < 2 || !a3i.e(8200)) ? false : r18;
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
        wh1Var.setEnterAnimationInProgress(z3);
        wh1Var.h0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            moaVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            moa moaVar2 = new moa();
            moaVar2.a = 0;
            moaVar2.b = 0;
            moaVar2.setFloatValues(fArr);
            moaVar = moaVar2;
        }
        this.y = moaVar;
        moaVar.addUpdateListener(new y30(this, z, (byte) 3));
        if (!z) {
            i();
        }
        byte b2 = 26;
        this.y.addListener(new a8(this, z, b2));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(q33.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                b50.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(q33.f);
            }
        }
        i43Var.invalidate();
        h(true);
        if (z) {
            o59Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            w82 w82Var = new w82(valueAnimator3, b2);
            ek5.f = this.x;
            ek5.e = true;
            ek5.g = false;
            if (ek5.d) {
                ek5.d = false;
            }
            ek5.c = w82Var;
        } else {
            o59Var.S0 = true;
            o59Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = ek5.a;
        bw2 bw2Var = uo5.z().p;
        if (((CountDownLatch) bw2Var.c) == null) {
            z4 = true;
            bw2Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        ek5.b = z4;
        ek5.e = false;
        ek5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        o59 o59Var = this.n;
        if (o59Var != null) {
            ValueAnimator valueAnimator = o59Var.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            o59Var.F0 = 0.0f;
            ey9 ey9Var = o59Var.W;
            if (ey9Var != null) {
                ey9Var.invalidate();
            }
            o59Var.invalidate();
        }
        w31.e();
        this.r = true;
        pm.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof ku1) {
                ((ku1) eVar).ta(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        w31.e();
        this.r = true;
        ey9 ey9Var = this.c;
        pm.x1(ey9Var);
        ey9Var.animate().alpha(0.0f).setDuration(150L).setListener(new h43(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof ku1) {
                ((ku1) eVar).ta(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            jq7.e().k(jq7.m1, 7);
        }
        pm.h3(new e43(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        wh1 wh1Var = this.m;
        wh1Var.l0.setLayerType(i, null);
        wh1Var.j0.setLayerType(i, null);
        if (!this.x) {
            wh1Var.i0.setLayerType(i, null);
            wh1Var.h0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(wh1Var.h0.b.getChildCount(), 16); i2++) {
                wh1Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            wh1 wh1Var = this.m;
            c0a c0aVar = wh1Var.l0;
            c0a c0aVar2 = wh1Var.l0;
            if (i >= c0aVar.getChildCount()) {
                return;
            }
            if (c0aVar2.getChildAt(i) instanceof n0a) {
                n0a n0aVar = (n0a) c0aVar2.getChildAt(i);
                if (n0aVar.x != null) {
                    n0aVar.b = false;
                    n0aVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        wh1 wh1Var = this.m;
        float y = wh1Var.getY();
        zz9 zz9Var = wh1Var.e0;
        float y2 = zz9Var.getY() + y;
        c0a c0aVar = wh1Var.l0;
        int y3 = (int) (c0aVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = c0aVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = c0aVar.getChildAt(i);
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
        int y4 = (int) (wh1Var.h0.getY() + zz9Var.getY() + wh1Var.getY());
        for (int i2 = 0; i2 < wh1Var.h0.b.getChildCount(); i2++) {
            View childAt2 = wh1Var.h0.b.getChildAt(i2);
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
            wh1Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new ux((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q33.h);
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
        wh1 wh1Var = this.m;
        wh1Var.j0.setAlpha(this.j);
        wh1Var.l0.setAlpha(this.j);
        wh1Var.m0.setAlpha(this.j);
        wh1Var.h0.setAlpha(this.j);
        wh1Var.i0.setAlpha(this.j);
    }

    public final void l() {
        wh1 wh1Var = this.m;
        zz9 zz9Var = wh1Var.e0;
        zz9 zz9Var2 = wh1Var.e0;
        boolean z = this.x;
        i43 i43Var = this.a;
        zz9Var.setTranslationX(z ? 0.0f : i43Var.f);
        zz9Var2.setTranslationY(i43Var.h);
        zz9Var2.setPivotX(i43Var.r);
        zz9Var2.setPivotY(i43Var.s);
        zz9Var2.setScaleX(i43Var.n);
        zz9Var2.setScaleY(i43Var.n);
    }
}
