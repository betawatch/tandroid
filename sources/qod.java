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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qod extends w17 {
    public static final ek6 f = new ek6("MRDiscoveryCallback", null);
    public final yxa e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final nod a = new nod(this);

    public qod(Context context) {
        this.e = new yxa(context, (byte) 16);
    }

    @Override // w17
    public final void d(b27 b27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(b27Var, true);
    }

    @Override // w17
    public final void e(b27 b27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(b27Var, true);
    }

    @Override // w17
    public final void f(b27 b27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(b27Var, false);
    }

    public final void m() {
        ek6 ek6Var = f;
        ek6Var.b(bh4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ek6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new eh9(Looper.getMainLooper(), (byte) 3).post(new und(this, (byte) 1));
        }
    }

    public final void n() {
        yxa yxaVar = this.e;
        d27 d27Var = (d27) yxaVar.c;
        if (d27Var == null) {
            d27Var = d27.d((Context) yxaVar.b);
            yxaVar.c = d27Var;
        }
        d27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = p4e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                v17 v17Var = new v17(bundle, arrayList);
                if (((hod) this.c.get(str)) == null) {
                    this.c.put(str, new hod(v17Var));
                }
                f.b("Adding mediaRouter callback for control category " + p4e.a(str), new Object[0]);
                yxa yxaVar2 = this.e;
                d27 d27Var2 = (d27) yxaVar2.c;
                if (d27Var2 == null) {
                    d27Var2 = d27.d((Context) yxaVar2.b);
                    yxaVar2.c = d27Var2;
                }
                d27Var2.a(v17Var, this, 4);
            }
        }
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(b27 b27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ek6 ek6Var = f;
        ek6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), b27Var);
        synchronized (this.c) {
            ek6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                hod hodVar = (hod) entry.getValue();
                if (b27Var.h(hodVar.b)) {
                    ek6 ek6Var2 = f;
                    if (z) {
                        ek6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = hodVar.a.add(b27Var);
                        if (!remove) {
                            Log.w(ek6Var2.a, ek6Var2.d("Route " + String.valueOf(b27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ek6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = hodVar.a.remove(b27Var);
                        if (!remove) {
                            Log.w(ek6Var2.a, ek6Var2.d("Route " + String.valueOf(b27Var) + " already removed from appId " + str, new Object[0]));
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
                            hod hodVar2 = (hod) this.c.get(rff.a(str2));
                            if (hodVar2 == null) {
                                int i = mie.r;
                                z3 = ble.G;
                            } else {
                                LinkedHashSet linkedHashSet = hodVar2.a;
                                int i2 = mie.r;
                                Object[] array = linkedHashSet.toArray();
                                z3 = mie.z(array.length, array);
                            }
                            if (!z3.isEmpty()) {
                                hashMap.put(str2, z3);
                            }
                        }
                    } finally {
                    }
                }
                dld.b(hashMap.entrySet());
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
