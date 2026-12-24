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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ga3 {
    public io0 A;
    public boolean D;
    public final fa3 a;
    public final WindowManager b;
    public final wga c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final ca3 m;
    public final bm9 n;
    public final ArrayList p;
    public h99 q;
    public boolean r;
    public final e s;
    public final h8c t;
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
    public final rp C = new rp((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public ga3(int i, e eVar, ArrayList arrayList, HashSet hashSet, bm9 bm9Var, h8c h8cVar, boolean z) {
        int i2;
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = h8cVar;
        Context context = eVar != null ? eVar.getContext() : bm9Var.getContext();
        wga wgaVar = new wga(this, context);
        this.c = wgaVar;
        wgaVar.setOnClickListener(new z91(this, (byte) 26));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        fa3 fa3Var = new fa3(this, context);
        this.a = fa3Var;
        boolean z3 = z2;
        ca3 ca3Var = new ca3(this, eVar, context, bm9Var.getWindowType(), i != 1, h8cVar, bm9Var, eVar);
        this.m = ca3Var;
        ca3Var.setOutlineProvider(new da3(this));
        ca3Var.setClipToOutline(true);
        boolean z4 = bm9Var.k1;
        boolean z5 = bm9Var.l1;
        if (ca3Var.P1 != z4) {
            ca3Var.P1 = z4;
            ca3Var.Q1 = z5;
            via viaVar = ca3Var.l0;
            if (viaVar != null) {
                viaVar.invalidate();
            }
            kia kiaVar = ca3Var.m0;
            if (kiaVar != null) {
                kiaVar.invalidate();
            }
        }
        ca3Var.setOnLongPressedListener(new ew6(bm9Var));
        ca3Var.setOnRecentClearedListener(new bs5());
        ca3Var.setRecentReactions(arrayList);
        ca3Var.setSelectedReactions((HashSet<pm9>) hashSet);
        ca3Var.setDrawBackground(false);
        ca3Var.q(null);
        fa3Var.addView(ca3Var, mgf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            fa3Var.setClipChildren(false);
            fa3Var.setClipToPadding(false);
            wgaVar.setClipChildren(false);
            wgaVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        float f = i2;
        wgaVar.addView(fa3Var, mgf.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        wgaVar.setClipChildren(false);
        if (i == 1 || (bm9Var.getDelegate() != null && bm9Var.getDelegate().Q())) {
            ca3Var.setBackgroundDelegate(new lb2((Object) this, (Object) bm9Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) bm9Var.getParent()).addView(wgaVar);
        } else {
            WindowManager.LayoutParams b2 = b(false);
            WindowManager windowManager = cn.X(context).getWindowManager();
            this.b = windowManager;
            cn.w3(windowManager, wgaVar, b2);
            windowManager.addView(wgaVar, b2);
        }
        this.n = bm9Var;
        bm9Var.setOnSwitchedToLoopView(new aa3(this, b));
        bm9Var.g1 = true;
        bm9Var.invalidate();
        cn.h3(new a03((Object) this, (Object) bm9Var, (byte) 22), 50L);
        if (i != 5) {
            j38.e().k(j38.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof hja) {
            ((hja) view).setAnimatedScale(f);
        } else if (view instanceof x54) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            cv5.a();
            this.C.e();
            ca3 ca3Var = this.m;
            ca3Var.setEnterAnimationInProgress(false);
            via viaVar = ca3Var.l0;
            if (z) {
                ca3Var.h0.m(false);
                viaVar.invalidate();
                viaVar.n1();
                ca3Var.j0.a();
                ca3Var.sendAccessibilityEvent(32);
                bm9 bm9Var = this.n;
                bm9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= viaVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (viaVar.getChildAt(i) instanceof hja) {
                            view = viaVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    ca3Var.performAccessibilityAction(64, null);
                }
                if (bm9Var.getPullingLeftProgress() > 0.0f) {
                    bm9Var.S0 = false;
                    ValueAnimator valueAnimator = bm9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    bm9Var.F0 = 0.0f;
                    wga wgaVar = bm9Var.W;
                    if (wgaVar != null) {
                        wgaVar.invalidate();
                    }
                    bm9Var.invalidate();
                } else {
                    bm9Var.S0 = true;
                    ValueAnimator valueAnimator2 = bm9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    bm9Var.F0 = 0.0f;
                    wga wgaVar2 = bm9Var.W;
                    if (wgaVar2 != null) {
                        wgaVar2.invalidate();
                    }
                    bm9Var.invalidate();
                }
                kia kiaVar = ca3Var.m0;
                for (int i2 = 0; i2 < viaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) viaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((hja) arrayList.get(i3)).b) {
                            ((hja) arrayList.get(i3)).b = false;
                            ((hja) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                viaVar.invalidate();
                for (int i4 = 0; i4 < kiaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) kiaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((hja) arrayList2.get(i5)).b) {
                            ((hja) arrayList2.get(i5)).b = false;
                            ((hja) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                kiaVar.invalidate();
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
        o9b o9bVar;
        boolean z4;
        ca3 ca3Var = this.m;
        byte b = this.z;
        wga wgaVar = this.c;
        int[] iArr = this.B;
        fa3 fa3Var = this.a;
        RectF rectF = this.f;
        bm9 bm9Var = this.n;
        rectF.set(bm9Var.x);
        this.e = bm9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            bm9Var.getLocationOnScreen(iArr);
        }
        wgaVar.getLocationOnScreen(iArr2);
        float topOffset = bm9Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - cn.M(44.0f)) - cn.M(52.0f)) - (ca3Var.S0 ? cn.M(26.0f) : 0));
        if (bm9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - cn.M(12.0f);
        }
        if (fa3Var.getMeasuredHeight() + topOffset > wgaVar.getMeasuredHeight() - cn.M(32.0f)) {
            topOffset = (wgaVar.getMeasuredHeight() - cn.M(32.0f)) - fa3Var.getMeasuredHeight();
        }
        if (topOffset < cn.M(16.0f)) {
            topOffset = cn.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            fa3Var.setTranslationX(((wgaVar.getMeasuredWidth() - fa3Var.getMeasuredWidth()) / 2.0f) - cn.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                fa3Var.setTranslationX((iArr[0] - iArr2[0]) - cn.M(18.0f));
                r18 = z5;
            } else {
                fa3Var.setTranslationX((iArr[0] - iArr2[0]) - cn.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            fa3Var.setTranslationY(topOffset);
        } else {
            this.u = fa3Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - fa3Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - fa3Var.getY();
        this.h = y;
        rectF.offset(x, y);
        bm9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (yxa.o() < 2 || !ol6.e(8200)) ? false : r18;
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
        ca3Var.setEnterAnimationInProgress(z3);
        ca3Var.h0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            o9bVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            o9b o9bVar2 = new o9b();
            o9bVar2.a = 0;
            o9bVar2.b = 0;
            o9bVar2.setFloatValues(fArr);
            o9bVar = o9bVar2;
        }
        this.y = o9bVar;
        o9bVar.addUpdateListener(new v40((byte) 3, this, z));
        if (!z) {
            i();
        }
        this.y.addListener(new a8((byte) 26, (Object) this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(m93.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                y50.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(m93.f);
            }
        }
        fa3Var.invalidate();
        h(true);
        if (z) {
            bm9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            mg2 mg2Var = new mg2(valueAnimator3, (byte) 25);
            cv5.f = this.x;
            cv5.e = true;
            cv5.g = false;
            if (cv5.d) {
                cv5.d = false;
            }
            cv5.c = mg2Var;
        } else {
            bm9Var.S0 = true;
            bm9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = cv5.a;
        q13 q13Var = wz5.z().p;
        if (((CountDownLatch) q13Var.c) == null) {
            z4 = true;
            q13Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        cv5.b = z4;
        cv5.e = false;
        cv5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        bm9 bm9Var = this.n;
        if (bm9Var != null) {
            ValueAnimator valueAnimator = bm9Var.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            bm9Var.F0 = 0.0f;
            wga wgaVar = bm9Var.W;
            if (wgaVar != null) {
                wgaVar.invalidate();
            }
            bm9Var.invalidate();
        }
        w51.e();
        this.r = true;
        cn.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof yx1) {
                ((yx1) eVar).pa(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        w51.e();
        this.r = true;
        wga wgaVar = this.c;
        cn.x1(wgaVar);
        wgaVar.animate().alpha(0.0f).setDuration(150L).setListener(new ea3(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof yx1) {
                ((yx1) eVar).pa(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            j38.e().k(j38.m1, 7);
        }
        cn.g3(new aa3(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        ca3 ca3Var = this.m;
        ca3Var.l0.setLayerType(i, null);
        ca3Var.j0.setLayerType(i, null);
        if (!this.x) {
            ca3Var.i0.setLayerType(i, null);
            ca3Var.h0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(ca3Var.h0.b.getChildCount(), 16); i2++) {
                ca3Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            ca3 ca3Var = this.m;
            via viaVar = ca3Var.l0;
            via viaVar2 = ca3Var.l0;
            if (i >= viaVar.getChildCount()) {
                return;
            }
            if (viaVar2.getChildAt(i) instanceof hja) {
                hja hjaVar = (hja) viaVar2.getChildAt(i);
                if (hjaVar.x != null) {
                    hjaVar.b = false;
                    hjaVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        ca3 ca3Var = this.m;
        float y = ca3Var.getY();
        sia siaVar = ca3Var.e0;
        float y2 = siaVar.getY() + y;
        via viaVar = ca3Var.l0;
        int y3 = (int) (viaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = viaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = viaVar.getChildAt(i);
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
        int y4 = (int) (ca3Var.h0.getY() + siaVar.getY() + ca3Var.getY());
        for (int i2 = 0; i2 < ca3Var.h0.b.getChildCount(); i2++) {
            View childAt2 = ca3Var.h0.b.getChildAt(i2);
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
            ca3Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new qy((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(m93.h);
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
        ca3 ca3Var = this.m;
        ca3Var.j0.setAlpha(this.j);
        ca3Var.l0.setAlpha(this.j);
        ca3Var.m0.setAlpha(this.j);
        ca3Var.h0.setAlpha(this.j);
        ca3Var.i0.setAlpha(this.j);
    }

    public final void l() {
        ca3 ca3Var = this.m;
        sia siaVar = ca3Var.e0;
        sia siaVar2 = ca3Var.e0;
        boolean z = this.x;
        fa3 fa3Var = this.a;
        siaVar.setTranslationX(z ? 0.0f : fa3Var.f);
        siaVar2.setTranslationY(fa3Var.h);
        siaVar2.setPivotX(fa3Var.r);
        siaVar2.setPivotY(fa3Var.s);
        siaVar2.setScaleX(fa3Var.n);
        siaVar2.setScaleY(fa3Var.n);
    }
}
