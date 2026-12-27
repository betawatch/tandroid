// default package

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dqg {
    public static g57 a(dc3 dc3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        jc3 jc3Var;
        kkb kkbVar = new kkb(dc3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        v2h.l(parse, "The uri must be set.");
        jc3 jc3Var2 = new jc3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        jc3 jc3Var3 = jc3Var2;
        while (true) {
            try {
                hc3 hc3Var = new hc3(kkbVar, jc3Var3);
                try {
                    b = f81.b(hc3Var);
                    jc3Var = jc3Var2;
                } catch (nu5 e) {
                    e = e;
                }
                try {
                    hn6 hn6Var = new hn6(-1L, jc3Var, SystemClock.elapsedRealtime());
                    hn6Var.d = kkbVar.c;
                    hn6Var.e = kkbVar.d;
                    hn6Var.g = b.length;
                    in6 in6Var = new in6(hn6Var);
                    ts4 ts4Var = new ts4((Object) b, (byte) 10);
                    ts4Var.c = in6Var;
                    g57 g57Var = new g57(ts4Var);
                    ufe.h(hc3Var);
                    return g57Var;
                } catch (nu5 e2) {
                    e = e2;
                    jc3Var2 = jc3Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i++;
                        ic3 a = jc3Var3.a();
                        a.a = Uri.parse(str2);
                        jc3Var3 = a.a();
                        ufe.h(hc3Var);
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        ufe.h(hc3Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    ufe.h(hc3Var);
                    throw th32;
                }
                ufe.h(hc3Var);
            } catch (Exception e3) {
                throw new h57(jc3Var2, kkbVar.c, kkbVar.a.getResponseHeaders(), kkbVar.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean c(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
