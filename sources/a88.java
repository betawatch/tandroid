// default package

import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a88 {
    public final Runnable a;
    public final ju b = new ju();
    public ty4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public a88(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = x78.a.a(new t78(this, (byte) 0), new t78(this, (byte) 1), new u78(this, (byte) 0), new u78(this, (byte) 1));
            } else {
                a = v78.a.a(new u78(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        ty4 ty4Var;
        ty4 ty4Var2 = this.c;
        if (ty4Var2 == null) {
            ju juVar = this.b;
            ListIterator listIterator = juVar.listIterator(juVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    ty4Var = listIterator.previous();
                    if (((ty4) ty4Var).a) {
                        break;
                    }
                } else {
                    ty4Var = 0;
                    break;
                }
            }
            ty4Var2 = ty4Var;
        }
        this.c = null;
        if (ty4Var2 == null) {
            this.a.run();
            return;
        }
        bz4 bz4Var = ty4Var2.d;
        if (bz4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + bz4Var);
        }
        ty4 ty4Var3 = bz4Var.j;
        ArrayList arrayList = bz4Var.n;
        bz4Var.i = true;
        bz4Var.A(true);
        int i = 0;
        bz4Var.i = false;
        if (bz4Var.h == null) {
            if (ty4Var3.a) {
                if (bz4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                bz4Var.S();
                return;
            } else {
                if (bz4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                bz4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(bz4.F(bz4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    zwd.f();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = bz4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            yx4 yx4Var = ((rz4) obj2).b;
            if (yx4Var != null) {
                yx4Var.y = false;
            }
        }
        Iterator it2 = bz4Var.f(0, 1, new ArrayList(Collections.singletonList(bz4Var.h))).iterator();
        while (it2.hasNext()) {
            ii3 ii3Var = (ii3) it2.next();
            ArrayList arrayList3 = ii3Var.c;
            if (bz4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            ii3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((t7b) obj3).getClass();
                hq2.d(null, arrayList4);
            }
            List k = bq2.k(bq2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((s7b) k.get(i5)).a(ii3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((t7b) arrayList3.get(i6)).getClass();
            }
            List k2 = bq2.k(arrayList3);
            if (k2.size() > 0) {
                ((t7b) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = bz4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            yx4 yx4Var2 = ((rz4) obj4).b;
            if (yx4Var2 != null && yx4Var2.Z == null) {
                bz4Var.g(yx4Var2).j();
            }
        }
        bz4Var.h = null;
        bz4Var.h0();
        if (bz4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + ty4Var3.a + " for  FragmentManager " + bz4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        v78 v78Var = v78.a;
        if (z) {
            if (z2) {
                return;
            }
            v78Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            v78Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        ju juVar = this.b;
        if (juVar == null || !juVar.isEmpty()) {
            Iterator it = juVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ty4) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        b(z2);
    }
}
