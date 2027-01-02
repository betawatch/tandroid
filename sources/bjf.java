// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bjf {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static WeakReference c;

    public static void a(int i, String str) {
        String d = d(i, str);
        g().edit().remove(d.concat("_date")).remove(d.concat("_bot")).remove(d.concat("_accepted")).apply();
        Runnable runnable = (Runnable) a.remove(d);
        if (runnable != null) {
            pm.r(runnable);
        }
    }

    public static void b(int i, String str, long j) {
        String d = d(i, str);
        HashMap hashMap = b;
        Long l = (Long) hashMap.get(d);
        if (l == null || SystemClock.elapsedRealtime() >= l.longValue()) {
            rd7 w1 = rd7.w1(i);
            w8d b2 = w1.b2(Long.valueOf(j));
            byte b3 = 1;
            if (b2 == null) {
                b2 = hg7.c0(i).l0(j);
                w1.n4(b2, true, false);
            }
            w8d w8dVar = b2;
            if (w8dVar == null) {
                a(i, str);
                return;
            }
            String r = hif.r(w8dVar);
            hashMap.put(d, Long.MAX_VALUE);
            ji jiVar = new ji(d, i, str, r, j);
            Pattern pattern = ajf.a;
            s6e s6eVar = new s6e();
            s6eVar.username = str;
            s6eVar.peer = rd7.r1(w8dVar);
            ConnectionsManager.getInstance(i).sendRequest(s6eVar, new l45(jiVar, b3), 1024);
        }
    }

    public static boolean c(int i, String str) {
        String d = d(i, str);
        int i2 = g().getInt(d.concat("_date"), 0);
        return i2 != 0 && ConnectionsManager.getInstance(i).getCurrentTime() - i2 < (g().getBoolean(d.concat("_accepted"), false) ? 86400 : 900);
    }

    public static String d(int i, String str) {
        return yhf.h(i).e() + "_" + str.toLowerCase(Locale.ROOT);
    }

    public static long e(int i, String str) {
        if (c(i, str)) {
            return g().getLong(d(i, str).concat("_bot"), 0L);
        }
        return 0L;
    }

    public static void f(int i, long j, String str, int i2) {
        String d = d(i, str);
        HashMap hashMap = a;
        Runnable runnable = (Runnable) hashMap.remove(d);
        if (runnable != null) {
            pm.r(runnable);
        }
        if (i2 >= 48) {
            return;
        }
        j01 j01Var = new j01((Object) d, i, (Object) str, (Object) r4, i2, (byte) 11);
        Runnable[] runnableArr = {j01Var};
        hashMap.put(d, j01Var);
        pm.i3(runnableArr[0], j);
    }

    public static SharedPreferences g() {
        return a.b.getSharedPreferences("username_bot_payments", 0);
    }

    public static void h(int i, String str, long j) {
        String d = d(i, str);
        g().edit().putLong(d.concat("_bot"), j).apply();
        if (j != 0) {
            f(i, 5000L, str, 0);
            return;
        }
        Runnable runnable = (Runnable) a.remove(d);
        if (runnable != null) {
            pm.r(runnable);
        }
    }
}
