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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hf1 implements kfc {
    public final wl4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final zl2 e;
    public final zl2 f;

    public hf1(Context context, zl2 zl2Var, zl2 zl2Var2) {
        h36 h36Var = new h36();
        q60 q60Var = q60.a;
        h36Var.a(ki0.class, q60Var);
        h36Var.a(h90.class, q60Var);
        x60 x60Var = x60.a;
        h36Var.a(xk6.class, x60Var);
        h36Var.a(mb0.class, x60Var);
        r60 r60Var = r60.a;
        h36Var.a(rl2.class, r60Var);
        h36Var.a(i90.class, r60Var);
        p60 p60Var = p60.a;
        h36Var.a(wk.class, p60Var);
        h36Var.a(f90.class, p60Var);
        w60 w60Var = w60.a;
        h36Var.a(uk6.class, w60Var);
        h36Var.a(lb0.class, w60Var);
        s60 s60Var = s60.a;
        h36Var.a(ms2.class, s60Var);
        h36Var.a(j90.class, s60Var);
        v60 v60Var = v60.a;
        h36Var.a(ab4.class, v60Var);
        h36Var.a(eb0.class, v60Var);
        u60 u60Var = u60.a;
        h36Var.a(za4.class, u60Var);
        h36Var.a(db0.class, u60Var);
        y60 y60Var = y60.a;
        h36Var.a(ur7.class, y60Var);
        h36Var.a(ob0.class, y60Var);
        t60 t60Var = t60.a;
        h36Var.a(da4.class, t60Var);
        h36Var.a(cb0.class, t60Var);
        h36Var.d = true;
        this.a = new wl4((Object) h36Var, (byte) 12);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(c71.c);
        this.e = zl2Var2;
        this.f = zl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(o40.j("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((sr7) sr7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ab0 a(ab0 ab0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        za0 c = ab0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            prb.b("Property \"autoMetadata\" has not been set");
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
            prb.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = tr7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            prb.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = sr7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                prb.b("Property \"autoMetadata\" has not been set");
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
                z3f.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = sr7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
