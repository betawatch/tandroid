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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jy7 {
    public final Runnable a;
    public final ct b = new ct();
    public gt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public jy7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = gy7.a.a(new cy7(this, (byte) 0), new cy7(this, (byte) 1), new dy7(this, (byte) 0), new dy7(this, (byte) 1));
            } else {
                a = ey7.a.a(new dy7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        gt4 gt4Var;
        gt4 gt4Var2 = this.c;
        if (gt4Var2 == null) {
            ct ctVar = this.b;
            ListIterator listIterator = ctVar.listIterator(ctVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    gt4Var = listIterator.previous();
                    if (((gt4) gt4Var).a) {
                        break;
                    }
                } else {
                    gt4Var = 0;
                    break;
                }
            }
            gt4Var2 = gt4Var;
        }
        this.c = null;
        if (gt4Var2 == null) {
            this.a.run();
            return;
        }
        pt4 pt4Var = gt4Var2.d;
        if (pt4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + pt4Var);
        }
        gt4 gt4Var3 = pt4Var.j;
        ArrayList arrayList = pt4Var.n;
        pt4Var.i = true;
        pt4Var.A(true);
        int i = 0;
        pt4Var.i = false;
        if (pt4Var.h == null) {
            if (gt4Var3.a) {
                if (pt4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                pt4Var.S();
                return;
            } else {
                if (pt4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                pt4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(pt4.F(pt4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    lec.d();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = pt4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ks4 ks4Var = ((fu4) obj2).b;
            if (ks4Var != null) {
                ks4Var.y = false;
            }
        }
        Iterator it2 = pt4Var.f(0, 1, new ArrayList(Collections.singletonList(pt4Var.h))).iterator();
        while (it2.hasNext()) {
            ye3 ye3Var = (ye3) it2.next();
            ArrayList arrayList3 = ye3Var.c;
            if (pt4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            ye3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((dwa) obj3).getClass();
                tn2.d(null, arrayList4);
            }
            List k = nn2.k(nn2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((cwa) k.get(i5)).a(ye3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((dwa) arrayList3.get(i6)).getClass();
            }
            List k2 = nn2.k(arrayList3);
            if (k2.size() > 0) {
                ((dwa) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = pt4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            ks4 ks4Var2 = ((fu4) obj4).b;
            if (ks4Var2 != null && ks4Var2.W == null) {
                pt4Var.g(ks4Var2).j();
            }
        }
        pt4Var.h = null;
        pt4Var.h0();
        if (pt4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + gt4Var3.a + " for  FragmentManager " + pt4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        ey7 ey7Var = ey7.a;
        if (z) {
            if (z2) {
                return;
            }
            ey7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            ey7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        ct ctVar = this.b;
        if (ctVar == null || !ctVar.isEmpty()) {
            Iterator it = ctVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((gt4) it.next()).a) {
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
