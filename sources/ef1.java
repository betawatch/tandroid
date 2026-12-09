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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ef1 implements qdc {
    public final wr3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final nl2 e;
    public final nl2 f;

    public ef1(Context context, nl2 nl2Var, nl2 nl2Var2) {
        l26 l26Var = new l26();
        p60 p60Var = p60.a;
        l26Var.a(ji0.class, p60Var);
        l26Var.a(g90.class, p60Var);
        w60 w60Var = w60.a;
        l26Var.a(ak6.class, w60Var);
        l26Var.a(lb0.class, w60Var);
        q60 q60Var = q60.a;
        l26Var.a(fl2.class, q60Var);
        l26Var.a(h90.class, q60Var);
        o60 o60Var = o60.a;
        l26Var.a(wk.class, o60Var);
        l26Var.a(e90.class, o60Var);
        v60 v60Var = v60.a;
        l26Var.a(xj6.class, v60Var);
        l26Var.a(kb0.class, v60Var);
        r60 r60Var = r60.a;
        l26Var.a(bs2.class, r60Var);
        l26Var.a(i90.class, r60Var);
        u60 u60Var = u60.a;
        l26Var.a(la4.class, u60Var);
        l26Var.a(db0.class, u60Var);
        t60 t60Var = t60.a;
        l26Var.a(ka4.class, t60Var);
        l26Var.a(cb0.class, t60Var);
        x60 x60Var = x60.a;
        l26Var.a(ir7.class, x60Var);
        l26Var.a(nb0.class, x60Var);
        s60 s60Var = s60.a;
        l26Var.a(o94.class, s60Var);
        l26Var.a(bb0.class, s60Var);
        l26Var.d = true;
        this.a = new wr3((Object) l26Var, (byte) 13);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(z61.c);
        this.e = nl2Var2;
        this.f = nl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(k10.i("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (((gr7) gr7.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final za0 a(za0 za0Var) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        ya0 c = za0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.h;
        if (hashMap2 == null) {
            bqb.d("Property \"autoMetadata\" has not been set");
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
            bqb.d("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = hr7.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.h;
        if (hashMap4 == null) {
            bqb.d("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = gr7.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.h;
            if (hashMap != null) {
                bqb.d("Property \"autoMetadata\" has not been set");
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
                e2f.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.b();
        }
        SparseArray sparseArray3 = gr7.a;
        subtype = 0;
        hashMap = (HashMap) c.h;
        if (hashMap != null) {
        }
    }
}
