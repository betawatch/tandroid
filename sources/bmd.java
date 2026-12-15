// default package

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class bmd {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final cn9 a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile kld e = null;

    public bmd(cn9 cn9Var, String str, Object obj) {
        if (((Uri) cn9Var.c) == null) {
            hi6.j("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = cn9Var;
        String valueOf = String.valueOf((String) cn9Var.b);
        this.c = str.length() != 0 ? valueOf.concat(str) : new String(valueOf);
        String valueOf2 = String.valueOf((String) cn9Var.d);
        this.b = str.length() != 0 ? valueOf2.concat(str) : new String(valueOf2);
        this.d = obj;
    }

    public static void b(Context context) {
        Context applicationContext;
        if (g == null) {
            synchronized (f) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (g != context) {
                    h = null;
                }
                g = context;
            }
        }
    }

    public static Object c(bod bodVar) {
        try {
            return bodVar.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return bodVar.zzp();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    public static boolean e() {
        if (h == null) {
            Context context = g;
            if (context == null) {
                return false;
            }
            h = Boolean.valueOf(y6f.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null) == 0);
        }
        return h.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object obj;
        String b;
        Object obj2 = null;
        if (g == null) {
            trb.b("Must call PhenotypeFlag.init() first");
            return null;
        }
        if (e() ? ((Boolean) c(new zk9("gms:phenotype:phenotype_flag:debug_bypass_phenotype", (byte) 2))).booleanValue() : false) {
            String str = this.b;
            Log.w("PhenotypeFlag", str.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(str) : new String("Bypass reading Phenotype values for flag: "));
        } else if (((Uri) this.a.c) != null) {
            if (this.e == null) {
                ContentResolver contentResolver = g.getContentResolver();
                Uri uri = (Uri) this.a.c;
                ConcurrentHashMap concurrentHashMap = kld.h;
                kld kldVar = (kld) concurrentHashMap.get(uri);
                if (kldVar == null) {
                    kldVar = new kld(contentResolver, uri);
                    kld kldVar2 = (kld) concurrentHashMap.putIfAbsent(uri, kldVar);
                    if (kldVar2 == null) {
                        kldVar.a.registerContentObserver(kldVar.b, false, kldVar.c);
                    } else {
                        kldVar = kldVar2;
                    }
                }
                this.e = kldVar;
            }
            String str2 = (String) c(new fza(this, this.e, (byte) 13));
            if (str2 != null) {
                obj = d(str2);
                if (obj == null) {
                    return obj;
                }
                String str3 = this.c;
                if (e()) {
                    try {
                        b = ixf.b(g.getContentResolver(), str3);
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b = ixf.b(g.getContentResolver(), str3);
                        } finally {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    }
                    if (b != null) {
                        obj2 = d(b);
                    }
                }
                return obj2 != null ? obj2 : this.d;
            }
        }
        obj = null;
        if (obj == null) {
        }
    }

    public abstract Object d(String str);
}
