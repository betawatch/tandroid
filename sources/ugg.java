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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ugg extends q37 {
    public static final zl6 f = new zl6("MRDiscoveryCallback", null);
    public final ul9 e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final rgg a = new rgg(this);

    public ugg(Context context) {
        this.e = new ul9(context, (byte) 23);
    }

    @Override // q37
    public final void d(v37 v37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(v37Var, true);
    }

    @Override // q37
    public final void e(v37 v37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(v37Var, true);
    }

    @Override // q37
    public final void f(v37 v37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(v37Var, false);
    }

    public final void m() {
        zl6 zl6Var = f;
        zl6Var.b(sh4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        zl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new yi9(Looper.getMainLooper(), (byte) 3).post(new yfg(this, (byte) 1));
        }
    }

    public final void n() {
        ul9 ul9Var = this.e;
        x37 x37Var = (x37) ul9Var.c;
        if (x37Var == null) {
            x37Var = x37.d((Context) ul9Var.b);
            ul9Var.c = x37Var;
        }
        x37Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = uxg.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                p37 p37Var = new p37(bundle, arrayList);
                if (((lgg) this.c.get(str)) == null) {
                    this.c.put(str, new lgg(p37Var));
                }
                f.b("Adding mediaRouter callback for control category " + uxg.a(str), new Object[0]);
                ul9 ul9Var2 = this.e;
                x37 x37Var2 = (x37) ul9Var2.c;
                if (x37Var2 == null) {
                    x37Var2 = x37.d((Context) ul9Var2.b);
                    ul9Var2.c = x37Var2;
                }
                x37Var2.a(p37Var, this, 4);
            }
        }
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(v37 v37Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        zl6 zl6Var = f;
        zl6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), v37Var);
        synchronized (this.c) {
            zl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                lgg lggVar = (lgg) entry.getValue();
                if (v37Var.h(lggVar.b)) {
                    zl6 zl6Var2 = f;
                    if (z) {
                        zl6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = lggVar.a.add(v37Var);
                        if (!remove) {
                            Log.w(zl6Var2.a, zl6Var2.d("Route " + String.valueOf(v37Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        zl6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = lggVar.a.remove(v37Var);
                        if (!remove) {
                            Log.w(zl6Var2.a, zl6Var2.d("Route " + String.valueOf(v37Var) + " already removed from appId " + str, new Object[0]));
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
                            lgg lggVar2 = (lgg) this.c.get(a9i.a(str2));
                            if (lggVar2 == null) {
                                int i = oah.r;
                                z3 = cdh.J;
                            } else {
                                LinkedHashSet linkedHashSet = lggVar2.a;
                                int i2 = oah.r;
                                Object[] array = linkedHashSet.toArray();
                                z3 = oah.z(array.length, array);
                            }
                            if (!z3.isEmpty()) {
                                hashMap.put(str2, z3);
                            }
                        }
                    } finally {
                    }
                }
                idg.b(hashMap.entrySet());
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
