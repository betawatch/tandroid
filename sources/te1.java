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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class te1 implements cbc {
    public final co4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final el2 e;
    public final el2 f;

    public te1(Context context, el2 el2Var, el2 el2Var2) {
        r06 r06Var = new r06();
        e60 e60Var = e60.a;
        r06Var.a(yh0.class, e60Var);
        r06Var.a(v80.class, e60Var);
        l60 l60Var = l60.a;
        r06Var.a(fi6.class, l60Var);
        r06Var.a(ab0.class, l60Var);
        f60 f60Var = f60.a;
        r06Var.a(wk2.class, f60Var);
        r06Var.a(w80.class, f60Var);
        d60 d60Var = d60.a;
        r06Var.a(jk.class, d60Var);
        r06Var.a(t80.class, d60Var);
        k60 k60Var = k60.a;
        r06Var.a(ci6.class, k60Var);
        r06Var.a(za0.class, k60Var);
        g60 g60Var = g60.a;
        r06Var.a(rr2.class, g60Var);
        r06Var.a(x80.class, g60Var);
        j60 j60Var = j60.a;
        r06Var.a(ea4.class, j60Var);
        r06Var.a(sa0.class, j60Var);
        i60 i60Var = i60.a;
        r06Var.a(da4.class, i60Var);
        r06Var.a(ra0.class, i60Var);
        m60 m60Var = m60.a;
        r06Var.a(jp7.class, m60Var);
        r06Var.a(cb0.class, m60Var);
        h60 h60Var = h60.a;
        r06Var.a(g94.class, h60Var);
        r06Var.a(qa0.class, h60Var);
        r06Var.d = true;
        this.a = new co4((Object) r06Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(o61.c);
        this.e = el2Var2;
        this.f = el2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(z00.i("Invalid url: ", str), e);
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
    public final oa0 a(oa0 oa0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        na0 c = oa0Var.c();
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
                lze.b("CctTransportBackend", "Unable to find version code for package", e);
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
