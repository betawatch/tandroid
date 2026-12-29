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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jf1 implements d4f {
    public final zd3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final jl2 e;
    public final jl2 f;

    public jf1(Context context, jl2 jl2Var, jl2 jl2Var2) {
        s36 s36Var = new s36();
        j70 j70Var = j70.a;
        s36Var.a(aj0.class, j70Var);
        s36Var.a(aa0.class, j70Var);
        q70 q70Var = q70.a;
        s36Var.a(vl6.class, q70Var);
        s36Var.a(fc0.class, q70Var);
        k70 k70Var = k70.a;
        s36Var.a(al2.class, k70Var);
        s36Var.a(ba0.class, k70Var);
        i70 i70Var = i70.a;
        s36Var.a(il.class, i70Var);
        s36Var.a(y90.class, i70Var);
        p70 p70Var = p70.a;
        s36Var.a(sl6.class, p70Var);
        s36Var.a(ec0.class, p70Var);
        l70 l70Var = l70.a;
        s36Var.a(yr2.class, l70Var);
        s36Var.a(ca0.class, l70Var);
        o70 o70Var = o70.a;
        s36Var.a(tb4.class, o70Var);
        s36Var.a(xb0.class, o70Var);
        n70 n70Var = n70.a;
        s36Var.a(sb4.class, n70Var);
        s36Var.a(wb0.class, n70Var);
        r70 r70Var = r70.a;
        s36Var.a(ht7.class, r70Var);
        s36Var.a(hc0.class, r70Var);
        m70 m70Var = m70.a;
        s36Var.a(ta4.class, m70Var);
        s36Var.a(vb0.class, m70Var);
        s36Var.d = true;
        this.a = new zd3((Object) s36Var, (byte) 21);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(k71.c);
        this.e = jl2Var2;
        this.f = jl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(h50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((ft7) ft7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tb0 a(tb0 tb0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        sb0 c = tb0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            rfe.b("Property \"autoMetadata\" has not been set");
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
            rfe.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = gt7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            rfe.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = ft7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                rfe.b("Property \"autoMetadata\" has not been set");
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
                wuh.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = ft7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
