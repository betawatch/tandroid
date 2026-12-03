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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ie1 {
    public static final ji6 l = new ji6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ie1 n;
    public final Context a;
    public final xid b;
    public final ofa c;
    public final hhd d;
    public final le1 e;
    public final jd4 f;
    public final aid g;
    public final dmd h;
    public final List i;
    public final jpd j;
    public final pid k;

    public ie1(Context context, le1 le1Var, List list, bod bodVar, jd4 jd4Var) {
        bkd bkdVar;
        zld zldVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = le1Var;
        this.f = jd4Var;
        this.i = list;
        this.h = new dmd(context);
        this.j = bodVar.e;
        if (TextUtils.isEmpty(le1Var.a)) {
            this.k = null;
        } else {
            this.k = new pid(context, le1Var, bodVar);
        }
        HashMap hashMap = new HashMap();
        pid pidVar = this.k;
        if (pidVar != null) {
            hashMap.put(pidVar.b, pidVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pid pidVar2 = (pid) it.next();
                v2f.i(pidVar2, "Additional SessionProvider must not be null.");
                String str = pidVar2.b;
                v2f.g(str, "Category for SessionProvider must not be null or empty string.");
                v2f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, pidVar2.c);
            }
        }
        le1Var.G = new w7f(1);
        try {
            xid a = eid.a(context, le1Var, bodVar, hashMap);
            this.b = a;
            try {
                nid nidVar = (nid) a;
                Parcel T = nidVar.T(nidVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    bkdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    bkdVar = queryLocalInterface instanceof bkd ? (bkd) queryLocalInterface : new bkd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new hhd(bkdVar);
                try {
                    nid nidVar2 = (nid) a;
                    Parcel T2 = nidVar2.T(nidVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        zldVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        zldVar = queryLocalInterface2 instanceof zld ? (zld) queryLocalInterface2 : new zld(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    ofa ofaVar = new ofa(zldVar, context);
                    this.c = ofaVar;
                    v2f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    jpd jpdVar = this.j;
                    if (jpdVar != null) {
                        jpdVar.f = ofaVar;
                        jpdVar.c.post(new vod(jpdVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    yzd yzdVar = new yzd(context, newFixedThreadPool instanceof vnf ? (vnf) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new iof((ScheduledExecutorService) newFixedThreadPool) : new vnf(newFixedThreadPool));
                    v2f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = yzdVar.c;
                    yzd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!yzdVar.f && connectivityManager != null && ds.b(yzdVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            yzdVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), yzdVar.b);
                        yzdVar.f = true;
                    }
                    aid aidVar = new aid();
                    this.g = aidVar;
                    try {
                        nid nidVar3 = (nid) a;
                        Parcel R = nidVar3.R();
                        trd.d(R, aidVar);
                        nidVar3.V(R, 3);
                        aidVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(le1Var.x).isEmpty()) {
                            ji6 ji6Var = l;
                            Log.i(ji6Var.a, ji6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            dmd dmdVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            dmdVar.getClass();
                            dmd.f.b(jg4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(adf.a((String) it2.next()));
                            }
                            dmd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dmdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (dmdVar.c) {
                                for (String str2 : linkedHashSet) {
                                    uld uldVar = (uld) dmdVar.c.get(adf.a(str2));
                                    if (uldVar != null) {
                                        hashMap2.put(str2, uldVar);
                                    }
                                }
                                dmdVar.c.clear();
                                dmdVar.c.putAll(hashMap2);
                            }
                            dmd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dmdVar.c.keySet())), new Object[0]);
                            synchronized (dmdVar.d) {
                                dmdVar.d.clear();
                                dmdVar.d.addAll(linkedHashSet);
                            }
                            dmdVar.m();
                        }
                        jd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new xed((Object) this, (byte) 7));
                        tpb b2 = upb.b();
                        b2.a = new yc9((r35) jd4Var, (Object) new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 28);
                        b2.c = new bb4[]{wpd.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        jd4Var.e(0, b2.a()).addOnSuccessListener(new kgd(this));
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
        v2f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    le1 castOptions = d.getCastOptions(applicationContext);
                    jd4 jd4Var = new jd4(applicationContext, jd4.u, jo.g, q35.c);
                    try {
                        n = new ie1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new bod(applicationContext, i07.d(applicationContext), castOptions, jd4Var), jd4Var);
                    } catch (el7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            u43 a = aad.a(context);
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

    public final a07 a() {
        v2f.e("Must be called from the main thread.");
        try {
            nid nidVar = (nid) this.b;
            Parcel T = nidVar.T(nidVar.R(), 1);
            Bundle bundle = (Bundle) trd.a(T, Bundle.CREATOR);
            T.recycle();
            return a07.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", xid.class.getSimpleName());
            return null;
        }
    }

    public final ofa b() {
        v2f.e("Must be called from the main thread.");
        return this.c;
    }
}
