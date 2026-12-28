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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k43 extends m43 {
    public final Context e;
    public c43 f;
    public Executor g;
    public CancellationSignal h;
    public final l33 i;

    public k43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t05 d(osa osaVar) {
        u63 u63Var;
        e70 e70Var;
        a70 a70Var;
        String jSONObject;
        i69 i69Var = osaVar.r;
        String str = osaVar.h;
        String str2 = osaVar.a;
        String str3 = osaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            u63Var = new u63(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = osaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = osaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = osaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = osaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = osaVar.e;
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
                a85 a85Var = new a85("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    ji6.l("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    ji6.l("idToken should not be empty");
                    throw null;
                }
                u63Var = a85Var;
            } else if (i69Var != null) {
                e70 e70Var2 = i69Var.f;
                c70 c70Var = i69Var.e;
                d70 d70Var = i69Var.d;
                LinkedHashMap linkedHashMap = j69.a;
                JSONObject jSONObject3 = new JSONObject();
                if (d70Var != 0) {
                    e70Var = d70Var;
                } else if (c70Var != 0) {
                    e70Var = c70Var;
                } else {
                    if (e70Var2 == null) {
                        vce.b("No response set.");
                        return null;
                    }
                    e70Var = e70Var2;
                }
                if (e70Var instanceof e70) {
                    e70 e70Var3 = e70Var;
                    w74 w74Var = e70Var3.a;
                    w74Var.getClass();
                    String str8 = e70Var3.b;
                    h1 h1Var = (h1) j69.a.get(w74Var);
                    if (h1Var == null) {
                        throw new w05(new h1((byte) 26), h50.i("unknown fido gms exception - ", str8));
                    }
                    if (w74Var != w74.x || str8 == null || ilb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new w05(h1Var, str8);
                    }
                    throw new n05("Passkey retrieval was cancelled by the user.");
                }
                if (e70Var instanceof c70) {
                    try {
                        rch rchVar = i69Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (rchVar != null && rchVar.p().length > 0) {
                                jSONObject4.put("rawId", grg.b(rchVar.p()));
                            }
                            String str9 = i69Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = i69Var.b;
                            if (str10 != null && e70Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = i69Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (c70Var != 0) {
                                jSONObject2 = c70Var.b();
                            } else if (d70Var != 0) {
                                jSONObject2 = d70Var.b();
                            } else {
                                if (e70Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) e70Var2.a.a);
                                        String str13 = e70Var2.b;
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
                                a70Var = i69Var.h;
                                if (a70Var == null) {
                                    jSONObject4.put("clientExtensionResults", a70Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            a70Var = i69Var.h;
                            if (a70Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new p05("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(e70Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                u63Var = new u63(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                u63Var = null;
            }
        }
        if (u63Var != null) {
            return new t05(u63Var);
        }
        throw new p05("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final c43 e() {
        c43 c43Var = this.f;
        if (c43Var != null) {
            return c43Var;
        }
        uy5.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        uy5.f("executor");
        throw null;
    }

    public final void g(s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        s05Var.getClass();
        c43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = c43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        gj0 gj0Var = new gj0(false);
        dj0 dj0Var = new dj0(false, null, null, true, null, null, false);
        fj0 fj0Var = new fj0(false, null, null);
        ej0 ej0Var = new ej0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        fj0 fj0Var2 = fj0Var;
        ej0 ej0Var2 = ej0Var;
        boolean z = false;
        for (f43 f43Var : s05Var.a) {
            if ((f43Var instanceof x05) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = j69.a;
                    ej0Var2 = new ej0(((x05) f43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = j69.a;
                    JSONObject jSONObject = new JSONObject(((x05) f43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    fj0Var2 = new fj0(true, tvh.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? s05Var.b : false;
        c6g a = boh.a(context);
        new dj0(false, null, null, true, null, null, false);
        hj0 hj0Var = new hj0(gj0Var, dj0Var, a.l, false, 0, fj0Var2, ej0Var2, z2);
        xee b2 = yee.b();
        b2.c = new sc4[]{new sc4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new vrf(a, hj0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new zn2(new i43(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new e92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
