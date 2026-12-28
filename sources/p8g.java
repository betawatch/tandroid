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
public abstract class p8g {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final y7g a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile b8g e = null;

    public p8g(y7g y7gVar, String str, Object obj) {
        if (((Uri) y7gVar.b) == null) {
            ji6.l("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = y7gVar;
        String valueOf = String.valueOf((String) y7gVar.c);
        this.c = str.length() != 0 ? valueOf.concat(str) : new String(valueOf);
        String valueOf2 = String.valueOf((String) y7gVar.d);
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

    public static Object c(pag pagVar) {
        try {
            return pagVar.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return pagVar.zzp();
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
            h = Boolean.valueOf(muh.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null) == 0);
        }
        return h.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object obj;
        String b;
        Object obj2 = null;
        if (g == null) {
            vce.b("Must call PhenotypeFlag.init() first");
            return null;
        }
        boolean z = false;
        if (e() ? ((Boolean) c(new gx5("gms:phenotype:phenotype_flag:debug_bypass_phenotype", z))).booleanValue() : false) {
            String str = this.b;
            Log.w("PhenotypeFlag", str.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(str) : new String("Bypass reading Phenotype values for flag: "));
        } else if (((Uri) this.a.b) != null) {
            if (this.e == null) {
                ContentResolver contentResolver = g.getContentResolver();
                Uri uri = (Uri) this.a.b;
                ConcurrentHashMap concurrentHashMap = b8g.h;
                b8g b8gVar = (b8g) concurrentHashMap.get(uri);
                if (b8gVar == null) {
                    b8gVar = new b8g(contentResolver, uri);
                    b8g b8gVar2 = (b8g) concurrentHashMap.putIfAbsent(uri, b8gVar);
                    if (b8gVar2 == null) {
                        b8gVar.a.registerContentObserver(b8gVar.b, false, b8gVar.c);
                    } else {
                        b8gVar = b8gVar2;
                    }
                }
                this.e = b8gVar;
            }
            String str2 = (String) c(new ck9(this, this.e, z, (byte) 20));
            if (str2 != null) {
                obj = d(str2);
                if (obj == null) {
                    return obj;
                }
                String str3 = this.c;
                if (e()) {
                    try {
                        b = qji.b(g.getContentResolver(), str3);
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b = qji.b(g.getContentResolver(), str3);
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
