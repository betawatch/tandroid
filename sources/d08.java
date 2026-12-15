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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d08 {
    public final Runnable a;
    public final kt b = new kt();
    public zt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public d08(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = a08.a.a(new wz7(this, (byte) 0), new wz7(this, (byte) 1), new xz7(this, (byte) 0), new xz7(this, (byte) 1));
            } else {
                a = yz7.a.a(new xz7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        zt4 zt4Var;
        zt4 zt4Var2 = this.c;
        if (zt4Var2 == null) {
            kt ktVar = this.b;
            ListIterator listIterator = ktVar.listIterator(ktVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    zt4Var = listIterator.previous();
                    if (((zt4) zt4Var).a) {
                        break;
                    }
                } else {
                    zt4Var = 0;
                    break;
                }
            }
            zt4Var2 = zt4Var;
        }
        this.c = null;
        if (zt4Var2 == null) {
            this.a.run();
            return;
        }
        hu4 hu4Var = zt4Var2.d;
        if (hu4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + hu4Var);
        }
        zt4 zt4Var3 = hu4Var.j;
        ArrayList arrayList = hu4Var.n;
        hu4Var.i = true;
        hu4Var.A(true);
        int i = 0;
        hu4Var.i = false;
        if (hu4Var.h == null) {
            if (zt4Var3.a) {
                if (hu4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                hu4Var.S();
                return;
            } else {
                if (hu4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                hu4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(hu4.F(hu4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    nfc.e();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = hu4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            dt4 dt4Var = ((xu4) obj2).b;
            if (dt4Var != null) {
                dt4Var.y = false;
            }
        }
        Iterator it2 = hu4Var.f(0, 1, new ArrayList(Collections.singletonList(hu4Var.h))).iterator();
        while (it2.hasNext()) {
            of3 of3Var = (of3) it2.next();
            ArrayList arrayList3 = of3Var.c;
            if (hu4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            of3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((fya) obj3).getClass();
                ko2.d(null, arrayList4);
            }
            List k = eo2.k(eo2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((eya) k.get(i5)).a(of3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((fya) arrayList3.get(i6)).getClass();
            }
            List k2 = eo2.k(arrayList3);
            if (k2.size() > 0) {
                ((fya) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = hu4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            dt4 dt4Var2 = ((xu4) obj4).b;
            if (dt4Var2 != null && dt4Var2.W == null) {
                hu4Var.g(dt4Var2).j();
            }
        }
        hu4Var.h = null;
        hu4Var.h0();
        if (hu4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + zt4Var3.a + " for  FragmentManager " + hu4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        yz7 yz7Var = yz7.a;
        if (z) {
            if (z2) {
                return;
            }
            yz7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            yz7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        kt ktVar = this.b;
        if (ktVar == null || !ktVar.isEmpty()) {
            Iterator it = ktVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((zt4) it.next()).a) {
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
