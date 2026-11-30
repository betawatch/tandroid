// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e33 extends z23 {
    public final Context e;
    public q23 f;
    public Executor g;
    public CancellationSignal h;
    public final z13 i;

    public e33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new z13(this, new Handler(Looper.getMainLooper()), (byte) 2);
    }

    public static d23 e(a09 a09Var) {
        JSONObject jSONObject;
        try {
            c50 c50Var = a09Var.f;
            die dieVar = a09Var.c;
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (dieVar != null && dieVar.p().length > 0) {
                    jSONObject2.put("rawId", ivd.b(dieVar.p()));
                }
                String str = a09Var.n;
                if (str != null) {
                    jSONObject2.put("authenticatorAttachment", str);
                }
                String str2 = a09Var.b;
                if (str2 != null && c50Var == null) {
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, str2);
                }
                String str3 = a09Var.a;
                if (str3 != null) {
                    jSONObject2.put("id", str3);
                }
                String str4 = "response";
                a50 a50Var = a09Var.e;
                boolean z = true;
                if (a50Var != null) {
                    jSONObject = a50Var.b();
                } else {
                    b50 b50Var = a09Var.d;
                    if (b50Var != null) {
                        jSONObject = b50Var.b();
                    } else {
                        z = false;
                        if (c50Var != null) {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("code", (int) c50Var.a.a);
                                String str5 = c50Var.b;
                                if (str5 != null) {
                                    jSONObject3.put("message", str5);
                                }
                                str4 = "error";
                                jSONObject = jSONObject3;
                            } catch (JSONException e) {
                                throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                            }
                        } else {
                            jSONObject = null;
                        }
                    }
                }
                if (jSONObject != null) {
                    jSONObject2.put(str4, jSONObject);
                }
                y40 y40Var = a09Var.h;
                if (y40Var != null) {
                    jSONObject2.put("clientExtensionResults", y40Var.b());
                } else if (z) {
                    jSONObject2.put("clientExtensionResults", new JSONObject());
                }
                String jSONObject4 = jSONObject2.toString();
                jSONObject4.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON", jSONObject4);
                return new d23(jSONObject4, bundle);
            } catch (JSONException e2) {
                throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
            }
        } catch (Throwable th) {
            throw new e13("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c09 d(c23 c23Var) {
        x40 x40Var;
        e50 e50Var;
        x40 x40Var2;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList;
        long j;
        LinkedHashMap linkedHashMap = b09.a;
        String str2 = c23Var.d;
        Context context = this.e;
        context.getClass();
        if (f15.e.c(context, g15.a) == 0) {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.gms", 0);
                packageInfo.getClass();
                j = fo.u(packageInfo);
            } else {
                j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
            }
            if (j > 241217000) {
                return new c09(str2);
            }
        }
        JSONObject jSONObject = new JSONObject(str2);
        byte[] a = vze.a(jSONObject);
        JSONObject jSONObject2 = jSONObject.getJSONObject("user");
        String str3 = "id";
        String string = jSONObject2.getString("id");
        string.getClass();
        int i = 11;
        byte[] decode = Base64.decode(string, 11);
        decode.getClass();
        String string2 = jSONObject2.getString("name");
        String string3 = jSONObject2.getString("displayName");
        String optString = jSONObject2.optString("icon", "");
        string3.getClass();
        if (string3.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
        }
        if (decode.length == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
        }
        string2.getClass();
        if (string2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
        }
        i09 i09Var = new i09(string2, decode, optString, string3);
        JSONObject jSONObject3 = jSONObject.getJSONObject("rp");
        String string4 = jSONObject3.getString("id");
        String optString2 = jSONObject3.optString("name", "");
        String optString3 = jSONObject3.optString("icon", "");
        optString3.getClass();
        if (optString3.length() == 0) {
            optString3 = null;
        }
        optString2.getClass();
        if (optString2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
        }
        string4.getClass();
        if (string4.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
        }
        f09 f09Var = new f09(string4, optString2, optString3);
        JSONArray jSONArray2 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray2.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
            LinkedHashMap linkedHashMap2 = b09.a;
            int i3 = i2;
            int i4 = (int) jSONObject4.getLong("alg");
            String optString4 = jSONObject4.optString(TeXSymbolParser.TYPE_ATTR, "");
            optString4.getClass();
            if (optString4.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
            }
            try {
                u51.a(i4);
                arrayList2.add(new e09(optString4, i4));
            } catch (Throwable unused) {
            }
            i2 = i3 + 1;
        }
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap3 = b09.a;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("excludeCredentials");
            int length2 = jSONArray3.length();
            int i5 = 0;
            while (i5 < length2) {
                JSONObject jSONObject5 = jSONArray3.getJSONObject(i5);
                LinkedHashMap linkedHashMap4 = b09.a;
                String string5 = jSONObject5.getString(str3);
                string5.getClass();
                byte[] decode2 = Base64.decode(string5, i);
                decode2.getClass();
                String string6 = jSONObject5.getString(TeXSymbolParser.TYPE_ATTR);
                string6.getClass();
                if (string6.length() == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                }
                if (decode2.length == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                }
                if (jSONObject5.has("transports")) {
                    jSONArray = jSONArray3;
                    arrayList = new ArrayList();
                    JSONArray jSONArray4 = jSONObject5.getJSONArray("transports");
                    int length3 = jSONArray4.length();
                    str = str3;
                    int i6 = 0;
                    while (i6 < length3) {
                        try {
                            int i7 = i6;
                            arrayList.add(Transport.a(jSONArray4.getString(i6)));
                            i6 = i7 + 1;
                        } catch (s7c e) {
                            throw new b23(new i1((byte) 4), e.getMessage());
                        }
                    }
                } else {
                    jSONArray = jSONArray3;
                    str = str3;
                    arrayList = null;
                }
                arrayList3.add(new d09(string6, decode2, arrayList));
                i5++;
                jSONArray3 = jSONArray;
                str3 = str;
                i = 11;
            }
        }
        LinkedHashMap linkedHashMap5 = b09.a;
        String optString5 = jSONObject.optString("attestation", "none");
        optString5.getClass();
        dy a2 = dy.a(optString5.length() != 0 ? optString5 : "none");
        Double valueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getLong("timeout") / 1000.0d) : null;
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            boolean optBoolean = jSONObject6.optBoolean("requireResidentKey", false);
            String optString6 = jSONObject6.optString("residentKey", "");
            optString6.getClass();
            zf9 a3 = optString6.length() > 0 ? zf9.a(optString6) : null;
            Boolean valueOf2 = Boolean.valueOf(optBoolean);
            String optString7 = jSONObject6.optString("authenticatorAttachment", "");
            optString7.getClass();
            ay a4 = optString7.length() > 0 ? ay.a(optString7) : null;
            x40Var = null;
            e50Var = new e50(a4 == null ? null : a4.a, valueOf2, null, a3 == null ? null : a3.a);
        } else {
            x40Var = null;
            e50Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            String optString8 = jSONObject7.optString("appid", "");
            optString8.getClass();
            x40Var2 = new x40(optString8.length() > 0 ? new nb4(optString8) : x40Var, null, jSONObject7.optBoolean("uvm", false) ? new kec(true) : x40Var, null, null, null, null, null, jSONObject7.optBoolean("thirdPartyPayment", false) ? new e25(true) : x40Var, null, null, null);
        } else {
            x40Var2 = x40Var;
        }
        return new c09(f09Var, i09Var, a, arrayList2, valueOf, arrayList3, e50Var, null, null, a2.a, x40Var2, null, null);
    }
}
