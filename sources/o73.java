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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o73 extends q73 {
    public final Context e;
    public g73 f;
    public Executor g;
    public CancellationSignal h;
    public final o63 i;

    public o73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x45 d(u2b u2bVar) {
        x93 x93Var;
        w70 w70Var;
        s70 s70Var;
        String jSONObject;
        me9 me9Var = u2bVar.r;
        String str = u2bVar.h;
        String str2 = u2bVar.a;
        String str3 = u2bVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            x93Var = new x93(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = u2bVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = u2bVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = u2bVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = u2bVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = u2bVar.e;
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
                fc5 fc5Var = new fc5("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    to6.k("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    to6.k("idToken should not be empty");
                    throw null;
                }
                x93Var = fc5Var;
            } else if (me9Var != null) {
                w70 w70Var2 = me9Var.f;
                u70 u70Var = me9Var.e;
                v70 v70Var = me9Var.d;
                LinkedHashMap linkedHashMap = ne9.a;
                JSONObject jSONObject3 = new JSONObject();
                if (v70Var != 0) {
                    w70Var = v70Var;
                } else if (u70Var != 0) {
                    w70Var = u70Var;
                } else {
                    if (w70Var2 == null) {
                        qac.g("No response set.");
                        return null;
                    }
                    w70Var = w70Var2;
                }
                if (w70Var instanceof w70) {
                    w70 w70Var3 = w70Var;
                    qb4 qb4Var = w70Var3.a;
                    qb4Var.getClass();
                    String str8 = w70Var3.b;
                    h1 h1Var = (h1) ne9.a.get(qb4Var);
                    if (h1Var == null) {
                        throw new a55(new h1((byte) 26), y50.i("unknown fido gms exception - ", str8));
                    }
                    if (qb4Var != qb4.x || str8 == null || fwb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new a55(h1Var, str8);
                    }
                    throw new r45("Passkey retrieval was cancelled by the user.");
                }
                if (w70Var instanceof u70) {
                    try {
                        v1f v1fVar = me9Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (v1fVar != null && v1fVar.p().length > 0) {
                                jSONObject4.put("rawId", zfe.b(v1fVar.p()));
                            }
                            String str9 = me9Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = me9Var.b;
                            if (str10 != null && w70Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = me9Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (u70Var != 0) {
                                jSONObject2 = u70Var.b();
                            } else if (v70Var != 0) {
                                jSONObject2 = v70Var.b();
                            } else {
                                if (w70Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) w70Var2.a.a);
                                        String str13 = w70Var2.b;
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
                                s70Var = me9Var.h;
                                if (s70Var == null) {
                                    jSONObject4.put("clientExtensionResults", s70Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            s70Var = me9Var.h;
                            if (s70Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new t45("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(w70Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                x93Var = new x93(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                x93Var = null;
            }
        }
        if (x93Var != null) {
            return new x45(x93Var);
        }
        throw new t45("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final g73 e() {
        g73 g73Var = this.f;
        if (g73Var != null) {
            return g73Var;
        }
        n46.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        n46.e("executor");
        throw null;
    }

    public final void g(w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        w45Var.getClass();
        g73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = g73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        ck0 ck0Var = new ck0(false);
        zj0 zj0Var = new zj0(false, null, null, true, null, null, false);
        bk0 bk0Var = new bk0(false, null, null);
        ak0 ak0Var = new ak0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        bk0 bk0Var2 = bk0Var;
        ak0 ak0Var2 = ak0Var;
        boolean z = false;
        for (j73 j73Var : w45Var.a) {
            if ((j73Var instanceof b55) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = ne9.a;
                    ak0Var2 = new ak0(((b55) j73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = ne9.a;
                    JSONObject jSONObject = new JSONObject(((b55) j73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    bk0Var2 = new bk0(true, okf.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? w45Var.b : false;
        evd a = scf.a(context);
        new zj0(false, null, null, true, null, null, false);
        dk0 dk0Var = new dk0(ck0Var, zj0Var, a.l, false, 0, bk0Var2, ak0Var2, z2);
        z2c b2 = a3c.b();
        b2.c = new ng4[]{new ng4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new mkd(a, dk0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new uq2(new m73(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new jb2((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
