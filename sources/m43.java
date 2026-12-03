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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m43 extends o43 {
    public final Context e;
    public e43 f;
    public Executor g;
    public CancellationSignal h;
    public final n33 i;

    public m43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jy4 d(oqa oqaVar) {
        w63 w63Var;
        z50 z50Var;
        v50 v50Var;
        String jSONObject;
        d39 d39Var = oqaVar.r;
        String str = oqaVar.h;
        String str2 = oqaVar.a;
        String str3 = oqaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            w63Var = new w63(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = oqaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = oqaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = oqaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = oqaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = oqaVar.e;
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
                x35 x35Var = new x35("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    nf6.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    nf6.i("idToken should not be empty");
                    throw null;
                }
                w63Var = x35Var;
            } else if (d39Var != null) {
                z50 z50Var2 = d39Var.f;
                x50 x50Var = d39Var.e;
                y50 y50Var = d39Var.d;
                LinkedHashMap linkedHashMap = e39.a;
                JSONObject jSONObject3 = new JSONObject();
                if (y50Var != 0) {
                    z50Var = y50Var;
                } else if (x50Var != 0) {
                    z50Var = x50Var;
                } else {
                    if (z50Var2 == null) {
                        jnb.g("No response set.");
                        return null;
                    }
                    z50Var = z50Var2;
                }
                if (z50Var instanceof z50) {
                    z50 z50Var3 = z50Var;
                    s64 s64Var = z50Var3.a;
                    s64Var.getClass();
                    String str8 = z50Var3.b;
                    i1 i1Var = (i1) e39.a.get(s64Var);
                    if (i1Var == null) {
                        throw new my4(new i1((byte) 26), z00.i("unknown fido gms exception - ", str8));
                    }
                    if (s64Var != s64.x || str8 == null || zib.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new my4(i1Var, str8);
                    }
                    throw new dy4("Passkey retrieval was cancelled by the user.");
                }
                if (z50Var instanceof x50) {
                    try {
                        xle xleVar = d39Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (xleVar != null && xleVar.p().length > 0) {
                                jSONObject4.put("rawId", kzd.b(xleVar.p()));
                            }
                            String str9 = d39Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = d39Var.b;
                            if (str10 != null && z50Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = d39Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (x50Var != 0) {
                                jSONObject2 = x50Var.b();
                            } else if (y50Var != 0) {
                                jSONObject2 = y50Var.b();
                            } else {
                                if (z50Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) z50Var2.a.a);
                                        String str13 = z50Var2.b;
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
                                v50Var = d39Var.h;
                                if (v50Var == null) {
                                    jSONObject4.put("clientExtensionResults", v50Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            v50Var = d39Var.h;
                            if (v50Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new fy4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(z50Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                w63Var = new w63(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                w63Var = null;
            }
        }
        if (w63Var != null) {
            return new jy4(w63Var);
        }
        throw new fy4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final e43 e() {
        e43 e43Var = this.f;
        if (e43Var != null) {
            return e43Var;
        }
        ov5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        ov5.e("executor");
        throw null;
    }

    public final void g(iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        iy4Var.getClass();
        e43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = e43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        ei0 ei0Var = new ei0(false);
        bi0 bi0Var = new bi0(false, null, null, true, null, null, false);
        di0 di0Var = new di0(false, null, null);
        ci0 ci0Var = new ci0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        di0 di0Var2 = di0Var;
        ci0 ci0Var2 = ci0Var;
        boolean z = false;
        for (h43 h43Var : iy4Var.a) {
            if ((h43Var instanceof ny4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = e39.a;
                    ci0Var2 = new ci0(((ny4) h43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = e39.a;
                    JSONObject jSONObject = new JSONObject(((ny4) h43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    di0Var2 = new di0(true, r3f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? iy4Var.b : false;
        zed a = jwe.a(context);
        new bi0(false, null, null, true, null, null, false);
        fi0 fi0Var = new fi0(ei0Var, bi0Var, a.l, false, 0, di0Var2, ci0Var2, z2);
        spb b2 = tpb.b();
        b2.c = new ab4[]{new ab4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new fw8(a, fi0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new dv2(new k43(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new e92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
