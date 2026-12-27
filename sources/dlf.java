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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dlf extends s87 {
    public static final jr6 f = new jr6("MRDiscoveryCallback", null);
    public final y4b e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final alf a = new alf(this);

    public dlf(Context context) {
        this.e = new y4b(context, (byte) 17);
    }

    @Override // s87
    public final void d(x87 x87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(x87Var, true);
    }

    @Override // s87
    public final void e(x87 x87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(x87Var, true);
    }

    @Override // s87
    public final void f(x87 x87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(x87Var, false);
    }

    public final void m() {
        jr6 jr6Var = f;
        jr6Var.b(jl4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        jr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new mp9(Looper.getMainLooper(), (byte) 3).post(new hkf(this, (byte) 1));
        }
    }

    public final void n() {
        y4b y4bVar = this.e;
        z87 z87Var = (z87) y4bVar.c;
        if (z87Var == null) {
            z87Var = z87.d((Context) y4bVar.b);
            y4bVar.c = z87Var;
        }
        z87Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = r1g.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                r87 r87Var = new r87(bundle, arrayList);
                if (((ukf) this.c.get(str)) == null) {
                    this.c.put(str, new ukf(r87Var));
                }
                f.b("Adding mediaRouter callback for control category " + r1g.a(str), new Object[0]);
                y4b y4bVar2 = this.e;
                z87 z87Var2 = (z87) y4bVar2.c;
                if (z87Var2 == null) {
                    z87Var2 = z87.d((Context) y4bVar2.b);
                    y4bVar2.c = z87Var2;
                }
                z87Var2.a(r87Var, this, 4);
            }
        }
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(x87 x87Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        jr6 jr6Var = f;
        jr6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), x87Var);
        synchronized (this.c) {
            jr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                ukf ukfVar = (ukf) entry.getValue();
                if (x87Var.h(ukfVar.b)) {
                    jr6 jr6Var2 = f;
                    if (z) {
                        jr6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = ukfVar.a.add(x87Var);
                        if (!remove) {
                            Log.w(jr6Var2.a, jr6Var2.d("Route " + String.valueOf(x87Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        jr6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = ukfVar.a.remove(x87Var);
                        if (!remove) {
                            Log.w(jr6Var2.a, jr6Var2.d("Route " + String.valueOf(x87Var) + " already removed from appId " + str, new Object[0]));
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
                            ukf ukfVar2 = (ukf) this.c.get(rch.a(str2));
                            if (ukfVar2 == null) {
                                int i = xeg.r;
                                z3 = lhg.J;
                            } else {
                                LinkedHashSet linkedHashSet = ukfVar2.a;
                                int i2 = xeg.r;
                                Object[] array = linkedHashSet.toArray();
                                z3 = xeg.z(array.length, array);
                            }
                            if (!z3.isEmpty()) {
                                hashMap.put(str2, z3);
                            }
                        }
                    } finally {
                    }
                }
                shf.b(hashMap.entrySet());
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
