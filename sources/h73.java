// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h73 extends j73 {
    public final Context e;
    public a73 f;
    public Executor g;
    public CancellationSignal h;
    public final i63 i;

    public h73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new i63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u45 d(m3b m3bVar) {
        q93 q93Var;
        u70 u70Var;
        q70 q70Var;
        String jSONObject;
        if9 if9Var = m3bVar.r;
        String str = m3bVar.h;
        String str2 = m3bVar.a;
        String str3 = m3bVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            q93Var = new q93(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = m3bVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = m3bVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = m3bVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = m3bVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = m3bVar.e;
                if (uri == null) {
                    uri = null;
                }
                str2.getClass();
                str.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str2);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str4);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str6);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str7);
                bundle2.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
                cc5 cc5Var = new cc5("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    po6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    po6.j("idToken should not be empty");
                    throw null;
                }
                q93Var = cc5Var;
            } else if (if9Var != null) {
                u70 u70Var2 = if9Var.f;
                s70 s70Var = if9Var.e;
                t70 t70Var = if9Var.d;
                LinkedHashMap linkedHashMap = jf9.a;
                JSONObject jSONObject3 = new JSONObject();
                if (t70Var != 0) {
                    u70Var = t70Var;
                } else if (s70Var != 0) {
                    u70Var = s70Var;
                } else {
                    if (u70Var2 == null) {
                        dld.b("No response set.");
                        return null;
                    }
                    u70Var = u70Var2;
                }
                if (u70Var instanceof u70) {
                    u70 u70Var3 = u70Var;
                    mb4 mb4Var = u70Var3.a;
                    mb4Var.getClass();
                    String str8 = u70Var3.b;
                    h1 h1Var = (h1) jf9.a.get(mb4Var);
                    if (h1Var == null) {
                        throw new x45(new h1((byte) 26), w50.i("unknown fido gms exception - ", str8));
                    }
                    if (mb4Var != mb4.x || str8 == null || wwb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new x45(h1Var, str8);
                    }
                    throw new o45("Passkey retrieval was cancelled by the user.");
                }
                if (u70Var instanceof s70) {
                    try {
                        kmg kmgVar = if9Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (kmgVar != null && kmgVar.p().length > 0) {
                                jSONObject4.put("rawId", o0g.b(kmgVar.p()));
                            }
                            String str9 = if9Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = if9Var.b;
                            if (str10 != null && u70Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = if9Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (s70Var != 0) {
                                jSONObject2 = s70Var.b();
                            } else if (t70Var != 0) {
                                jSONObject2 = t70Var.b();
                            } else {
                                if (u70Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) u70Var2.a.a);
                                        String str13 = u70Var2.b;
                                        if (str13 != null) {
                                            jSONObject2.put("message", str13);
                                        }
                                        str12 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                if (jSONObject2 != null) {
                                    jSONObject4.put(str12, jSONObject2);
                                }
                                q70Var = if9Var.h;
                                if (q70Var == null) {
                                    jSONObject4.put("clientExtensionResults", q70Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            q70Var = if9Var.h;
                            if (q70Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new q45("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(u70Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                q93Var = new q93(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                q93Var = null;
            }
        }
        if (q93Var != null) {
            return new u45(q93Var);
        }
        throw new q45("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final a73 e() {
        a73 a73Var = this.f;
        if (a73Var != null) {
            return a73Var;
        }
        i46.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        i46.f("executor");
        throw null;
    }

    public final void g(t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        t45Var.getClass();
        a73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = a73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        zj0 zj0Var = new zj0(false);
        wj0 wj0Var = new wj0(false, null, null, true, null, null, false);
        yj0 yj0Var = new yj0(false, null, null);
        xj0 xj0Var = new xj0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        yj0 yj0Var2 = yj0Var;
        xj0 xj0Var2 = xj0Var;
        boolean z = false;
        for (c73 c73Var : t45Var.a) {
            if ((c73Var instanceof y45) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = jf9.a;
                    xj0Var2 = new xj0(((y45) c73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = jf9.a;
                    JSONObject jSONObject = new JSONObject(((y45) c73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    yj0Var2 = new yj0(true, d5h.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? t45Var.b : false;
        uff a = hxg.a(context);
        new wj0(false, null, null, true, null, null, false);
        ak0 ak0Var = new ak0(zj0Var, wj0Var, a.l, false, 0, yj0Var2, xj0Var2, z2);
        knd b2 = lnd.b();
        b2.c = new ig4[]{new ig4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new g9a(a, ak0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new oq2(new f73(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new eb2((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
