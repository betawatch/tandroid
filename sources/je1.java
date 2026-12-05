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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class je1 {
    public static final ui6 l = new ui6("CastContext", null);
    public static final Object m = new Object();
    public static volatile je1 n;
    public final Context a;
    public final mkd b;
    public final vga c;
    public final vid d;
    public final me1 e;
    public final sd4 f;
    public final ojd g;
    public final snd h;
    public final List i;
    public final yqd j;
    public final dkd k;

    public je1(Context context, me1 me1Var, List list, qpd qpdVar, sd4 sd4Var) {
        qld qldVar;
        ond ondVar;
        LinkProperties linkProperties;
        this.a = context;
        this.e = me1Var;
        this.f = sd4Var;
        this.i = list;
        this.h = new snd(context);
        this.j = qpdVar.e;
        if (TextUtils.isEmpty(me1Var.a)) {
            this.k = null;
        } else {
            this.k = new dkd(context, me1Var, qpdVar);
        }
        HashMap hashMap = new HashMap();
        dkd dkdVar = this.k;
        if (dkdVar != null) {
            hashMap.put(dkdVar.b, dkdVar.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dkd dkdVar2 = (dkd) it.next();
                n4f.i(dkdVar2, "Additional SessionProvider must not be null.");
                String str = dkdVar2.b;
                n4f.g(str, "Category for SessionProvider must not be null or empty string.");
                n4f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, dkdVar2.c);
            }
        }
        me1Var.G = new l9f(1);
        try {
            mkd a = sjd.a(context, me1Var, qpdVar, hashMap);
            this.b = a;
            try {
                bkd bkdVar = (bkd) a;
                Parcel T = bkdVar.T(bkdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    qldVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    qldVar = queryLocalInterface instanceof qld ? (qld) queryLocalInterface : new qld(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                T.recycle();
                this.d = new vid(qldVar);
                try {
                    bkd bkdVar2 = (bkd) a;
                    Parcel T2 = bkdVar2.T(bkdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        ondVar = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        ondVar = queryLocalInterface2 instanceof ond ? (ond) queryLocalInterface2 : new ond(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    T2.recycle();
                    vga vgaVar = new vga(ondVar, context);
                    this.c = vgaVar;
                    n4f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    yqd yqdVar = this.j;
                    if (yqdVar != null) {
                        yqdVar.f = vgaVar;
                        yqdVar.c.post(new kqd(yqdVar, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    n1e n1eVar = new n1e(context, newFixedThreadPool instanceof jpf ? (jpf) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new wpf((ScheduledExecutorService) newFixedThreadPool) : new jpf(newFixedThreadPool));
                    n4f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = n1eVar.c;
                    n1e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!n1eVar.f && connectivityManager != null && es.b(n1eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            n1eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), n1eVar.b);
                        n1eVar.f = true;
                    }
                    ojd ojdVar = new ojd();
                    this.g = ojdVar;
                    try {
                        bkd bkdVar3 = (bkd) a;
                        Parcel R = bkdVar3.R();
                        itd.d(R, ojdVar);
                        bkdVar3.V(R, 3);
                        ojdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(me1Var.x).isEmpty()) {
                            ui6 ui6Var = l;
                            Log.i(ui6Var.a, ui6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            snd sndVar = this.h;
                            List unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            sndVar.getClass();
                            snd.f.b(tg4.o(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(ref.a((String) it2.next()));
                            }
                            snd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(sndVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (sndVar.c) {
                                for (String str2 : linkedHashSet) {
                                    jnd jndVar = (jnd) sndVar.c.get(ref.a(str2));
                                    if (jndVar != null) {
                                        hashMap2.put(str2, jndVar);
                                    }
                                }
                                sndVar.c.clear();
                                sndVar.c.putAll(hashMap2);
                            }
                            snd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(sndVar.c.keySet())), new Object[0]);
                            synchronized (sndVar.d) {
                                sndVar.d.clear();
                                sndVar.d.addAll(linkedHashSet);
                            }
                            sndVar.m();
                        }
                        sd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new egd((Object) this, (byte) 8));
                        grb b2 = hrb.b();
                        hpe hpeVar = new hpe();
                        hpeVar.a = new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"};
                        b2.a = hpeVar;
                        b2.c = new ab4[]{lrd.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        sd4Var.e(0, b2.a()).addOnSuccessListener(new yhd(this));
                    } catch (RemoteException e) {
                        zt3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    zt3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                zt3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            zt3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static je1 c(Context context) {
        n4f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    me1 castOptions = d.getCastOptions(applicationContext);
                    sd4 sd4Var = new sd4(applicationContext, sd4.u, ko.g, z35.c);
                    try {
                        n = new je1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new qpd(applicationContext, t07.d(applicationContext), castOptions, sd4Var), sd4Var);
                    } catch (pl7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            uk0 a = obd.a(context);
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
            zt3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final l07 a() {
        n4f.e("Must be called from the main thread.");
        try {
            bkd bkdVar = (bkd) this.b;
            Parcel T = bkdVar.T(bkdVar.R(), 1);
            Bundle bundle = (Bundle) itd.a(T, Bundle.CREATOR);
            T.recycle();
            return l07.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", mkd.class.getSimpleName());
            return null;
        }
    }

    public final vga b() {
        n4f.e("Must be called from the main thread.");
        return this.c;
    }
}
