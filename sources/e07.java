// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class e07 implements n67 {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object h;
    public Object n;
    public Object r;
    public final Object s;
    public Object w;

    public e07(l35 l35Var, g07 g07Var, xz6 xz6Var, int i, g07 g07Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(l35Var);
        this.h = g07Var;
        this.e = xz6Var;
        this.b = i;
        this.f = l35Var.d;
        this.n = g07Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        l35Var.a.postDelayed(new d07(this, (byte) 1), 15000L);
    }

    @Override // n67
    public final boolean a() {
        return false;
    }

    @Override // n67
    public final void b(kra kraVar, r7 r7Var) {
        boolean z = kraVar != null;
        if (this.c != z) {
            this.c = z;
            View view = (View) this.r;
            if (z) {
                this.b = view.getVisibility();
                ((View) this.r).setVisibility(4);
            } else if (view.getVisibility() == 4) {
                ((View) this.r).setVisibility(this.b);
            }
        }
    }

    @Override // n67
    public final boolean c(r7 r7Var, RectF rectF) {
        rectF.set(0.0f, 0.0f, ((View) this.r).getWidth(), ((View) this.r).getHeight());
        return true;
    }

    @Override // n67
    public final boolean d() {
        return false;
    }

    @Override // n67
    public final boolean e(r7 r7Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                xz6 xz6Var = (xz6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (xz6Var != null) {
                        xz6Var.h(0);
                        xz6Var.d();
                        break;
                    }
                }
                break;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                mc9 mc9Var = (mc9) obj;
                mc9Var.setVerticalScrollBarEnabled(true);
                mc9Var.W1 = false;
                sc9 adapter = mc9Var.getAdapter();
                if (adapter instanceof ob9) {
                    ((ob9) adapter).E();
                }
                this.h = null;
                int childCount = mc9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = mc9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof lo5) {
                        ((lo5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    @Override // n67
    public final boolean g() {
        return true;
    }

    @Override // n67
    public final int getButtonsGlassBackgroundColor() {
        mm0 mm0Var = (mm0) this.n;
        return mm0Var.a(mm0Var.e);
    }

    @Override // n67
    public final zl0 getButtonsGlassColorProvider() {
        return (mm0) this.n;
    }

    @Override // n67
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // n67
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // n67
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // n67
    public final zl0 getMenuGlassColorProvider() {
        return (mm0) this.n;
    }

    @Override // n67
    public final View getMenuHostView() {
        return (View) this.r;
    }

    @Override // n67
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // n67
    public final stb getMenuResourcesProvider() {
        return (stb) this.h;
    }

    @Override // n67
    public final int getMenuRise() {
        return 0;
    }

    @Override // n67
    public final View getMenuView() {
        return (View) this.r;
    }

    @Override // n67
    public final kra getOpenMenuOverlay() {
        if (this.c) {
            return (kra) this.e;
        }
        return null;
    }

    @Override // n67
    public final boolean h() {
        return false;
    }

    @Override // n67
    public final boolean i() {
        int[] iArr = (int[]) this.s;
        Rect rect = (Rect) this.w;
        View view = (View) this.r;
        if (view == null || this.d) {
            return false;
        }
        view.getLocationOnScreen(iArr);
        ((View) this.r).getWindowVisibleDisplayFrame(rect);
        return (((View) this.r).getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : pl.q.y / 2);
    }

    @Override // n67
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // n67
    public final hm0 k(kra kraVar) {
        hm0 c = ((dh0) this.f).d.c(kraVar, null, false);
        c.q((mm0) this.n);
        op8.r(c, pl.M(21.0f), 6.0f);
        return c;
    }

    @Override // n67
    public final boolean l() {
        return false;
    }

    public final void m() {
        wa1 wa1Var;
        g07 g07Var = (g07) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        i07.b();
        if (this.c || this.d) {
            return;
        }
        l35 l35Var = (l35) weakReference.get();
        if (l35Var == null || l35Var.g != this || ((wa1Var = (wa1) this.w) != null && wa1Var.isCancelled())) {
            f();
            return;
        }
        this.c = true;
        l35Var.g = null;
        l35 l35Var2 = (l35) weakReference.get();
        if (l35Var2 != null) {
            HashMap hashMap = l35Var2.b;
            if (l35Var2.d == g07Var) {
                Message obtainMessage = l35Var2.a.obtainMessage(es7.l4, g07Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                xz6 xz6Var = l35Var2.e;
                if (xz6Var != null) {
                    xz6Var.h(i);
                    l35Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (xz6 xz6Var2 : hashMap.values()) {
                        xz6Var2.h(i);
                        xz6Var2.d();
                    }
                    hashMap.clear();
                }
                l35Var2.e = null;
            }
        }
        l35 l35Var3 = (l35) weakReference.get();
        if (l35Var3 != null) {
            g07 g07Var2 = (g07) this.h;
            l35Var3.d = g07Var2;
            l35Var3.e = (xz6) this.e;
            g07 g07Var3 = (g07) this.n;
            i35 i35Var = l35Var3.a;
            if (g07Var3 == null) {
                Message obtainMessage2 = i35Var.obtainMessage(es7.k4, new r28(g07Var, g07Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = i35Var.obtainMessage(es7.m4, new r28(g07Var3, g07Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            l35Var3.b.clear();
            l35Var3.g();
            l35Var3.l();
            ArrayList arrayList = (ArrayList) this.r;
            if (arrayList != null) {
                l35Var3.d.n(arrayList);
            }
        }
    }

    public final void n(int i, int i2, boolean z) {
        o(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(int i, int i2, boolean z, boolean z2) {
        sc9 sc9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        w86 w86Var = (w86) this.f;
        mc9 mc9Var = (mc9) this.e;
        if (mc9Var.W1) {
            return;
        }
        if (mc9Var.getItemAnimator() != null) {
            if (z2) {
                xc9 itemAnimator = mc9Var.getItemAnimator();
                mb9 mb9Var = new mb9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(mb9Var);
                    return;
                }
                o(i, i2, z, false);
            } else if (mc9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            w86Var.h1(i, i2, z);
            return;
        }
        int childCount = mc9Var.getChildCount();
        if (childCount == 0 || mc9Var.getVisibility() != 0 || !ah7.e1().getBoolean("view_animations", true)) {
            w86Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        mc9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        sc9 adapter = mc9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = mc9Var.getChildAt(i3);
            arrayList.add(childAt);
            w86Var.getClass();
            sparseArray.put(ad9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                sc9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((bd9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        sc9Var = adapter;
                        i3++;
                        adapter = sc9Var;
                    } else {
                        sc9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    sc9Var = adapter;
                    j = ((bd9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof lo5) {
                ((lo5) childAt).b(true, true);
            }
            i3++;
            adapter = sc9Var;
        }
        sc9 sc9Var2 = adapter;
        mc9Var.G0();
        mc9Var.s0();
        ia iaVar = mc9Var.d;
        iaVar.l((ArrayList) iaVar.d);
        iaVar.l((ArrayList) iaVar.e);
        iaVar.b = 0;
        ej2 ej2Var = mc9Var.b;
        sc9 sc9Var3 = mc9Var.x;
        ej2Var.e(sc9Var3, sc9Var3);
        mc9Var.v0.f = true;
        mc9Var.e.j0();
        ej2Var.m();
        ob9 ob9Var = sc9Var2 instanceof ob9 ? (ob9) sc9Var2 : null;
        w86Var.h1(i, i2, z);
        if (sc9Var2 != null) {
            sc9Var2.f();
        }
        mc9Var.G0();
        mc9Var.setVerticalScrollBarEnabled(false);
        x3f x3fVar = (x3f) this.r;
        if (x3fVar != null) {
            x3fVar.c();
        }
        mc9Var.W1 = true;
        if (ob9Var != null) {
            ob9Var.c = true;
            ob9Var.d = false;
            ob9Var.e.clear();
            ob9Var.f.clear();
        }
        mc9Var.addOnLayoutChangeListener(new nb9(this, sc9Var2, arrayList, z3, ob9Var));
    }

    public void p(int i) {
        this.b = i;
    }

    @Override // n67
    public final void setMenuGlassFrostedProgress(float f) {
        a35 a35Var = ((dh0) this.f).e;
        if (a35Var != null) {
            a35Var.k(f);
        }
    }

    public e07(mc9 mc9Var, w86 w86Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = mc9Var;
        this.f = w86Var;
    }

    public e07(kra kraVar, dh0 dh0Var, stb stbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = kraVar;
        this.f = dh0Var;
        this.h = stbVar;
        this.n = h0e.l(stbVar);
    }
}
