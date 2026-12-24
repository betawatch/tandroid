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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q73 extends s73 {
    public final Context e;
    public i73 f;
    public Executor g;
    public CancellationSignal h;
    public final q63 i;

    public q73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new q63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z45 d(u3b u3bVar) {
        z93 z93Var;
        w70 w70Var;
        s70 s70Var;
        String jSONObject;
        lf9 lf9Var = u3bVar.r;
        String str = u3bVar.h;
        String str2 = u3bVar.a;
        String str3 = u3bVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            z93Var = new z93(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = u3bVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = u3bVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = u3bVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = u3bVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = u3bVar.e;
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
                ic5 ic5Var = new ic5("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    wo6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    wo6.j("idToken should not be empty");
                    throw null;
                }
                z93Var = ic5Var;
            } else if (lf9Var != null) {
                w70 w70Var2 = lf9Var.f;
                u70 u70Var = lf9Var.e;
                v70 v70Var = lf9Var.d;
                LinkedHashMap linkedHashMap = mf9.a;
                JSONObject jSONObject3 = new JSONObject();
                if (v70Var != 0) {
                    w70Var = v70Var;
                } else if (u70Var != 0) {
                    w70Var = u70Var;
                } else {
                    if (w70Var2 == null) {
                        w5c.h("No response set.");
                        return null;
                    }
                    w70Var = w70Var2;
                }
                if (w70Var instanceof w70) {
                    w70 w70Var3 = w70Var;
                    sb4 sb4Var = w70Var3.a;
                    sb4Var.getClass();
                    String str8 = w70Var3.b;
                    h1 h1Var = (h1) mf9.a.get(sb4Var);
                    if (h1Var == null) {
                        throw new c55(new h1((byte) 26), y50.i("unknown fido gms exception - ", str8));
                    }
                    if (sb4Var != sb4.x || str8 == null || dxb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new c55(h1Var, str8);
                    }
                    throw new t45("Passkey retrieval was cancelled by the user.");
                }
                if (w70Var instanceof u70) {
                    try {
                        e3f e3fVar = lf9Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (e3fVar != null && e3fVar.p().length > 0) {
                                jSONObject4.put("rawId", ehe.b(e3fVar.p()));
                            }
                            String str9 = lf9Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = lf9Var.b;
                            if (str10 != null && w70Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = lf9Var.a;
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
                                s70Var = lf9Var.h;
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
                            s70Var = lf9Var.h;
                            if (s70Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new v45("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(w70Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                z93Var = new z93(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                z93Var = null;
            }
        }
        if (z93Var != null) {
            return new z45(z93Var);
        }
        throw new v45("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final i73 e() {
        i73 i73Var = this.f;
        if (i73Var != null) {
            return i73Var;
        }
        q46.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        q46.e("executor");
        throw null;
    }

    public final void g(y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        y45Var.getClass();
        i73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = i73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (f83.a(cancellationSignal)) {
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
        for (l73 l73Var : y45Var.a) {
            if ((l73Var instanceof d55) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = mf9.a;
                    ak0Var2 = new ak0(((d55) l73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = mf9.a;
                    JSONObject jSONObject = new JSONObject(((d55) l73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    bk0Var2 = new bk0(true, ulf.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? y45Var.b : false;
        nwd a = aef.a(context);
        new zj0(false, null, null, true, null, null, false);
        dk0 dk0Var = new dk0(ck0Var, zj0Var, a.l, false, 0, bk0Var2, ak0Var2, z2);
        f4c b2 = g4c.b();
        b2.c = new pg4[]{new pg4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new vld(a, dk0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new wq2(new o73(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new lb2((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
