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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u43 extends w43 {
    public final Context e;
    public n43 f;
    public Executor g;
    public CancellationSignal h;
    public final w33 i;

    public u43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bz4 d(xsa xsaVar) {
        e73 e73Var;
        k60 k60Var;
        g60 g60Var;
        String jSONObject;
        u59 u59Var = xsaVar.r;
        String str = xsaVar.h;
        String str2 = xsaVar.a;
        String str3 = xsaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            e73Var = new e73(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = xsaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = xsaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = xsaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = xsaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = xsaVar.e;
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
                r55 r55Var = new r55("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    ih6.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    ih6.i("idToken should not be empty");
                    throw null;
                }
                e73Var = r55Var;
            } else if (u59Var != null) {
                k60 k60Var2 = u59Var.f;
                i60 i60Var = u59Var.e;
                j60 j60Var = u59Var.d;
                LinkedHashMap linkedHashMap = v59.a;
                JSONObject jSONObject3 = new JSONObject();
                if (j60Var != 0) {
                    k60Var = j60Var;
                } else if (i60Var != 0) {
                    k60Var = i60Var;
                } else {
                    if (k60Var2 == null) {
                        xpb.d("No response set.");
                        return null;
                    }
                    k60Var = k60Var2;
                }
                if (k60Var instanceof k60) {
                    k60 k60Var3 = k60Var;
                    z64 z64Var = k60Var3.a;
                    z64Var.getClass();
                    String str8 = k60Var3.b;
                    i1 i1Var = (i1) v59.a.get(z64Var);
                    if (i1Var == null) {
                        throw new ez4(new i1((byte) 26), j10.i("unknown fido gms exception - ", str8));
                    }
                    if (z64Var != z64.x || str8 == null || mlb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new ez4(i1Var, str8);
                    }
                    throw new vy4("Passkey retrieval was cancelled by the user.");
                }
                if (k60Var instanceof i60) {
                    try {
                        doe doeVar = u59Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (doeVar != null && doeVar.p().length > 0) {
                                jSONObject4.put("rawId", q1e.b(doeVar.p()));
                            }
                            String str9 = u59Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = u59Var.b;
                            if (str10 != null && k60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = u59Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (i60Var != 0) {
                                jSONObject2 = i60Var.b();
                            } else if (j60Var != 0) {
                                jSONObject2 = j60Var.b();
                            } else {
                                if (k60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) k60Var2.a.a);
                                        String str13 = k60Var2.b;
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
                                g60Var = u59Var.h;
                                if (g60Var == null) {
                                    jSONObject4.put("clientExtensionResults", g60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            g60Var = u59Var.h;
                            if (g60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new xy4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(k60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                e73Var = new e73(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                e73Var = null;
            }
        }
        if (e73Var != null) {
            return new bz4(e73Var);
        }
        throw new xy4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final n43 e() {
        n43 n43Var = this.f;
        if (n43Var != null) {
            return n43Var;
        }
        fx5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        fx5.e("executor");
        throw null;
    }

    public final void g(az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        az4Var.getClass();
        n43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = n43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k53.a(cancellationSignal)) {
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
        for (p43 p43Var : az4Var.a) {
            if ((p43Var instanceof fz4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = v59.a;
                    oi0Var2 = new oi0(((fz4) p43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = v59.a;
                    JSONObject jSONObject = new JSONObject(((fz4) p43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    pi0Var2 = new pi0(true, b6f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? az4Var.b : false;
        fhd a = qye.a(context);
        new ni0(false, null, null, true, null, null, false);
        ri0 ri0Var = new ri0(qi0Var, ni0Var, a.l, false, 0, pi0Var2, oi0Var2, z2);
        esb b2 = fsb.b();
        b2.c = new hb4[]{new hb4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new r6d(a, ri0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new lv2(new s43(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new l92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
