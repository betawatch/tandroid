// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eog extends lx6 {
    public static final dg6 f = new dg6("MRDiscoveryCallback", null);
    public final slg e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final bog a = new bog(this);

    public eog(Context context) {
        this.e = new slg(context, (byte) 2);
    }

    @Override // lx6
    public final void d(qx6 qx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(qx6Var, true);
    }

    @Override // lx6
    public final void e(qx6 qx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(qx6Var, true);
    }

    @Override // lx6
    public final void f(qx6 qx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(qx6Var, false);
    }

    public final void m() {
        dg6 dg6Var = f;
        dg6Var.b(vd4.q(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        dg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new v99(Looper.getMainLooper(), (byte) 3).post(new ing(this, (byte) 1));
        }
    }

    public final void n() {
        slg slgVar = this.e;
        sx6 sx6Var = (sx6) slgVar.b;
        if (sx6Var == null) {
            sx6Var = sx6.d((Context) slgVar.a);
            slgVar.b = sx6Var;
        }
        sx6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = c7h.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                kx6 kx6Var = new kx6(bundle, arrayList);
                if (((vng) this.c.get(str)) == null) {
                    this.c.put(str, new vng(kx6Var));
                }
                f.b("Adding mediaRouter callback for control category " + c7h.a(str), new Object[0]);
                slg slgVar2 = this.e;
                sx6 sx6Var2 = (sx6) slgVar2.b;
                if (sx6Var2 == null) {
                    sx6Var2 = sx6.d((Context) slgVar2.a);
                    slgVar2.b = sx6Var2;
                }
                sx6Var2.a(kx6Var, this, 4);
            }
        }
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(qx6 qx6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        dg6 dg6Var = f;
        dg6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), qx6Var);
        synchronized (this.c) {
            dg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                vng vngVar = (vng) entry.getValue();
                if (qx6Var.h(vngVar.b)) {
                    dg6 dg6Var2 = f;
                    if (z) {
                        dg6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = vngVar.a.add(qx6Var);
                        if (!remove) {
                            Log.w(dg6Var2.a, dg6Var2.d("Route " + String.valueOf(qx6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        dg6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = vngVar.a.remove(qx6Var);
                        if (!remove) {
                            Log.w(dg6Var2.a, dg6Var2.d("Route " + String.valueOf(qx6Var) + " already removed from appId " + str, new Object[0]));
                        }
                    }
                    z2 = remove;
                }
            }
        }
        if (z2) {
            f.b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                HashMap hashMap = new HashMap();
                synchronized (this.c) {
                    try {
                        for (String str2 : this.c.keySet()) {
                            vng vngVar2 = (vng) this.c.get(ali.a(str2));
                            if (vngVar2 == null) {
                                int i = vhh.r;
                                z3 = jkh.J;
                            } else {
                                LinkedHashSet linkedHashSet = vngVar2.a;
                                int i2 = vhh.r;
                                Object[] array = linkedHashSet.toArray();
                                z3 = vhh.z(array.length, array);
                            }
                            if (!z3.isEmpty()) {
                                hashMap.put(str2, z3);
                            }
                        }
                    } finally {
                    }
                }
                rkg.b(hashMap.entrySet());
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
        }
    }
}
