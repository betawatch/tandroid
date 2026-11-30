// default package

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ugf {
    public static final Charset b = Charset.forName("UTF-8");
    public static final er9 c;
    public static final er9 d;
    public static final ConcurrentHashMap e;
    public static final HashMap f;
    public static Boolean g;
    public static Long h;
    public static final xgd i;
    public final Context a;

    static {
        er9 er9Var = new er9(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:samplingrules_", "LogSamplingRules__", (byte) 21);
        c = er9Var;
        d = new er9(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:sampling_", "LogSampling__", (byte) 21);
        e = new ConcurrentHashMap();
        f = new HashMap();
        g = null;
        h = null;
        i = new xgd(er9Var, "enable_log_sampling_rules", Boolean.FALSE, (byte) 0);
    }

    public ugf(Context context) {
        this.a = context;
        if (context != null) {
            ofd.b(context);
        }
    }

    public static long a(long j, String str) {
        if (str == null || str.isEmpty()) {
            return lcf.c(ByteBuffer.allocate(8).putLong(j).array());
        }
        byte[] bytes = str.getBytes(b);
        ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 8);
        allocate.put(bytes);
        allocate.putLong(j);
        return lcf.c(allocate.array());
    }

    public static boolean b(long j, long j2, long j3) {
        if (j2 < 0 || j3 <= 0) {
            return true;
        }
        if (j < 0) {
            j = ((j & Long.MAX_VALUE) % j3) + (Long.MAX_VALUE % j3) + 1;
        }
        return j % j3 < j2;
    }

    public static boolean c(Context context) {
        Boolean bool = g;
        if (bool == null) {
            bool = Boolean.valueOf(x7d.a(context).a.checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
            g = bool;
        }
        return bool.booleanValue();
    }

    public static long d(Context context) {
        Object obj;
        long j = 0;
        Long l = 0L;
        Long l2 = h;
        if (l2 != null) {
            l = l2;
        } else {
            if (context == null) {
                return 0L;
            }
            if (c(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = vqf.a;
                synchronized (vqf.class) {
                    vqf.c(contentResolver);
                    obj = vqf.k;
                }
                HashMap hashMap = vqf.i;
                Long l3 = (Long) vqf.a(hashMap, "android_id", l);
                if (l3 != null) {
                    j = l3.longValue();
                } else {
                    String b2 = vqf.b(contentResolver, "android_id");
                    if (b2 != null) {
                        try {
                            long parseLong = Long.parseLong(b2);
                            l3 = Long.valueOf(parseLong);
                            j = parseLong;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    vqf.e(obj, hashMap, "android_id", l3);
                }
                l = Long.valueOf(j);
            }
            h = l;
        }
        return l.longValue();
    }
}
