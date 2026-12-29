// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Pair;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qq0 {
    public static final WeakHashMap k = new WeakHashMap();
    public static KeyStore l;
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public String h;
    public j75 i;
    public kg2 j;

    public qq0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        f();
    }

    public static void a() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("2botbiometry_" + i, 0).edit().clear().apply();
        }
        k.clear();
    }

    public static qq0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        qq0 qq0Var = (qq0) weakHashMap.get(pair);
        if (qq0Var != null) {
            return qq0Var;
        }
        qq0 qq0Var2 = new qq0(context, i, j);
        weakHashMap.put(pair, qq0Var2);
        return qq0Var2;
    }

    public static void c(Activity activity, int i, ubf ubfVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ?>> it = sharedPreferences.getAll().entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            qq0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            ubfVar.a(new ArrayList());
        } else {
            cn7.c0(i).a.b(new ww6(i, arrayList, hashMap, ubfVar));
        }
    }

    public final SecretKey d() {
        if (l == null) {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            l = keyStore;
            keyStore.load(null);
        }
        KeyStore keyStore2 = l;
        StringBuilder sb = new StringBuilder("9bot_");
        long j = this.c;
        sb.append(j);
        if (keyStore2.containsAlias(sb.toString())) {
            return (SecretKey) l.getKey("9bot_" + j, null);
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(zt6.n(j, "9bot_"), 3);
        builder.setBlockModes("CBC");
        builder.setEncryptionPaddings("PKCS7Padding");
        builder.setUserAuthenticationRequired(true);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            builder.setUserAuthenticationParameters(60, 2);
        }
        if (i >= 24) {
            builder.setInvalidatedByBiometricEnrollment(true);
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(builder.build());
        return keyGenerator.generateKey();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject e() {
        String str;
        String string;
        JSONObject jSONObject = new JSONObject();
        Context context = this.a;
        try {
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (new dl0(new cl0(context)).a(15) == 0) {
            str = "unknown";
            if (str == null) {
                jSONObject.put("available", true);
                jSONObject.put(TeXSymbolParser.TYPE_ATTR, str);
            } else {
                jSONObject.put("available", false);
            }
            jSONObject.put("access_requested", this.f);
            jSONObject.put("access_granted", (this.e || this.d) ? false : true);
            jSONObject.put("token_saved", !TextUtils.isEmpty(this.g));
            SharedPreferences sharedPreferences = context.getSharedPreferences("2botbiometry_" + this.b, 0);
            StringBuilder sb = new StringBuilder("device_id");
            long j = this.c;
            sb.append(j);
            string = sharedPreferences.getString(sb.toString(), null);
            if (string == null) {
                byte[] bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                String n = zt6.n(j, "device_id");
                string = Utilities.f(bArr);
                edit.putString(n, string).apply();
            }
            jSONObject.put("device_id", string);
            return jSONObject;
        }
        str = null;
        if (str == null) {
        }
        jSONObject.put("access_requested", this.f);
        jSONObject.put("access_granted", (this.e || this.d) ? false : true);
        jSONObject.put("token_saved", !TextUtils.isEmpty(this.g));
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("2botbiometry_" + this.b, 0);
        StringBuilder sb2 = new StringBuilder("device_id");
        long j2 = this.c;
        sb2.append(j2);
        string = sharedPreferences2.getString(sb2.toString(), null);
        if (string == null) {
        }
        jSONObject.put("device_id", string);
        return jSONObject;
    }

    public final void f() {
        SharedPreferences l2 = oq1.l(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
        long j = this.c;
        this.g = l2.getString(String.valueOf(j), null);
        this.h = l2.getString(String.valueOf(j) + "_iv", null);
        boolean z = true;
        boolean z2 = this.g != null;
        this.e = z2;
        if (!z2) {
            if (!l2.getBoolean(j + "_requested", false)) {
                z = false;
            }
        }
        this.f = z;
        this.d = l2.getBoolean(j + "_disabled", false);
    }

    public final fl0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.w(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new fl0(cipher);
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, pbf pbfVar) {
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new j75(LaunchActivity.N1, pe.k(this.a), new oq0(this, (byte) 0));
            }
            fl0 g = g(z);
            k2d b2 = mk7.w1(this.b).b2(Long.valueOf(this.c));
            gl0 gl0Var = new gl0();
            gl0Var.a = faf.r(b2);
            gl0Var.c = fj6.M0(2131753710, null);
            gl0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                gl0Var.b = str;
            }
            gl0 a = gl0Var.a();
            if (g != null) {
                Cipher cipher = g.b;
                if (!z && Build.VERSION.SDK_INT >= 30) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            this.g = null;
                        } else {
                            this.g = Utilities.f(cipher.doFinal(str2.getBytes(StandardCharsets.UTF_8)));
                            this.h = Utilities.f(cipher.getIV());
                        }
                        i();
                        pbfVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        g = g(z);
                    }
                }
            }
            this.j = new kg2(pbfVar, (g == null || Build.VERSION.SDK_INT >= 30) ? null : g, (byte) 5);
            if (g == null || (i = Build.VERSION.SDK_INT) >= 30) {
                this.i.u(a, null);
                return;
            }
            j75 j75Var = this.i;
            j75Var.getClass();
            int a2 = lug.a(a, g);
            if ((a2 & ex7.d4) == 255) {
                ej6.j("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            } else if (i >= 30 || !lug.b(a2)) {
                j75Var.u(a, g);
            } else {
                ej6.j("Crypto-based authentication is not supported for device credential prior to API 30.");
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
            pbfVar.a(Boolean.FALSE, null, null);
        }
    }

    public final void i() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("2botbiometry_" + this.b, 0).edit();
        boolean z = this.f;
        long j = this.c;
        if (z) {
            edit.putBoolean(j + "_requested", true);
        } else {
            edit.remove(j + "_requested");
        }
        if (this.e) {
            String valueOf = String.valueOf(j);
            String str = this.g;
            if (str == null) {
                str = "";
            }
            edit.putString(valueOf, str);
            String str2 = String.valueOf(j) + "_iv";
            String str3 = this.h;
            edit.putString(str2, str3 != null ? str3 : "");
        } else {
            edit.remove(String.valueOf(j));
            edit.remove(String.valueOf(j) + "_iv");
        }
        if (this.d) {
            edit.putBoolean(j + "_disabled", true);
        } else {
            edit.remove(j + "_disabled");
        }
        edit.apply();
    }

    public final void j(String str, final String str2, final xi7 xi7Var) {
        h(str, false, str2, new pbf() { // from class: nq0
            @Override // pbf
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                el0 el0Var = (el0) obj2;
                fl0 fl0Var = (fl0) obj3;
                qq0 qq0Var = qq0.this;
                qq0Var.getClass();
                if (el0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            qq0Var.g = null;
                            qq0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                fl0Var = qq0Var.g(false);
                            }
                            if (fl0Var == null) {
                                throw new RuntimeException("No cryptoObject found");
                            }
                            Cipher cipher = fl0Var.b;
                            qq0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                            qq0Var.h = Utilities.f(cipher.getIV());
                        }
                        qq0Var.i();
                    } catch (Exception e) {
                        ug4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                xi7Var.a(bool);
            }
        });
    }
}
