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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v33 extends x33 {
    public final Context e;
    public o33 f;
    public Executor g;
    public CancellationSignal h;
    public final w23 i;

    public v33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w23(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tw4 d(tna tnaVar) {
        e63 e63Var;
        c60 c60Var;
        y50 y50Var;
        String jSONObject;
        i09 i09Var = tnaVar.r;
        String str = tnaVar.h;
        String str2 = tnaVar.a;
        String str3 = tnaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            e63Var = new e63(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = tnaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = tnaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = tnaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = tnaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = tnaVar.e;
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
                g25 g25Var = new g25("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    no5.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    no5.i("idToken should not be empty");
                    throw null;
                }
                e63Var = g25Var;
            } else if (i09Var != null) {
                c60 c60Var2 = i09Var.f;
                a60 a60Var = i09Var.e;
                b60 b60Var = i09Var.d;
                LinkedHashMap linkedHashMap = j09.a;
                JSONObject jSONObject3 = new JSONObject();
                if (b60Var != 0) {
                    c60Var = b60Var;
                } else if (a60Var != 0) {
                    c60Var = a60Var;
                } else {
                    if (c60Var2 == null) {
                        okb.g("No response set.");
                        return null;
                    }
                    c60Var = c60Var2;
                }
                if (c60Var instanceof c60) {
                    c60 c60Var3 = c60Var;
                    v54 v54Var = c60Var3.a;
                    v54Var.getClass();
                    String str8 = c60Var3.b;
                    i1 i1Var = (i1) j09.a.get(v54Var);
                    if (i1Var == null) {
                        throw new ww4(new i1((byte) 26), b10.i("unknown fido gms exception - ", str8));
                    }
                    if (v54Var != v54.x || str8 == null || egb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new ww4(i1Var, str8);
                    }
                    throw new nw4("Passkey retrieval was cancelled by the user.");
                }
                if (c60Var instanceof a60) {
                    try {
                        qie qieVar = i09Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (qieVar != null && qieVar.p().length > 0) {
                                jSONObject4.put("rawId", awd.b(qieVar.p()));
                            }
                            String str9 = i09Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = i09Var.b;
                            if (str10 != null && c60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = i09Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (a60Var != 0) {
                                jSONObject2 = a60Var.b();
                            } else if (b60Var != 0) {
                                jSONObject2 = b60Var.b();
                            } else {
                                if (c60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) c60Var2.a.a);
                                        String str13 = c60Var2.b;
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
                                y50Var = i09Var.h;
                                if (y50Var == null) {
                                    jSONObject4.put("clientExtensionResults", y50Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            y50Var = i09Var.h;
                            if (y50Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new pw4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(c60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                e63Var = new e63(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                e63Var = null;
            }
        }
        if (e63Var != null) {
            return new tw4(e63Var);
        }
        throw new pw4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final o33 e() {
        o33 o33Var = this.f;
        if (o33Var != null) {
            return o33Var;
        }
        pt5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        pt5.e("executor");
        throw null;
    }

    public final void g(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        sw4Var.getClass();
        o33Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = o33Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        hi0 hi0Var = new hi0(false);
        ei0 ei0Var = new ei0(false, null, null, true, null, null, false);
        gi0 gi0Var = new gi0(false, null, null);
        fi0 fi0Var = new fi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        gi0 gi0Var2 = gi0Var;
        fi0 fi0Var2 = fi0Var;
        boolean z = false;
        for (q33 q33Var : sw4Var.a) {
            if ((q33Var instanceof xw4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = j09.a;
                    fi0Var2 = new fi0(((xw4) q33Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = j09.a;
                    JSONObject jSONObject = new JSONObject(((xw4) q33Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    gi0Var2 = new gi0(true, h0f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? sw4Var.b : false;
        rbd a = yse.a(context);
        new ei0(false, null, null, true, null, null, false);
        ii0 ii0Var = new ii0(hi0Var, ei0Var, a.l, false, 0, gi0Var2, fi0Var2, z2);
        xmb b2 = ymb.b();
        b2.c = new da4[]{new da4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new ha9(a, ii0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new uh2(new t33(cancellationSignal, this, b), (byte) 10)).addOnFailureListener(new t82((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
