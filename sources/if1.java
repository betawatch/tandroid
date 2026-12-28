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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class if1 implements l0f {
    public final yd3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final il2 e;
    public final il2 f;

    public if1(Context context, il2 il2Var, il2 il2Var2) {
        r36 r36Var = new r36();
        j70 j70Var = j70.a;
        r36Var.a(aj0.class, j70Var);
        r36Var.a(aa0.class, j70Var);
        q70 q70Var = q70.a;
        r36Var.a(al6.class, q70Var);
        r36Var.a(fc0.class, q70Var);
        k70 k70Var = k70.a;
        r36Var.a(zk2.class, k70Var);
        r36Var.a(ba0.class, k70Var);
        i70 i70Var = i70.a;
        r36Var.a(il.class, i70Var);
        r36Var.a(y90.class, i70Var);
        p70 p70Var = p70.a;
        r36Var.a(xk6.class, p70Var);
        r36Var.a(ec0.class, p70Var);
        l70 l70Var = l70.a;
        r36Var.a(xr2.class, l70Var);
        r36Var.a(ca0.class, l70Var);
        o70 o70Var = o70.a;
        r36Var.a(sb4.class, o70Var);
        r36Var.a(xb0.class, o70Var);
        n70 n70Var = n70.a;
        r36Var.a(rb4.class, n70Var);
        r36Var.a(wb0.class, n70Var);
        r70 r70Var = r70.a;
        r36Var.a(cs7.class, r70Var);
        r36Var.a(hc0.class, r70Var);
        m70 m70Var = m70.a;
        r36Var.a(sa4.class, m70Var);
        r36Var.a(vb0.class, m70Var);
        r36Var.d = true;
        this.a = new yd3((Object) r36Var, (byte) 21);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(j71.c);
        this.e = il2Var2;
        this.f = il2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(h50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((as7) as7.a.get(r0)) != null) goto L21;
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
            vce.b("Property \"autoMetadata\" has not been set");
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
            vce.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = bs7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            vce.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = as7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                vce.b("Property \"autoMetadata\" has not been set");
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
                drh.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = as7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
