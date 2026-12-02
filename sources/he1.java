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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class he1 implements jac {
    public final th4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final rk2 e;
    public final rk2 f;

    public he1(Context context, rk2 rk2Var, rk2 rk2Var2) {
        wz5 wz5Var = new wz5();
        r50 r50Var = r50.a;
        wz5Var.a(lh0.class, r50Var);
        wz5Var.a(i80.class, r50Var);
        y50 y50Var = y50.a;
        wz5Var.a(kh6.class, y50Var);
        wz5Var.a(na0.class, y50Var);
        s50 s50Var = s50.a;
        wz5Var.a(jk2.class, s50Var);
        wz5Var.a(j80.class, s50Var);
        q50 q50Var = q50.a;
        wz5Var.a(bk.class, q50Var);
        wz5Var.a(g80.class, q50Var);
        x50 x50Var = x50.a;
        wz5Var.a(hh6.class, x50Var);
        wz5Var.a(ma0.class, x50Var);
        t50 t50Var = t50.a;
        wz5Var.a(er2.class, t50Var);
        wz5Var.a(k80.class, t50Var);
        w50 w50Var = w50.a;
        wz5Var.a(j94.class, w50Var);
        wz5Var.a(fa0.class, w50Var);
        v50 v50Var = v50.a;
        wz5Var.a(i94.class, v50Var);
        wz5Var.a(ea0.class, v50Var);
        z50 z50Var = z50.a;
        wz5Var.a(to7.class, z50Var);
        wz5Var.a(pa0.class, z50Var);
        u50 u50Var = u50.a;
        wz5Var.a(l84.class, u50Var);
        wz5Var.a(da0.class, u50Var);
        wz5Var.d = true;
        this.a = new th4((Object) wz5Var, (byte) 12);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(c61.c);
        this.e = rk2Var2;
        this.f = rk2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(m00.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((ro7) ro7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ba0 a(ba0 ba0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        aa0 c = ba0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            rmb.g("Property \"autoMetadata\" has not been set");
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
            rmb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = so7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            rmb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = ro7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                rmb.g("Property \"autoMetadata\" has not been set");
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
                nye.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = ro7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
