// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.chromecast.ChromecastOptionsProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nf1 {
    public static final jq6 l = new jq6("CastContext", null);
    public static final Object m = new Object();
    public static volatile nf1 n;
    public final Context a;
    public final txd b;
    public final gra c;
    public final gwd d;
    public final qf1 e;
    public final di4 f;
    public final wwd g;
    public final x0e h;
    public final List i;
    public final a4e j;
    public final lxd k;

    public nf1(Context context, qf1 qf1Var, List list, s2e s2eVar, di4 di4Var) {
        xyd xydVar;
        t0e t0eVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = qf1Var;
        this.f = di4Var;
        this.i = list;
        this.h = new x0e(context);
        this.j = s2eVar.e;
        if (TextUtils.isEmpty(qf1Var.a)) {
            this.k = null;
        } else {
            this.k = new lxd(context, qf1Var, s2eVar);
        }
        HashMap hashMap = new HashMap();
        lxd lxdVar = this.k;
        if (lxdVar != null) {
            hashMap.put(lxdVar.b, lxdVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lxd lxdVar2 = (lxd) it.next();
                mif.i(lxdVar2, "Additional SessionProvider must not be null.");
                String str = lxdVar2.b;
                mif.g(str, "Category for SessionProvider must not be null or empty string.");
                mif.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, lxdVar2.c);
            }
        }
        qf1Var.J = new omf(1);
        try {
            txd a = axd.a(context, qf1Var, s2eVar, hashMap);
            this.b = a;
            try {
                jxd jxdVar = (jxd) a;
                Parcel T = jxdVar.T(jxdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    xydVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    xydVar = queryLocalInterface instanceof xyd ? (xyd) queryLocalInterface : new xyd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new gwd(xydVar);
                try {
                    jxd jxdVar2 = (jxd) a;
                    Parcel T2 = jxdVar2.T(jxdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        t0eVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        t0eVar = queryLocalInterface2 instanceof t0e ? (t0e) queryLocalInterface2 : new t0e(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    gra graVar = new gra(t0eVar, context);
                    this.c = graVar;
                    mif.g("PrecacheManager", "The log tag cannot be null or empty.");
                    a4e a4eVar = this.j;
                    if (a4eVar != null) {
                        a4eVar.f = graVar;
                        a4eVar.c.post(new m3e(a4eVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    pee peeVar = new pee(context, newFixedThreadPool instanceof n2g ? (n2g) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new a3g((ScheduledExecutorService) newFixedThreadPool) : new n2g(newFixedThreadPool));
                    mif.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = peeVar.c;
                    pee.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!peeVar.f && connectivityManager != null && ud.b(peeVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            peeVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), peeVar.b);
                        peeVar.f = true;
                    }
                    wwd wwdVar = new wwd();
                    this.g = wwdVar;
                    try {
                        jxd jxdVar3 = (jxd) a;
                        Parcel R = jxdVar3.R();
                        l6e.d(R, wwdVar);
                        jxdVar3.V(R, 3);
                        wwdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(qf1Var.x).isEmpty()) {
                            jq6 jq6Var = l;
                            Log.i(jq6Var.a, jq6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            x0e x0eVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            x0eVar.getClass();
                            x0e.f.b(nk4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(gsf.a((String) it2.next()));
                            }
                            x0e.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(x0eVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (x0eVar.c) {
                                for (String str2 : linkedHashSet) {
                                    o0e o0eVar = (o0e) x0eVar.c.get(gsf.a(str2));
                                    if (o0eVar != null) {
                                        hashMap2.put(str2, o0eVar);
                                    }
                                }
                                x0eVar.c.clear();
                                x0eVar.c.putAll(hashMap2);
                            }
                            x0e.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(x0eVar.c.keySet())), new Object[0]);
                            synchronized (x0eVar.d) {
                                x0eVar.d.clear();
                                x0eVar.d.addAll(linkedHashSet);
                            }
                            x0eVar.m();
                        }
                        di4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new hue(this));
                        e2c b2 = f2c.b();
                        l2f l2fVar = new l2f();
                        l2fVar.a = new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"};
                        b2.a = l2fVar;
                        b2.c = new lf4[]{r4e.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        di4Var.e(0, b2.a()).addOnSuccessListener(new l2d(this));
                    } catch (RemoteException e) {
                        au3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    au3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                au3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            au3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static nf1 c(Context context) {
        mif.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    qf1 castOptions = d.getCastOptions(applicationContext);
                    di4 di4Var = new di4(applicationContext, di4.u, yo.g, sa5.c);
                    try {
                        n = new nf1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new s2e(applicationContext, j87.d(applicationContext), castOptions, di4Var), di4Var);
                    } catch (it7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            zk0 a = wod.a(context);
            Bundle bundle = a.a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                l.c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (ChromecastOptionsProvider) Class.forName(string).asSubclass(ChromecastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            au3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final b87 a() {
        mif.e("Must be called from the main thread.");
        try {
            jxd jxdVar = (jxd) this.b;
            Parcel T = jxdVar.T(jxdVar.R(), 1);
            Bundle bundle = (Bundle) l6e.a(T, Bundle.CREATOR);
            T.recycle();
            return b87.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", txd.class.getSimpleName());
            return null;
        }
    }

    public final gra b() {
        mif.e("Must be called from the main thread.");
        return this.c;
    }
}
