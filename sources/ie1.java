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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ie1 {
    public static final ii6 l = new ii6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ie1 n;
    public final Context a;
    public final wid b;
    public final nfa c;
    public final ghd d;
    public final le1 e;
    public final id4 f;
    public final zhd g;
    public final cmd h;
    public final List i;
    public final ipd j;
    public final oid k;

    public ie1(Context context, le1 le1Var, List list, aod aodVar, id4 id4Var) {
        akd akdVar;
        yld yldVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = le1Var;
        this.f = id4Var;
        this.i = list;
        this.h = new cmd(context);
        this.j = aodVar.e;
        if (TextUtils.isEmpty(le1Var.a)) {
            this.k = null;
        } else {
            this.k = new oid(context, le1Var, aodVar);
        }
        HashMap hashMap = new HashMap();
        oid oidVar = this.k;
        if (oidVar != null) {
            hashMap.put(oidVar.b, oidVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oid oidVar2 = (oid) it.next();
                u2f.i(oidVar2, "Additional SessionProvider must not be null.");
                String str = oidVar2.b;
                u2f.g(str, "Category for SessionProvider must not be null or empty string.");
                u2f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, oidVar2.c);
            }
        }
        le1Var.G = new v7f(1);
        try {
            wid a = did.a(context, le1Var, aodVar, hashMap);
            this.b = a;
            try {
                mid midVar = (mid) a;
                Parcel T = midVar.T(midVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    akdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    akdVar = queryLocalInterface instanceof akd ? (akd) queryLocalInterface : new akd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new ghd(akdVar);
                try {
                    mid midVar2 = (mid) a;
                    Parcel T2 = midVar2.T(midVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        yldVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        yldVar = queryLocalInterface2 instanceof yld ? (yld) queryLocalInterface2 : new yld(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    nfa nfaVar = new nfa(yldVar, context);
                    this.c = nfaVar;
                    u2f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    ipd ipdVar = this.j;
                    if (ipdVar != null) {
                        ipdVar.f = nfaVar;
                        ipdVar.c.post(new uod(ipdVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    xzd xzdVar = new xzd(context, newFixedThreadPool instanceof unf ? (unf) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new hof((ScheduledExecutorService) newFixedThreadPool) : new unf(newFixedThreadPool));
                    u2f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = xzdVar.c;
                    xzd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!xzdVar.f && connectivityManager != null && ds.b(xzdVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            xzdVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), xzdVar.b);
                        xzdVar.f = true;
                    }
                    zhd zhdVar = new zhd();
                    this.g = zhdVar;
                    try {
                        mid midVar3 = (mid) a;
                        Parcel R = midVar3.R();
                        srd.d(R, zhdVar);
                        midVar3.V(R, 3);
                        zhdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(le1Var.x).isEmpty()) {
                            ii6 ii6Var = l;
                            Log.i(ii6Var.a, ii6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            cmd cmdVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            cmdVar.getClass();
                            cmd.f.b(ig4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(zcf.a((String) it2.next()));
                            }
                            cmd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(cmdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (cmdVar.c) {
                                for (String str2 : linkedHashSet) {
                                    tld tldVar = (tld) cmdVar.c.get(zcf.a(str2));
                                    if (tldVar != null) {
                                        hashMap2.put(str2, tldVar);
                                    }
                                }
                                cmdVar.c.clear();
                                cmdVar.c.putAll(hashMap2);
                            }
                            cmd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(cmdVar.c.keySet())), new Object[0]);
                            synchronized (cmdVar.d) {
                                cmdVar.d.clear();
                                cmdVar.d.addAll(linkedHashSet);
                            }
                            cmdVar.m();
                        }
                        id4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new wed((Object) this, (byte) 7));
                        spb b2 = tpb.b();
                        b2.a = new xc9((q35) id4Var, (Object) new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 28);
                        b2.c = new ab4[]{vpd.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        id4Var.e(0, b2.a()).addOnSuccessListener(new jgd(this));
                    } catch (RemoteException e) {
                        xt3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    xt3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                xt3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            xt3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ie1 c(Context context) {
        u2f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    le1 castOptions = d.getCastOptions(applicationContext);
                    id4 id4Var = new id4(applicationContext, id4.u, jo.g, p35.c);
                    try {
                        n = new ie1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new aod(applicationContext, h07.d(applicationContext), castOptions, id4Var), id4Var);
                    } catch (dl7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            u43 a = z9d.a(context);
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
            xt3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final zz6 a() {
        u2f.e("Must be called from the main thread.");
        try {
            mid midVar = (mid) this.b;
            Parcel T = midVar.T(midVar.R(), 1);
            Bundle bundle = (Bundle) srd.a(T, Bundle.CREATOR);
            T.recycle();
            return zz6.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", wid.class.getSimpleName());
            return null;
        }
    }

    public final nfa b() {
        u2f.e("Must be called from the main thread.");
        return this.c;
    }
}
