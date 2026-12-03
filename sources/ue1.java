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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ue1 implements cbc {
    public final do4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final fl2 e;
    public final fl2 f;

    public ue1(Context context, fl2 fl2Var, fl2 fl2Var2) {
        s06 s06Var = new s06();
        f60 f60Var = f60.a;
        s06Var.a(zh0.class, f60Var);
        s06Var.a(w80.class, f60Var);
        m60 m60Var = m60.a;
        s06Var.a(gi6.class, m60Var);
        s06Var.a(bb0.class, m60Var);
        g60 g60Var = g60.a;
        s06Var.a(xk2.class, g60Var);
        s06Var.a(x80.class, g60Var);
        e60 e60Var = e60.a;
        s06Var.a(kk.class, e60Var);
        s06Var.a(u80.class, e60Var);
        l60 l60Var = l60.a;
        s06Var.a(di6.class, l60Var);
        s06Var.a(ab0.class, l60Var);
        h60 h60Var = h60.a;
        s06Var.a(sr2.class, h60Var);
        s06Var.a(y80.class, h60Var);
        k60 k60Var = k60.a;
        s06Var.a(ea4.class, k60Var);
        s06Var.a(ta0.class, k60Var);
        j60 j60Var = j60.a;
        s06Var.a(da4.class, j60Var);
        s06Var.a(sa0.class, j60Var);
        n60 n60Var = n60.a;
        s06Var.a(jp7.class, n60Var);
        s06Var.a(db0.class, n60Var);
        i60 i60Var = i60.a;
        s06Var.a(h94.class, i60Var);
        s06Var.a(ra0.class, i60Var);
        s06Var.d = true;
        this.a = new do4((Object) s06Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(p61.c);
        this.e = fl2Var2;
        this.f = fl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(a10.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((hp7) hp7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pa0 a(pa0 pa0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        oa0 c = pa0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            knb.g("Property \"autoMetadata\" has not been set");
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
            knb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = ip7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            knb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = hp7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                knb.g("Property \"autoMetadata\" has not been set");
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
                kze.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = hp7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
