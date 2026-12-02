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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final ky4 d(pqa pqaVar) {
        w63 w63Var;
        z50 z50Var;
        v50 v50Var;
        String jSONObject;
        e39 e39Var = pqaVar.r;
        String str = pqaVar.h;
        String str2 = pqaVar.a;
        String str3 = pqaVar.f;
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
                String str4 = pqaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = pqaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = pqaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = pqaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = pqaVar.e;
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
                y35 y35Var = new y35("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    of6.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    of6.i("idToken should not be empty");
                    throw null;
                }
                w63Var = y35Var;
            } else if (e39Var != null) {
                z50 z50Var2 = e39Var.f;
                x50 x50Var = e39Var.e;
                y50 y50Var = e39Var.d;
                LinkedHashMap linkedHashMap = f39.a;
                JSONObject jSONObject3 = new JSONObject();
                if (y50Var != 0) {
                    z50Var = y50Var;
                } else if (x50Var != 0) {
                    z50Var = x50Var;
                } else {
                    if (z50Var2 == null) {
                        knb.g("No response set.");
                        return null;
                    }
                    z50Var = z50Var2;
                }
                if (z50Var instanceof z50) {
                    z50 z50Var3 = z50Var;
                    s64 s64Var = z50Var3.a;
                    s64Var.getClass();
                    String str8 = z50Var3.b;
                    i1 i1Var = (i1) f39.a.get(s64Var);
                    if (i1Var == null) {
                        throw new ny4(new i1((byte) 26), z00.i("unknown fido gms exception - ", str8));
                    }
                    if (s64Var != s64.x || str8 == null || ajb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new ny4(i1Var, str8);
                    }
                    throw new ey4("Passkey retrieval was cancelled by the user.");
                }
                if (z50Var instanceof x50) {
                    try {
                        yle yleVar = e39Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (yleVar != null && yleVar.p().length > 0) {
                                jSONObject4.put("rawId", lzd.b(yleVar.p()));
                            }
                            String str9 = e39Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = e39Var.b;
                            if (str10 != null && z50Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = e39Var.a;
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
                                v50Var = e39Var.h;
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
                            v50Var = e39Var.h;
                            if (v50Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new gy4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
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
            return new ky4(w63Var);
        }
        throw new gy4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final e43 e() {
        e43 e43Var = this.f;
        if (e43Var != null) {
            return e43Var;
        }
        pv5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        pv5.e("executor");
        throw null;
    }

    public final void g(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        jy4Var.getClass();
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
        for (h43 h43Var : jy4Var.a) {
            if ((h43Var instanceof oy4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = f39.a;
                    ci0Var2 = new ci0(((oy4) h43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = f39.a;
                    JSONObject jSONObject = new JSONObject(((oy4) h43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    di0Var2 = new di0(true, s3f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? jy4Var.b : false;
        afd a = kwe.a(context);
        new bi0(false, null, null, true, null, null, false);
        fi0 fi0Var = new fi0(ei0Var, bi0Var, a.l, false, 0, di0Var2, ci0Var2, z2);
        tpb b2 = upb.b();
        b2.c = new bb4[]{new bb4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new gw8(a, fi0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new dv2(new k43(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new e92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
