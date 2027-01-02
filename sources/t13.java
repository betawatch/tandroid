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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t13 extends v13 {
    public final Context e;
    public l13 f;
    public Executor g;
    public CancellationSignal h;
    public final v03 i;

    public t13(Context context) {
        context.getClass();
        this.e = context;
        this.i = new v03(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kw4 d(tia tiaVar) {
        d43 d43Var;
        y60 y60Var;
        u60 u60Var;
        String jSONObject;
        jz8 jz8Var = tiaVar.r;
        String str = tiaVar.h;
        String str2 = tiaVar.a;
        String str3 = tiaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            d43Var = new d43(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = tiaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = tiaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = tiaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = tiaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = tiaVar.e;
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
                k35 k35Var = new k35("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    ld6.l("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    ld6.l("idToken should not be empty");
                    throw null;
                }
                d43Var = k35Var;
            } else if (jz8Var != null) {
                y60 y60Var2 = jz8Var.f;
                w60 w60Var = jz8Var.e;
                x60 x60Var = jz8Var.d;
                LinkedHashMap linkedHashMap = kz8.a;
                JSONObject jSONObject3 = new JSONObject();
                if (x60Var != 0) {
                    y60Var = x60Var;
                } else if (w60Var != 0) {
                    y60Var = w60Var;
                } else {
                    if (y60Var2 == null) {
                        fce.b("No response set.");
                        return null;
                    }
                    y60Var = y60Var2;
                }
                if (y60Var instanceof y60) {
                    y60 y60Var3 = y60Var;
                    f44 f44Var = y60Var3.a;
                    f44Var.getClass();
                    String str8 = y60Var3.b;
                    h1 h1Var = (h1) kz8.a.get(f44Var);
                    if (h1Var == null) {
                        throw new nw4(new h1((byte) 26), b50.i("unknown fido gms exception - ", str8));
                    }
                    if (f44Var != f44.x || str8 == null || qab.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new nw4(h1Var, str8);
                    }
                    throw new ew4("Passkey retrieval was cancelled by the user.");
                }
                if (y60Var instanceof w60) {
                    try {
                        tnh tnhVar = jz8Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (tnhVar != null && tnhVar.p().length > 0) {
                                jSONObject4.put("rawId", n2h.b(tnhVar.p()));
                            }
                            String str9 = jz8Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = jz8Var.b;
                            if (str10 != null && y60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = jz8Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (w60Var != 0) {
                                jSONObject2 = w60Var.b();
                            } else if (x60Var != 0) {
                                jSONObject2 = x60Var.b();
                            } else {
                                if (y60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) y60Var2.a.a);
                                        String str13 = y60Var2.b;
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
                                u60Var = jz8Var.h;
                                if (u60Var == null) {
                                    jSONObject4.put("clientExtensionResults", u60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            u60Var = jz8Var.h;
                            if (u60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new gw4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(y60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                d43Var = new d43(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                d43Var = null;
            }
        }
        if (d43Var != null) {
            return new kw4(d43Var);
        }
        throw new gw4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final l13 e() {
        l13 l13Var = this.f;
        if (l13Var != null) {
            return l13Var;
        }
        mt5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        mt5.e("executor");
        throw null;
    }

    public final void g(jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        jw4Var.getClass();
        l13Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = l13Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        zi0 zi0Var = new zi0(false);
        wi0 wi0Var = new wi0(false, null, null, true, null, null, false);
        yi0 yi0Var = new yi0(false, null, null);
        xi0 xi0Var = new xi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        yi0 yi0Var2 = yi0Var;
        xi0 xi0Var2 = xi0Var;
        boolean z = false;
        for (o13 o13Var : jw4Var.a) {
            if ((o13Var instanceof ow4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = kz8.a;
                    xi0Var2 = new xi0(((ow4) o13Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = kz8.a;
                    JSONObject jSONObject = new JSONObject(((ow4) o13Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    yi0Var2 = new yi0(true, p7i.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? jw4Var.b : false;
        ghg a = u0i.a(context);
        new wi0(false, null, null, true, null, null, false);
        aj0 aj0Var = new aj0(zi0Var, wi0Var, a.l, false, 0, yi0Var2, xi0Var2, z2);
        bre b2 = cre.b();
        b2.c = new a94[]{new a94("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new pqf(a, aj0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new ql2(new r13(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new i72((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
