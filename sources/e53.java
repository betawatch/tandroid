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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e53 extends g53 {
    public final Context e;
    public w43 f;
    public Executor g;
    public CancellationSignal h;
    public final f43 i;

    public e53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new f43(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yz4 d(dwa dwaVar) {
        n73 n73Var;
        l60 l60Var;
        h60 h60Var;
        String jSONObject;
        v89 v89Var = dwaVar.r;
        String str = dwaVar.h;
        String str2 = dwaVar.a;
        String str3 = dwaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            n73Var = new n73(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = dwaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = dwaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = dwaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = dwaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = dwaVar.e;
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
                u65 u65Var = new u65("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    vi6.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    vi6.i("idToken should not be empty");
                    throw null;
                }
                n73Var = u65Var;
            } else if (v89Var != null) {
                l60 l60Var2 = v89Var.f;
                j60 j60Var = v89Var.e;
                k60 k60Var = v89Var.d;
                LinkedHashMap linkedHashMap = w89.a;
                JSONObject jSONObject3 = new JSONObject();
                if (k60Var != 0) {
                    l60Var = k60Var;
                } else if (j60Var != 0) {
                    l60Var = j60Var;
                } else {
                    if (l60Var2 == null) {
                        cub.b("No response set.");
                        return null;
                    }
                    l60Var = l60Var2;
                }
                if (l60Var instanceof l60) {
                    l60 l60Var3 = l60Var;
                    n74 n74Var = l60Var3.a;
                    n74Var.getClass();
                    String str8 = l60Var3.b;
                    i1 i1Var = (i1) w89.a.get(n74Var);
                    if (i1Var == null) {
                        throw new b05(new i1((byte) 26), o40.j("unknown fido gms exception - ", str8));
                    }
                    if (n74Var != n74.x || str8 == null || jpb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new b05(i1Var, str8);
                    }
                    throw new sz4("Passkey retrieval was cancelled by the user.");
                }
                if (l60Var instanceof j60) {
                    try {
                        ste steVar = v89Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (steVar != null && steVar.p().length > 0) {
                                jSONObject4.put("rawId", e7e.b(steVar.p()));
                            }
                            String str9 = v89Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = v89Var.b;
                            if (str10 != null && l60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = v89Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (j60Var != 0) {
                                jSONObject2 = j60Var.b();
                            } else if (k60Var != 0) {
                                jSONObject2 = k60Var.b();
                            } else {
                                if (l60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) l60Var2.a.a);
                                        String str13 = l60Var2.b;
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
                                h60Var = v89Var.h;
                                if (h60Var == null) {
                                    jSONObject4.put("clientExtensionResults", h60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            h60Var = v89Var.h;
                            if (h60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new uz4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(l60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                n73Var = new n73(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                n73Var = null;
            }
        }
        if (n73Var != null) {
            return new yz4(n73Var);
        }
        throw new uz4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final w43 e() {
        w43 w43Var = this.f;
        if (w43Var != null) {
            return w43Var;
        }
        ry5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        ry5.e("executor");
        throw null;
    }

    public final void g(xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        xz4Var.getClass();
        w43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = w43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        qi0 qi0Var = new qi0(false);
        ni0 ni0Var = new ni0(false, null, null, true, null, null, false);
        pi0 pi0Var = new pi0(false, null, null);
        oi0 oi0Var = new oi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        pi0 pi0Var2 = pi0Var;
        oi0 oi0Var2 = oi0Var;
        boolean z = false;
        for (z43 z43Var : xz4Var.a) {
            if ((z43Var instanceof c05) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = w89.a;
                    oi0Var2 = new oi0(((c05) z43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = w89.a;
                    JSONObject jSONObject = new JSONObject(((c05) z43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    pi0Var2 = new pi0(true, pbf.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? xz4Var.b : false;
        umd a = f4f.a(context);
        new ni0(false, null, null, true, null, null, false);
        ri0 ri0Var = new ri0(qi0Var, ni0Var, a.l, false, 0, pi0Var2, oi0Var2, z2);
        kwb b2 = lwb.b();
        b2.c = new vb4[]{new vb4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new k59(a, ri0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new uv2(new c53(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new g92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
