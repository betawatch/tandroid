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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oe1 implements lcf {
    public final kg4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final aj2 e;
    public final aj2 f;

    public oe1(Context context, aj2 aj2Var, aj2 aj2Var2) {
        fy5 fy5Var = new fy5();
        d70 d70Var = d70.a;
        fy5Var.a(ti0.class, d70Var);
        fy5Var.a(u90.class, d70Var);
        k70 k70Var = k70.a;
        fy5Var.a(zf6.class, k70Var);
        fy5Var.a(zb0.class, k70Var);
        e70 e70Var = e70.a;
        fy5Var.a(si2.class, e70Var);
        fy5Var.a(v90.class, e70Var);
        c70 c70Var = c70.a;
        fy5Var.a(kl.class, c70Var);
        fy5Var.a(s90.class, c70Var);
        j70 j70Var = j70.a;
        fy5Var.a(wf6.class, j70Var);
        fy5Var.a(yb0.class, j70Var);
        f70 f70Var = f70.a;
        fy5Var.a(mp2.class, f70Var);
        fy5Var.a(w90.class, f70Var);
        i70 i70Var = i70.a;
        fy5Var.a(a84.class, i70Var);
        fy5Var.a(rb0.class, i70Var);
        h70 h70Var = h70.a;
        fy5Var.a(z74.class, h70Var);
        fy5Var.a(qb0.class, h70Var);
        l70 l70Var = l70.a;
        fy5Var.a(nm7.class, l70Var);
        fy5Var.a(bc0.class, l70Var);
        g70 g70Var = g70.a;
        fy5Var.a(a74.class, g70Var);
        fy5Var.a(pb0.class, g70Var);
        fy5Var.d = true;
        this.a = new kg4(fy5Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(s61.c);
        this.e = aj2Var2;
        this.f = aj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((lm7) lm7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nb0 a(nb0 nb0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        mb0 c = nb0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            fce.b("Property \"autoMetadata\" has not been set");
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
            fce.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = mm7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            fce.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = lm7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                fce.b("Property \"autoMetadata\" has not been set");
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
                e3i.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = lm7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
