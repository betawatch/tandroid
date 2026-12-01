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
public abstract class sgd {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final is9 a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile bgd e = null;

    public sgd(is9 is9Var, String str, Object obj) {
        if (((Uri) is9Var.b) == null) {
            te6.i("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = is9Var;
        String valueOf = String.valueOf((String) is9Var.c);
        this.c = str.length() != 0 ? valueOf.concat(str) : new String(valueOf);
        String valueOf2 = String.valueOf((String) is9Var.d);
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

    public static Object c(sid sidVar) {
        try {
            return sidVar.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return sidVar.zzp();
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
            h = Boolean.valueOf(h1f.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null) == 0);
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
            rmb.g("Must call PhenotypeFlag.init() first");
            return null;
        }
        boolean z = false;
        if (e() ? ((Boolean) c(new vy7("gms:phenotype:phenotype_flag:debug_bypass_phenotype"))).booleanValue() : false) {
            String str = this.b;
            Log.w("PhenotypeFlag", str.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(str) : new String("Bypass reading Phenotype values for flag: "));
        } else if (((Uri) this.a.b) != null) {
            if (this.e == null) {
                ContentResolver contentResolver = g.getContentResolver();
                Uri uri = (Uri) this.a.b;
                ConcurrentHashMap concurrentHashMap = bgd.h;
                bgd bgdVar = (bgd) concurrentHashMap.get(uri);
                if (bgdVar == null) {
                    bgdVar = new bgd(contentResolver, uri);
                    bgd bgdVar2 = (bgd) concurrentHashMap.putIfAbsent(uri, bgdVar);
                    if (bgdVar2 == null) {
                        bgdVar.a.registerContentObserver(bgdVar.b, false, bgdVar.c);
                    } else {
                        bgdVar = bgdVar2;
                    }
                }
                this.e = bgdVar;
            }
            String str2 = (String) c(new xhb(this, this.e, z, (byte) 12));
            if (str2 != null) {
                obj = d(str2);
                if (obj == null) {
                    return obj;
                }
                String str3 = this.c;
                if (e()) {
                    try {
                        b = yrf.b(g.getContentResolver(), str3);
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b = yrf.b(g.getContentResolver(), str3);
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
