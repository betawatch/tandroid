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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class te1 implements e8c {
    public final dj4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final wk2 e;
    public final wk2 f;

    public te1(Context context, wk2 wk2Var, wk2 wk2Var2) {
        ry5 ry5Var = new ry5();
        h60 h60Var = h60.a;
        ry5Var.a(bi0.class, h60Var);
        ry5Var.a(y80.class, h60Var);
        o60 o60Var = o60.a;
        ry5Var.a(dg6.class, o60Var);
        ry5Var.a(db0.class, o60Var);
        i60 i60Var = i60.a;
        ry5Var.a(ok2.class, i60Var);
        ry5Var.a(z80.class, i60Var);
        g60 g60Var = g60.a;
        ry5Var.a(cl.class, g60Var);
        ry5Var.a(w80.class, g60Var);
        n60 n60Var = n60.a;
        ry5Var.a(ag6.class, n60Var);
        ry5Var.a(cb0.class, n60Var);
        j60 j60Var = j60.a;
        ry5Var.a(hr2.class, j60Var);
        ry5Var.a(a90.class, j60Var);
        m60 m60Var = m60.a;
        ry5Var.a(g94.class, m60Var);
        ry5Var.a(va0.class, m60Var);
        l60 l60Var = l60.a;
        ry5Var.a(f94.class, l60Var);
        ry5Var.a(ua0.class, l60Var);
        p60 p60Var = p60.a;
        ry5Var.a(mn7.class, p60Var);
        ry5Var.a(fb0.class, p60Var);
        k60 k60Var = k60.a;
        ry5Var.a(i84.class, k60Var);
        ry5Var.a(ta0.class, k60Var);
        ry5Var.d = true;
        this.a = new dj4((Object) ry5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(q61.c);
        this.e = wk2Var2;
        this.f = wk2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b10.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((kn7) kn7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ra0 a(ra0 ra0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        qa0 c = ra0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            okb.g("Property \"autoMetadata\" has not been set");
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
            okb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = ln7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            okb.g("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = kn7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                okb.g("Property \"autoMetadata\" has not been set");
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
                zve.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = kn7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
