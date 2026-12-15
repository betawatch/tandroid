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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a08 {
    public final Runnable a;
    public final kt b = new kt();
    public xt4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public a08(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = xz7.a.a(new tz7(this, (byte) 0), new tz7(this, (byte) 1), new uz7(this, (byte) 0), new uz7(this, (byte) 1));
            } else {
                a = vz7.a.a(new uz7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        xt4 xt4Var;
        xt4 xt4Var2 = this.c;
        if (xt4Var2 == null) {
            kt ktVar = this.b;
            ListIterator listIterator = ktVar.listIterator(ktVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    xt4Var = listIterator.previous();
                    if (((xt4) xt4Var).a) {
                        break;
                    }
                } else {
                    xt4Var = 0;
                    break;
                }
            }
            xt4Var2 = xt4Var;
        }
        this.c = null;
        if (xt4Var2 == null) {
            this.a.run();
            return;
        }
        fu4 fu4Var = xt4Var2.d;
        if (fu4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + fu4Var);
        }
        xt4 xt4Var3 = fu4Var.j;
        ArrayList arrayList = fu4Var.n;
        fu4Var.i = true;
        fu4Var.A(true);
        int i = 0;
        fu4Var.i = false;
        if (fu4Var.h == null) {
            if (xt4Var3.a) {
                if (fu4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                fu4Var.S();
                return;
            } else {
                if (fu4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                fu4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(fu4.F(fu4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    gfc.e();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = fu4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            bt4 bt4Var = ((vu4) obj2).b;
            if (bt4Var != null) {
                bt4Var.y = false;
            }
        }
        Iterator it2 = fu4Var.f(0, 1, new ArrayList(Collections.singletonList(fu4Var.h))).iterator();
        while (it2.hasNext()) {
            of3 of3Var = (of3) it2.next();
            ArrayList arrayList3 = of3Var.c;
            if (fu4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            of3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((cya) obj3).getClass();
                ko2.d(null, arrayList4);
            }
            List k = eo2.k(eo2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((bya) k.get(i5)).a(of3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((cya) arrayList3.get(i6)).getClass();
            }
            List k2 = eo2.k(arrayList3);
            if (k2.size() > 0) {
                ((cya) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = fu4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            bt4 bt4Var2 = ((vu4) obj4).b;
            if (bt4Var2 != null && bt4Var2.W == null) {
                fu4Var.g(bt4Var2).j();
            }
        }
        fu4Var.h = null;
        fu4Var.h0();
        if (fu4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + xt4Var3.a + " for  FragmentManager " + fu4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        vz7 vz7Var = vz7.a;
        if (z) {
            if (z2) {
                return;
            }
            vz7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            vz7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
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
                } else if (((xt4) it.next()).a) {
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
