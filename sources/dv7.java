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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dv7 {
    public final Runnable a;
    public final wt b = new wt();
    public mq4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public dv7(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = av7.a.a(new wu7(this, (byte) 0), new wu7(this, (byte) 1), new xu7(this, (byte) 0), new xu7(this, (byte) 1));
            } else {
                a = yu7.a.a(new xu7(this, (byte) 2));
            }
            this.d = a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    public final void a() {
        mq4 mq4Var;
        mq4 mq4Var2 = this.c;
        if (mq4Var2 == null) {
            wt wtVar = this.b;
            ListIterator listIterator = wtVar.listIterator(wtVar.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    mq4Var = listIterator.previous();
                    if (((mq4) mq4Var).a) {
                        break;
                    }
                } else {
                    mq4Var = 0;
                    break;
                }
            }
            mq4Var2 = mq4Var;
        }
        this.c = null;
        if (mq4Var2 == null) {
            this.a.run();
            return;
        }
        uq4 uq4Var = mq4Var2.d;
        if (uq4.K(3)) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + uq4Var);
        }
        mq4 mq4Var3 = uq4Var.j;
        ArrayList arrayList = uq4Var.n;
        uq4Var.i = true;
        uq4Var.A(true);
        int i = 0;
        uq4Var.i = false;
        if (uq4Var.h == null) {
            if (mq4Var3.a) {
                if (uq4.K(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                uq4Var.S();
                return;
            } else {
                if (uq4.K(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                uq4Var.g.a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(uq4.F(uq4Var.h));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (obj != null) {
                    o7f.e();
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = uq4Var.h.a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            sp4 sp4Var = ((kr4) obj2).b;
            if (sp4Var != null) {
                sp4Var.y = false;
            }
        }
        Iterator it2 = uq4Var.f(0, 1, new ArrayList(Collections.singletonList(uq4Var.h))).iterator();
        while (it2.hasNext()) {
            tc3 tc3Var = (tc3) it2.next();
            ArrayList arrayList3 = tc3Var.c;
            if (uq4.K(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            tc3Var.d(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                ((yma) obj3).getClass();
                jl2.d(null, arrayList4);
            }
            List k = dl2.k(dl2.m(arrayList4));
            int size4 = k.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((xma) k.get(i5)).a(tc3Var.a);
            }
            int size5 = arrayList3.size();
            for (int i6 = 0; i6 < size5; i6++) {
                ((yma) arrayList3.get(i6)).getClass();
            }
            List k2 = dl2.k(arrayList3);
            if (k2.size() > 0) {
                ((yma) k2.get(0)).getClass();
                throw null;
            }
        }
        ArrayList arrayList5 = uq4Var.h.a;
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj4 = arrayList5.get(i);
            i++;
            sp4 sp4Var2 = ((kr4) obj4).b;
            if (sp4Var2 != null && sp4Var2.Z == null) {
                uq4Var.g(sp4Var2).j();
            }
        }
        uq4Var.h = null;
        uq4Var.h0();
        if (uq4.K(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + mq4Var3.a + " for  FragmentManager " + uq4Var);
        }
    }

    public final void b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        boolean z2 = this.f;
        yu7 yu7Var = yu7.a;
        if (z) {
            if (z2) {
                return;
            }
            yu7Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
            return;
        }
        if (z2) {
            yu7Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void c() {
        boolean z = this.g;
        boolean z2 = false;
        wt wtVar = this.b;
        if (wtVar == null || !wtVar.isEmpty()) {
            Iterator it = wtVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((mq4) it.next()).a) {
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
