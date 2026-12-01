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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class t33 extends v33 {
    public final Context e;
    public l33 f;
    public Executor g;
    public CancellationSignal h;
    public final u23 i;

    public t33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new u23(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qx4 d(ypa ypaVar) {
        d63 d63Var;
        m50 m50Var;
        i50 i50Var;
        String jSONObject;
        m29 m29Var = ypaVar.r;
        String str = ypaVar.h;
        String str2 = ypaVar.a;
        String str3 = ypaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            d63Var = new d63(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = ypaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = ypaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = ypaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = ypaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = ypaVar.e;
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
                e35 e35Var = new e35("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    ue6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    ue6.j("idToken should not be empty");
                    throw null;
                }
                d63Var = e35Var;
            } else if (m29Var != null) {
                m50 m50Var2 = m29Var.f;
                k50 k50Var = m29Var.e;
                l50 l50Var = m29Var.d;
                LinkedHashMap linkedHashMap = n29.a;
                JSONObject jSONObject3 = new JSONObject();
                if (l50Var != 0) {
                    m50Var = l50Var;
                } else if (k50Var != 0) {
                    m50Var = k50Var;
                } else {
                    if (m50Var2 == null) {
                        qmb.g("No response set.");
                        return null;
                    }
                    m50Var = m50Var2;
                }
                if (m50Var instanceof m50) {
                    m50 m50Var3 = m50Var;
                    y54 y54Var = m50Var3.a;
                    y54Var.getClass();
                    String str8 = m50Var3.b;
                    i1 i1Var = (i1) n29.a.get(y54Var);
                    if (i1Var == null) {
                        throw new tx4(new i1((byte) 26), m00.i("unknown fido gms exception - ", str8));
                    }
                    if (y54Var != y54.x || str8 == null || gib.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new tx4(i1Var, str8);
                    }
                    throw new kx4("Passkey retrieval was cancelled by the user.");
                }
                if (m50Var instanceof k50) {
                    try {
                        yke ykeVar = m29Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (ykeVar != null && ykeVar.p().length > 0) {
                                jSONObject4.put("rawId", kyd.b(ykeVar.p()));
                            }
                            String str9 = m29Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = m29Var.b;
                            if (str10 != null && m50Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = m29Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (k50Var != 0) {
                                jSONObject2 = k50Var.b();
                            } else if (l50Var != 0) {
                                jSONObject2 = l50Var.b();
                            } else {
                                if (m50Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) m50Var2.a.a);
                                        String str13 = m50Var2.b;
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
                                i50Var = m29Var.h;
                                if (i50Var == null) {
                                    jSONObject4.put("clientExtensionResults", i50Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            i50Var = m29Var.h;
                            if (i50Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new mx4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(m50Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                d63Var = new d63(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                d63Var = null;
            }
        }
        if (d63Var != null) {
            return new qx4(d63Var);
        }
        throw new mx4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final l33 e() {
        l33 l33Var = this.f;
        if (l33Var != null) {
            return l33Var;
        }
        vu5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        vu5.e("executor");
        throw null;
    }

    public final void g(px4 px4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        px4Var.getClass();
        l33Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = l33Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        rh0 rh0Var = new rh0(false);
        oh0 oh0Var = new oh0(false, null, null, true, null, null, false);
        qh0 qh0Var = new qh0(false, null, null);
        ph0 ph0Var = new ph0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        qh0 qh0Var2 = qh0Var;
        ph0 ph0Var2 = ph0Var;
        boolean z = false;
        for (o33 o33Var : px4Var.a) {
            if ((o33Var instanceof ux4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = n29.a;
                    ph0Var2 = new ph0(((ux4) o33Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = n29.a;
                    JSONObject jSONObject = new JSONObject(((ux4) o33Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    qh0Var2 = new qh0(true, t2f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? px4Var.b : false;
        zdd a = lve.a(context);
        new oh0(false, null, null, true, null, null, false);
        sh0 sh0Var = new sh0(rh0Var, oh0Var, a.l, false, 0, qh0Var2, ph0Var2, z2);
        zob b2 = apb.b();
        b2.c = new ha4[]{new ha4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new ac9(a, sh0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new ku2(new r33(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new r82((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
