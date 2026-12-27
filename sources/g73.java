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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g73 extends i73 {
    public final Context e;
    public z63 f;
    public Executor g;
    public CancellationSignal h;
    public final h63 i;

    public g73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new h63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t45 d(n2b n2bVar) {
        p93 p93Var;
        u70 u70Var;
        q70 q70Var;
        String jSONObject;
        ie9 ie9Var = n2bVar.r;
        String str = n2bVar.h;
        String str2 = n2bVar.a;
        String str3 = n2bVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            p93Var = new p93(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = n2bVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = n2bVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = n2bVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = n2bVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = n2bVar.e;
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
                bc5 bc5Var = new bc5("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    no6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    no6.j("idToken should not be empty");
                    throw null;
                }
                p93Var = bc5Var;
            } else if (ie9Var != null) {
                u70 u70Var2 = ie9Var.f;
                s70 s70Var = ie9Var.e;
                t70 t70Var = ie9Var.d;
                LinkedHashMap linkedHashMap = je9.a;
                JSONObject jSONObject3 = new JSONObject();
                if (t70Var != 0) {
                    u70Var = t70Var;
                } else if (s70Var != 0) {
                    u70Var = s70Var;
                } else {
                    if (u70Var2 == null) {
                        ujd.b("No response set.");
                        return null;
                    }
                    u70Var = u70Var2;
                }
                if (u70Var instanceof u70) {
                    u70 u70Var3 = u70Var;
                    lb4 lb4Var = u70Var3.a;
                    lb4Var.getClass();
                    String str8 = u70Var3.b;
                    h1 h1Var = (h1) je9.a.get(lb4Var);
                    if (h1Var == null) {
                        throw new w45(new h1((byte) 26), w50.i("unknown fido gms exception - ", str8));
                    }
                    if (lb4Var != lb4.x || str8 == null || yvb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new w45(h1Var, str8);
                    }
                    throw new n45("Passkey retrieval was cancelled by the user.");
                }
                if (u70Var instanceof s70) {
                    try {
                        vkg vkgVar = ie9Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (vkgVar != null && vkgVar.p().length > 0) {
                                jSONObject4.put("rawId", dzf.b(vkgVar.p()));
                            }
                            String str9 = ie9Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = ie9Var.b;
                            if (str10 != null && u70Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = ie9Var.a;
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
                                q70Var = ie9Var.h;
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
                            q70Var = ie9Var.h;
                            if (q70Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new p45("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(u70Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                p93Var = new p93(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                p93Var = null;
            }
        }
        if (p93Var != null) {
            return new t45(p93Var);
        }
        throw new p45("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final z63 e() {
        z63 z63Var = this.f;
        if (z63Var != null) {
            return z63Var;
        }
        g46.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        g46.f("executor");
        throw null;
    }

    public final void g(s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        s45Var.getClass();
        z63Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = z63Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (v73.a(cancellationSignal)) {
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
        for (b73 b73Var : s45Var.a) {
            if ((b73Var instanceof x45) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = je9.a;
                    xj0Var2 = new xj0(((x45) b73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = je9.a;
                    JSONObject jSONObject = new JSONObject(((x45) b73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    yj0Var2 = new yj0(true, p3h.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? s45Var.b : false;
        fef a = uvg.a(context);
        new wj0(false, null, null, true, null, null, false);
        ak0 ak0Var = new ak0(zj0Var, wj0Var, a.l, false, 0, yj0Var2, xj0Var2, z2);
        bmd b2 = cmd.b();
        b2.c = new hg4[]{new hg4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new h8a(a, ak0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new nq2(new e73(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new db2((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
