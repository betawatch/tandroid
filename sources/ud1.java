// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ud1 implements b9c {
    public final bj4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final yj2 e;
    public final yj2 f;

    public ud1(Context context, yj2 yj2Var, yj2 yj2Var2) {
        zy5 zy5Var = new zy5();
        h50 h50Var = h50.a;
        zy5Var.a(bh0.class, h50Var);
        zy5Var.a(y70.class, h50Var);
        o50 o50Var = o50.a;
        zy5Var.a(ng6.class, o50Var);
        zy5Var.a(da0.class, o50Var);
        i50 i50Var = i50.a;
        zy5Var.a(qj2.class, i50Var);
        zy5Var.a(z70.class, i50Var);
        g50 g50Var = g50.a;
        zy5Var.a(ck.class, g50Var);
        zy5Var.a(w70.class, g50Var);
        n50 n50Var = n50.a;
        zy5Var.a(kg6.class, n50Var);
        zy5Var.a(ca0.class, n50Var);
        j50 j50Var = j50.a;
        zy5Var.a(lq2.class, j50Var);
        zy5Var.a(a80.class, j50Var);
        m50 m50Var = m50.a;
        zy5Var.a(o84.class, m50Var);
        zy5Var.a(v90.class, m50Var);
        l50 l50Var = l50.a;
        zy5Var.a(n84.class, l50Var);
        zy5Var.a(u90.class, l50Var);
        p50 p50Var = p50.a;
        zy5Var.a(tn7.class, p50Var);
        zy5Var.a(fa0.class, p50Var);
        k50 k50Var = k50.a;
        zy5Var.a(q74.class, k50Var);
        zy5Var.a(t90.class, k50Var);
        zy5Var.d = true;
        this.a = new bj4((Object) zy5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(r51.c);
        this.e = yj2Var2;
        this.f = yj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b00.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((rn7) rn7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r90 a(r90 r90Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        q90 c = r90Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            llb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap2.put("sdk-version", String.valueOf(i));
        c.a("model", Build.MODEL);
        c.a("hardware", Build.HARDWARE);
        c.a("device", Build.DEVICE);
        c.a("product", Build.PRODUCT);
        c.a("os-uild", Build.ID);
        c.a("manufacturer", Build.MANUFACTURER);
        c.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap hashMap3 = (HashMap) c.h;
        if (hashMap3 == null) {
            llb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = sn7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            llb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = rn7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                llb.g("Property \"autoMetadata\" has not been set");
                return null;
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            c.a("country", Locale.getDefault().getCountry());
            c.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c.a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                jxe.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = rn7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
