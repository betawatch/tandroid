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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ue1 implements kcf {
    public final bn3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final wj2 e;
    public final wj2 f;

    public ue1(Context context, wj2 wj2Var, wj2 wj2Var2) {
        h06 h06Var = new h06();
        e70 e70Var = e70.a;
        h06Var.a(ui0.class, e70Var);
        h06Var.a(v90.class, e70Var);
        l70 l70Var = l70.a;
        h06Var.a(ei6.class, l70Var);
        h06Var.a(ac0.class, l70Var);
        f70 f70Var = f70.a;
        h06Var.a(oj2.class, f70Var);
        h06Var.a(w90.class, f70Var);
        d70 d70Var = d70.a;
        h06Var.a(kl.class, d70Var);
        h06Var.a(t90.class, d70Var);
        k70 k70Var = k70.a;
        h06Var.a(bi6.class, k70Var);
        h06Var.a(zb0.class, k70Var);
        g70 g70Var = g70.a;
        h06Var.a(iq2.class, g70Var);
        h06Var.a(x90.class, g70Var);
        j70 j70Var = j70.a;
        h06Var.a(s94.class, j70Var);
        h06Var.a(sb0.class, j70Var);
        i70 i70Var = i70.a;
        h06Var.a(r94.class, i70Var);
        h06Var.a(rb0.class, i70Var);
        m70 m70Var = m70.a;
        h06Var.a(bp7.class, m70Var);
        h06Var.a(cc0.class, m70Var);
        h70 h70Var = h70.a;
        h06Var.a(s84.class, h70Var);
        h06Var.a(qb0.class, h70Var);
        h06Var.d = true;
        this.a = new bn3((Object) h06Var, (byte) 14);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(y61.c);
        this.e = wj2Var2;
        this.f = wj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(c50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((zo7) zo7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ob0 a(ob0 ob0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        nb0 c = ob0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            une.b("Property \"autoMetadata\" has not been set");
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
            une.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = ap7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            une.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = zo7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                une.b("Property \"autoMetadata\" has not been set");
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
                b3i.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = zo7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
