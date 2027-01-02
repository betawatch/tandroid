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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ee1 {
    public static final dg6 l = new dg6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ee1 n;
    public final Context a;
    public final ykg b;
    public final g9a c;
    public final ljg d;
    public final he1 e;
    public final mb4 f;
    public final bkg g;
    public final eog h;
    public final List i;
    public final grg j;
    public final qkg k;

    public ee1(Context context, he1 he1Var, List list, ypg ypgVar, mb4 mb4Var) {
        emg emgVar;
        aog aogVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = he1Var;
        this.f = mb4Var;
        this.i = list;
        this.h = new eog(context);
        this.j = ypgVar.e;
        if (TextUtils.isEmpty(he1Var.a)) {
            this.k = null;
        } else {
            this.k = new qkg(context, he1Var, ypgVar);
        }
        HashMap hashMap = new HashMap();
        qkg qkgVar = this.k;
        if (qkgVar != null) {
            hashMap.put(qkgVar.b, qkgVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qkg qkgVar2 = (qkg) it.next();
                c7i.i(qkgVar2, "Additional SessionProvider must not be null.");
                String str = qkgVar2.b;
                c7i.g(str, "Category for SessionProvider must not be null or empty string.");
                c7i.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, qkgVar2.c);
            }
        }
        he1Var.J = new r9i(1);
        try {
            ykg a = fkg.a(context, he1Var, ypgVar, hashMap);
            this.b = a;
            try {
                okg okgVar = (okg) a;
                Parcel T = okgVar.T(okgVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    emgVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    emgVar = queryLocalInterface instanceof emg ? (emg) queryLocalInterface : new emg(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new ljg(emgVar);
                try {
                    okg okgVar2 = (okg) a;
                    Parcel T2 = okgVar2.T(okgVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        aogVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        aogVar = queryLocalInterface2 instanceof aog ? (aog) queryLocalInterface2 : new aog(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    g9a g9aVar = new g9a(aogVar, context);
                    this.c = g9aVar;
                    c7i.g("PrecacheManager", "The log tag cannot be null or empty.");
                    grg grgVar = this.j;
                    if (grgVar != null) {
                        grgVar.f = g9aVar;
                        grgVar.c.post(new sqg(grgVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    u1h u1hVar = new u1h(context, newFixedThreadPool instanceof lpi ? (lpi) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new ypi((ScheduledExecutorService) newFixedThreadPool) : new lpi(newFixedThreadPool));
                    c7i.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = u1hVar.c;
                    u1h.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!u1hVar.f && connectivityManager != null && re.b(u1hVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            u1hVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), u1hVar.b);
                        u1hVar.f = true;
                    }
                    bkg bkgVar = new bkg();
                    this.g = bkgVar;
                    try {
                        okg okgVar3 = (okg) a;
                        Parcel R = okgVar3.R();
                        rtg.d(R, bkgVar);
                        okgVar3.V(R, 3);
                        bkgVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(he1Var.x).isEmpty()) {
                            dg6 dg6Var = l;
                            Log.i(dg6Var.a, dg6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            eog eogVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            eogVar.getClass();
                            eog.f.b(vd4.q(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(ali.a((String) it2.next()));
                            }
                            eog.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(eogVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (eogVar.c) {
                                for (String str2 : linkedHashSet) {
                                    vng vngVar = (vng) eogVar.c.get(ali.a(str2));
                                    if (vngVar != null) {
                                        hashMap2.put(str2, vngVar);
                                    }
                                }
                                eogVar.c.clear();
                                eogVar.c.putAll(hashMap2);
                            }
                            eog.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(eogVar.c.keySet())), new Object[0]);
                            synchronized (eogVar.d) {
                                eogVar.d.clear();
                                eogVar.d.addAll(linkedHashSet);
                            }
                            eogVar.m();
                        }
                        mb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new pcb(this, (byte) 15));
                        bre b2 = cre.b();
                        b2.a = new cla(mb4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 23);
                        b2.c = new a94[]{esg.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        mb4Var.e(0, b2.a()).addOnSuccessListener(new oqf(this));
                    } catch (RemoteException e) {
                        cp3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    cp3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                cp3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            cp3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ee1 c(Context context) {
        c7i.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    he1 castOptions = d.getCastOptions(applicationContext);
                    mb4 mb4Var = new mb4(applicationContext, mb4.u, lp.g, c35.c);
                    try {
                        n = new ee1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new ypg(applicationContext, sx6.d(applicationContext), castOptions, mb4Var), mb4Var);
                    } catch (xh7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            m13 a = hcg.a(context);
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
            cp3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final kx6 a() {
        c7i.e("Must be called from the main thread.");
        try {
            okg okgVar = (okg) this.b;
            Parcel T = okgVar.T(okgVar.R(), 1);
            Bundle bundle = (Bundle) rtg.a(T, Bundle.CREATOR);
            T.recycle();
            return kx6.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", ykg.class.getSimpleName());
            return null;
        }
    }

    public final g9a b() {
        c7i.e("Must be called from the main thread.");
        return this.c;
    }
}
