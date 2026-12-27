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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d78 {
    public final Runnable a;
    public final ju b = new ju();
    public sy4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public d78(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = a78.a.a(new w68(this, (byte) 0), new w68(this, (byte) 1), new x68(this, (byte) 0), new x68(this, (byte) 1));
            } else {
                a = y68.a.a(new x68(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        sy4 sy4Var;
        sy4 sy4Var2 = this.c;
        if (sy4Var2 == null) {
            ju juVar = this.b;
            ListIterator listIterator = juVar.listIterator(juVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    sy4Var = listIterator.previous();
                    if (((sy4) sy4Var).a) {
                        break;
                    }
                } else {
                    sy4Var = 0;
                    break;
                }
            }
            sy4Var2 = sy4Var;
        }
        this.c = null;
        if (sy4Var2 == null) {
            this.a.run();
            return;
        }
        az4 az4Var = sy4Var2.d;
        if (az4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + az4Var);
        }
        sy4 sy4Var3 = az4Var.j;
        ArrayList arrayList = az4Var.n;
        az4Var.i = true;
        az4Var.A(true);
        int i = 0;
        az4Var.i = false;
        if (az4Var.h == null) {
            if (sy4Var3.a) {
                if (az4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                az4Var.S();
                return;
            } else {
                if (az4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                az4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(az4.F(az4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    mvd.f();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = az4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            xx4 xx4Var = ((qz4) obj2).b;
            if (xx4Var != null) {
                xx4Var.y = false;
            }
        }
        Iterator it2 = az4Var.f(0, 1, new ArrayList(Collections.singletonList(az4Var.h))).iterator();
        while (it2.hasNext()) {
            hi3 hi3Var = (hi3) it2.next();
            ArrayList arrayList3 = hi3Var.c;
            if (az4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            hi3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((u6b) obj3).getClass();
                gq2.e(null, arrayList4);
            }
            List l = aq2.l(aq2.n(arrayList4));
            int size4 = l.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((t6b) l.get(i5)).a(hi3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((u6b) arrayList3.get(i6)).getClass();
            }
            List l2 = aq2.l(arrayList3);
            if (l2.size() > 0) {
                ((u6b) l2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = az4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            xx4 xx4Var2 = ((qz4) obj4).b;
            if (xx4Var2 != null && xx4Var2.Z == null) {
                az4Var.g(xx4Var2).j();
            }
        }
        az4Var.h = null;
        az4Var.h0();
        if (az4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + sy4Var3.a + " for  FragmentManager " + az4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        y68 y68Var = y68.a;
        if (z) {
            if (z2) {
                return;
            }
            y68Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            y68Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((sy4) it.next()).a) {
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
