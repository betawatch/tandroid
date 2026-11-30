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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qt7 {
    public final Runnable a;
    public final ks b = new ks();
    public zq4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public qt7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = nt7.a.a(new jt7(this, (byte) 0), new jt7(this, (byte) 1), new kt7(this, (byte) 0), new kt7(this, (byte) 1));
            } else {
                a = lt7.a.a(new kt7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        zq4 zq4Var;
        zq4 zq4Var2 = this.c;
        if (zq4Var2 == null) {
            ks ksVar = this.b;
            ListIterator listIterator = ksVar.listIterator(ksVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    zq4Var = listIterator.previous();
                    if (((zq4) zq4Var).a) {
                        break;
                    }
                } else {
                    zq4Var = 0;
                    break;
                }
            }
            zq4Var2 = zq4Var;
        }
        this.c = null;
        if (zq4Var2 == null) {
            this.a.run();
            return;
        }
        hr4 hr4Var = zq4Var2.d;
        if (hr4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + hr4Var);
        }
        zq4 zq4Var3 = hr4Var.j;
        ArrayList arrayList = hr4Var.n;
        hr4Var.i = true;
        hr4Var.A(true);
        int i = 0;
        hr4Var.i = false;
        if (hr4Var.h == null) {
            if (zq4Var3.a) {
                if (hr4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                hr4Var.S();
                return;
            } else {
                if (hr4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                hr4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(hr4.F(hr4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    wtb.o();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = hr4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            eq4 eq4Var = ((xr4) obj2).b;
            if (eq4Var != null) {
                eq4Var.y = false;
            }
        }
        Iterator it2 = hr4Var.f(0, 1, new ArrayList(Collections.singletonList(hr4Var.h))).iterator();
        while (it2.hasNext()) {
            cd3 cd3Var = (cd3) it2.next();
            ArrayList arrayList3 = cd3Var.c;
            if (hr4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            cd3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((cra) obj3).getClass();
                hm2.d(null, arrayList4);
            }
            List k = bm2.k(bm2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((bra) k.get(i5)).a(cd3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((cra) arrayList3.get(i6)).getClass();
            }
            List k2 = bm2.k(arrayList3);
            if (k2.size() > 0) {
                ((cra) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = hr4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            eq4 eq4Var2 = ((xr4) obj4).b;
            if (eq4Var2 != null && eq4Var2.W == null) {
                hr4Var.g(eq4Var2).j();
            }
        }
        hr4Var.h = null;
        hr4Var.h0();
        if (hr4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + zq4Var3.a + " for  FragmentManager " + hr4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        lt7 lt7Var = lt7.a;
        if (z) {
            if (z2) {
                return;
            }
            lt7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            lt7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        ks ksVar = this.b;
        if (ksVar == null || !ksVar.isEmpty()) {
            Iterator it = ksVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((zq4) it.next()).a) {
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
