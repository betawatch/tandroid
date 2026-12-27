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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qg1 implements c8e {
    public final al3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final wn2 e;
    public final wn2 f;

    public qg1(Context context, wn2 wn2Var, wn2 wn2Var2) {
        m96 m96Var = new m96();
        z70 z70Var = z70.a;
        m96Var.c(tj0.class, z70Var);
        m96Var.c(qa0.class, z70Var);
        g80 g80Var = g80.a;
        m96Var.c(fr6.class, g80Var);
        m96Var.c(vc0.class, g80Var);
        a80 a80Var = a80.a;
        m96Var.c(on2.class, a80Var);
        m96Var.c(ra0.class, a80Var);
        y70 y70Var = y70.a;
        m96Var.c(vl.class, y70Var);
        m96Var.c(oa0.class, y70Var);
        f80 f80Var = f80.a;
        m96Var.c(cr6.class, f80Var);
        m96Var.c(uc0.class, f80Var);
        b80 b80Var = b80.a;
        m96Var.c(lu2.class, b80Var);
        m96Var.c(sa0.class, b80Var);
        e80 e80Var = e80.a;
        m96Var.c(hf4.class, e80Var);
        m96Var.c(nc0.class, e80Var);
        d80 d80Var = d80.a;
        m96Var.c(gf4.class, d80Var);
        m96Var.c(mc0.class, d80Var);
        h80 h80Var = h80.a;
        m96Var.c(uy7.class, h80Var);
        m96Var.c(xc0.class, h80Var);
        c80 c80Var = c80.a;
        m96Var.c(ge4.class, c80Var);
        m96Var.c(lc0.class, c80Var);
        m96Var.d = true;
        this.a = new al3((Object) m96Var, (byte) 14);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(m81.c);
        this.e = wn2Var2;
        this.f = wn2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(w50.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((sy7) sy7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jc0 a(jc0 jc0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        ic0 c = jc0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            ujd.b("Property \"autoMetadata\" has not been set");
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
            ujd.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = ty7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            ujd.b("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = sy7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                ujd.b("Property \"autoMetadata\" has not been set");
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
                xyg.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = sy7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
