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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n43 extends p43 {
    public final Context e;
    public f43 f;
    public Executor g;
    public CancellationSignal h;
    public final n33 i;

    public n43(Context context) {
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
    public final ty4 d(vra vraVar) {
        w63 w63Var;
        a60 a60Var;
        w50 w50Var;
        String jSONObject;
        m49 m49Var = vraVar.r;
        String str = vraVar.h;
        String str2 = vraVar.a;
        String str3 = vraVar.f;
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
                String str4 = vraVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = vraVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = vraVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = vraVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = vraVar.e;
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
                h45 h45Var = new h45("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    zf6.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    zf6.i("idToken should not be empty");
                    throw null;
                }
                w63Var = h45Var;
            } else if (m49Var != null) {
                a60 a60Var2 = m49Var.f;
                y50 y50Var = m49Var.e;
                z50 z50Var = m49Var.d;
                LinkedHashMap linkedHashMap = n49.a;
                JSONObject jSONObject3 = new JSONObject();
                if (z50Var != 0) {
                    a60Var = z50Var;
                } else if (y50Var != 0) {
                    a60Var = y50Var;
                } else {
                    if (a60Var2 == null) {
                        xob.c("No response set.");
                        return null;
                    }
                    a60Var = a60Var2;
                }
                if (a60Var instanceof a60) {
                    a60 a60Var3 = a60Var;
                    s64 s64Var = a60Var3.a;
                    s64Var.getClass();
                    String str8 = a60Var3.b;
                    i1 i1Var = (i1) n49.a.get(s64Var);
                    if (i1Var == null) {
                        throw new wy4(new i1((byte) 26), a10.i("unknown fido gms exception - ", str8));
                    }
                    if (s64Var != s64.x || str8 == null || nkb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new wy4(i1Var, str8);
                    }
                    throw new ny4("Passkey retrieval was cancelled by the user.");
                }
                if (a60Var instanceof y50) {
                    try {
                        mne mneVar = m49Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (mneVar != null && mneVar.p().length > 0) {
                                jSONObject4.put("rawId", a1e.b(mneVar.p()));
                            }
                            String str9 = m49Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = m49Var.b;
                            if (str10 != null && a60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = m49Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (y50Var != 0) {
                                jSONObject2 = y50Var.b();
                            } else if (z50Var != 0) {
                                jSONObject2 = z50Var.b();
                            } else {
                                if (a60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) a60Var2.a.a);
                                        String str13 = a60Var2.b;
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
                                w50Var = m49Var.h;
                                if (w50Var == null) {
                                    jSONObject4.put("clientExtensionResults", w50Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            w50Var = m49Var.h;
                            if (w50Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new py4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(a60Var.getClass().getName()));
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
            return new ty4(w63Var);
        }
        throw new py4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final f43 e() {
        f43 f43Var = this.f;
        if (f43Var != null) {
            return f43Var;
        }
        yv5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        yv5.e("executor");
        throw null;
    }

    public final void g(sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        sy4Var.getClass();
        f43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = f43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        fi0 fi0Var = new fi0(false);
        ci0 ci0Var = new ci0(false, null, null, true, null, null, false);
        ei0 ei0Var = new ei0(false, null, null);
        di0 di0Var = new di0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        ei0 ei0Var2 = ei0Var;
        di0 di0Var2 = di0Var;
        boolean z = false;
        for (i43 i43Var : sy4Var.a) {
            if ((i43Var instanceof xy4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = n49.a;
                    di0Var2 = new di0(((xy4) i43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = n49.a;
                    JSONObject jSONObject = new JSONObject(((xy4) i43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    ei0Var2 = new ei0(true, k5f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? sy4Var.b : false;
        ogd a = aye.a(context);
        new ci0(false, null, null, true, null, null, false);
        gi0 gi0Var = new gi0(fi0Var, ci0Var, a.l, false, 0, ei0Var2, di0Var2, z2);
        grb b2 = hrb.b();
        b2.c = new ab4[]{new ab4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new e59(a, gi0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new dv2(new l43(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new e92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
