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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m63 extends o63 {
    public final Context e;
    public e63 f;
    public Executor g;
    public CancellationSignal h;
    public final n53 i;

    public m63(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n53(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v35 d(g2b g2bVar) {
        v83 v83Var;
        w60 w60Var;
        s60 s60Var;
        String jSONObject;
        td9 td9Var = g2bVar.r;
        String str = g2bVar.h;
        String str2 = g2bVar.a;
        String str3 = g2bVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            v83Var = new v83(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = g2bVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = g2bVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = g2bVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = g2bVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = g2bVar.e;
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
                ab5 ab5Var = new ab5("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    nn6.k("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    nn6.k("idToken should not be empty");
                    throw null;
                }
                v83Var = ab5Var;
            } else if (td9Var != null) {
                w60 w60Var2 = td9Var.f;
                u60 u60Var = td9Var.e;
                v60 v60Var = td9Var.d;
                LinkedHashMap linkedHashMap = ud9.a;
                JSONObject jSONObject3 = new JSONObject();
                if (v60Var != 0) {
                    w60Var = v60Var;
                } else if (u60Var != 0) {
                    w60Var = u60Var;
                } else {
                    if (w60Var2 == null) {
                        wzb.b("No response set.");
                        return null;
                    }
                    w60Var = w60Var2;
                }
                if (w60Var instanceof w60) {
                    w60 w60Var3 = w60Var;
                    la4 la4Var = w60Var3.a;
                    la4Var.getClass();
                    String str8 = w60Var3.b;
                    h1 h1Var = (h1) ud9.a.get(la4Var);
                    if (h1Var == null) {
                        throw new y35(new h1((byte) 26), y40.i("unknown fido gms exception - ", str8));
                    }
                    if (la4Var != la4.x || str8 == null || cvb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new y35(h1Var, str8);
                    }
                    throw new p35("Passkey retrieval was cancelled by the user.");
                }
                if (w60Var instanceof u60) {
                    try {
                        q0f q0fVar = td9Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (q0fVar != null && q0fVar.p().length > 0) {
                                jSONObject4.put("rawId", oee.b(q0fVar.p()));
                            }
                            String str9 = td9Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = td9Var.b;
                            if (str10 != null && w60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = td9Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (u60Var != 0) {
                                jSONObject2 = u60Var.b();
                            } else if (v60Var != 0) {
                                jSONObject2 = v60Var.b();
                            } else {
                                if (w60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) w60Var2.a.a);
                                        String str13 = w60Var2.b;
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
                                s60Var = td9Var.h;
                                if (s60Var == null) {
                                    jSONObject4.put("clientExtensionResults", s60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            s60Var = td9Var.h;
                            if (s60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new r35("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(w60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                v83Var = new v83(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                v83Var = null;
            }
        }
        if (v83Var != null) {
            return new v35(v83Var);
        }
        throw new r35("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final e63 e() {
        e63 e63Var = this.f;
        if (e63Var != null) {
            return e63Var;
        }
        j36.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        j36.e("executor");
        throw null;
    }

    public final void g(u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        u35Var.getClass();
        e63Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = e63Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        cj0 cj0Var = new cj0(false);
        zi0 zi0Var = new zi0(false, null, null, true, null, null, false);
        bj0 bj0Var = new bj0(false, null, null);
        aj0 aj0Var = new aj0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        bj0 bj0Var2 = bj0Var;
        aj0 aj0Var2 = aj0Var;
        boolean z = false;
        for (h63 h63Var : u35Var.a) {
            if ((h63Var instanceof z35) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = ud9.a;
                    aj0Var2 = new aj0(((z35) h63Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = ud9.a;
                    JSONObject jSONObject = new JSONObject(((z35) h63Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    bj0Var2 = new bj0(true, hjf.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? u35Var.b : false;
        aud a = nbf.a(context);
        new zi0(false, null, null, true, null, null, false);
        dj0 dj0Var = new dj0(cj0Var, zi0Var, a.l, false, 0, bj0Var2, aj0Var2, z2);
        e2c b2 = f2c.b();
        b2.c = new lf4[]{new lf4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new grd(a, dj0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new lz2(new k63(cancellationSignal, this, b), (byte) 6)).addOnFailureListener(new oa2((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
