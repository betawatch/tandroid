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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gg1 {
    public static final jr6 l = new jr6("CastContext", null);
    public static final Object m = new Object();
    public static volatile gg1 n;
    public final Context a;
    public final zhf b;
    public final qra c;
    public final mgf d;
    public final jg1 e;
    public final zi4 f;
    public final chf g;
    public final dlf h;
    public final List i;
    public final hof j;
    public final rhf k;

    public gg1(Context context, jg1 jg1Var, List list, zmf zmfVar, zi4 zi4Var) {
        djf djfVar;
        zkf zkfVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = jg1Var;
        this.f = zi4Var;
        this.i = list;
        this.h = new dlf(context);
        this.j = zmfVar.e;
        if (TextUtils.isEmpty(jg1Var.a)) {
            this.k = null;
        } else {
            this.k = new rhf(context, jg1Var, zmfVar);
        }
        HashMap hashMap = new HashMap();
        rhf rhfVar = this.k;
        if (rhfVar != null) {
            hashMap.put(rhfVar.b, rhfVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                rhf rhfVar2 = (rhf) it.next();
                t2h.i(rhfVar2, "Additional SessionProvider must not be null.");
                String str = rhfVar2.b;
                t2h.g(str, "Category for SessionProvider must not be null or empty string.");
                t2h.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, rhfVar2.c);
            }
        }
        jg1Var.J = new t6h(1);
        try {
            zhf a = ghf.a(context, jg1Var, zmfVar, hashMap);
            this.b = a;
            try {
                phf phfVar = (phf) a;
                byte b2 = 6;
                Parcel T = phfVar.T(phfVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    djfVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    djfVar = queryLocalInterface instanceof djf ? (djf) queryLocalInterface : new djf(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new mgf(djfVar);
                try {
                    phf phfVar2 = (phf) a;
                    byte b3 = 5;
                    Parcel T2 = phfVar2.T(phfVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        zkfVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        zkfVar = queryLocalInterface2 instanceof zkf ? (zkf) queryLocalInterface2 : new zkf(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    qra qraVar = new qra(zkfVar, context);
                    this.c = qraVar;
                    t2h.g("PrecacheManager", "The log tag cannot be null or empty.");
                    hof hofVar = this.j;
                    if (hofVar != null) {
                        hofVar.f = qraVar;
                        hofVar.c.post(new tnf(hofVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    wyf wyfVar = new wyf(context, newFixedThreadPool instanceof qmh ? (qmh) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new dnh((ScheduledExecutorService) newFixedThreadPool) : new qmh(newFixedThreadPool));
                    t2h.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = wyfVar.c;
                    wyf.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!wyfVar.f && connectivityManager != null && te.b(wyfVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            wyfVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), wyfVar.b);
                        wyfVar.f = true;
                    }
                    chf chfVar = new chf();
                    this.g = chfVar;
                    try {
                        phf phfVar3 = (phf) a;
                        Parcel R = phfVar3.R();
                        sqf.d(R, chfVar);
                        phfVar3.V(R, 3);
                        chfVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(jg1Var.x).isEmpty()) {
                            jr6 jr6Var = l;
                            Log.i(jr6Var.a, jr6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            dlf dlfVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            dlfVar.getClass();
                            dlf.f.b(jl4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(rch.a((String) it2.next()));
                            }
                            dlf.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dlfVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (dlfVar.c) {
                                for (String str2 : linkedHashSet) {
                                    ukf ukfVar = (ukf) dlfVar.c.get(rch.a(str2));
                                    if (ukfVar != null) {
                                        hashMap2.put(str2, ukfVar);
                                    }
                                }
                                dlfVar.c.clear();
                                dlfVar.c.putAll(hashMap2);
                            }
                            dlf.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dlfVar.c.keySet())), new Object[0]);
                            synchronized (dlfVar.d) {
                                dlfVar.d.clear();
                                dlfVar.d.addAll(linkedHashSet);
                            }
                            dlfVar.m();
                        }
                        zi4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new cef(this, b2));
                        bmd b4 = cmd.b();
                        b4.a = new eff(zi4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, b3);
                        b4.c = new hg4[]{fpf.d};
                        b4.b = false;
                        b4.d = (char) 8427;
                        zi4Var.e(0, b4.a()).addOnSuccessListener(new mme(this));
                    } catch (RemoteException e) {
                        av3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    av3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                av3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            av3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static gg1 c(Context context) {
        t2h.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    jg1 castOptions = d.getCastOptions(applicationContext);
                    zi4 zi4Var = new zi4(applicationContext, zi4.u, wp.g, tb5.c);
                    try {
                        n = new gg1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new zmf(applicationContext, z87.d(applicationContext), castOptions, zi4Var), zi4Var);
                    } catch (cu7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            wl0 a = b9f.a(context);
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
            av3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final r87 a() {
        t2h.e("Must be called from the main thread.");
        try {
            phf phfVar = (phf) this.b;
            Parcel T = phfVar.T(phfVar.R(), 1);
            Bundle bundle = (Bundle) sqf.a(T, Bundle.CREATOR);
            T.recycle();
            return r87.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", zhf.class.getSimpleName());
            return null;
        }
    }

    public final qra b() {
        t2h.e("Must be called from the main thread.");
        return this.c;
    }
}
