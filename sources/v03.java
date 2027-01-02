// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v03 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v03(fq6 fq6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(fq6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        j03 a;
        String string;
        Bundle bundle2;
        c03 a2;
        boolean z;
        c03 c03Var;
        yl5 yl5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                u03 u03Var = new u03(2, v13.a, q13.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                w03 w03Var = (w03) this.b;
                Executor executor = w03Var.g;
                if (executor == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var = w03Var.f;
                if (l13Var == null) {
                    mt5.e("callback");
                    throw null;
                }
                if (v13.b(bundle, u03Var, executor, l13Var, w03Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) b5h.a(bundle);
                boolean z2 = v13.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(w03Var, b3);
                CancellationSignal cancellationSignal = w03Var.h;
                if (i != -1) {
                    j99 j99Var = new j99();
                    j99Var.a = new b03(nrh.a(i), (byte) 2);
                    if (i == 0) {
                        j99Var.a = new a03("activity is cancelled by the user.");
                    }
                    u13 u13Var = new u13(z1Var, j99Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!j23.a(cancellationSignal)) {
                        u13Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = w03Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (j23.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = w03Var.g;
                        if (executor2 != null) {
                            executor2.execute(new q03(w03Var, b3));
                            return;
                        } else {
                            mt5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = w4.e("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : grh.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = w03Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (j23.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = w03Var.g;
                        if (executor3 != null) {
                            executor3.execute(new mu2((Object) w03Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            mt5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = w4.d(intent);
                    } else {
                        int i4 = c03.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                ld6.l("Bundle was missing exception type.");
                                return;
                            }
                            a2 = kqh.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = w03Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = w03Var.g;
                    if (executor4 != null) {
                        executor4.execute(new s03(w03Var, a2, b3));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                u03 u03Var2 = new u03(2, v13.a, q13.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                t13 t13Var = (t13) this.b;
                if (v13.b(bundle, u03Var2, t13Var.f(), t13Var.e(), t13Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = v13.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(t13Var, b2);
                CancellationSignal cancellationSignal5 = t13Var.h;
                if (i != -1) {
                    j99 j99Var2 = new j99();
                    j99Var2.a = new gw4(nrh.a(i), (byte) 2);
                    if (i == 0) {
                        j99Var2.a = new ew4("activity is cancelled by the user.");
                    }
                    u13 u13Var2 = new u13(z1Var2, j99Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal5)) {
                        return;
                    }
                    u13Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    u0i.a(t13Var.e);
                    kw4 d = t13Var.d(ghg.f(intent2));
                    CancellationSignal cancellationSignal6 = t13Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal6)) {
                        return;
                    }
                    t13Var.f().execute(new mu2(t13Var, d, b4));
                    return;
                } catch (hw4 e) {
                    CancellationSignal cancellationSignal7 = t13Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal7)) {
                        return;
                    }
                    t13Var.f().execute(new s13(t13Var, e, b3));
                    return;
                } catch (pp e2) {
                    j99 j99Var3 = new j99();
                    j99Var3.a = new gw4(e2.getMessage(), (byte) 2);
                    if (e2.getStatusCode() == 16) {
                        j99Var3.a = new ew4(e2.getMessage());
                    } else if (v13.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                        j99Var3.a = new iw4(e2.getMessage());
                    }
                    CancellationSignal cancellationSignal8 = t13Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal8)) {
                        return;
                    }
                    t13Var.f().execute(new mu2((Object) t13Var, (Object) j99Var3, (byte) 17));
                    return;
                } catch (Throwable th) {
                    gw4 gw4Var = new gw4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = t13Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal9)) {
                        return;
                    }
                    t13Var.f().execute(new mu2((Object) t13Var, (Object) gw4Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                u03 u03Var3 = new u03(2, v13.a, q13.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                a23 a23Var = (a23) this.b;
                Executor executor5 = a23Var.g;
                if (executor5 == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var2 = a23Var.f;
                if (l13Var2 == null) {
                    mt5.e("callback");
                    throw null;
                }
                if (v13.b(bundle, u03Var3, executor5, l13Var2, a23Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = v13.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) a23Var, (byte) 3);
                CancellationSignal cancellationSignal10 = a23Var.h;
                if (i != -1) {
                    j99 j99Var4 = new j99();
                    j99Var4.a = new b03(nrh.a(i), (byte) 2);
                    if (i == 0) {
                        j99Var4.a = new a03("activity is cancelled by the user.");
                    }
                    u13 u13Var3 = new u13(z1Var3, j99Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!j23.a(cancellationSignal10)) {
                        u13Var3.invoke();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
                byte[] byteArrayExtra = intent3 != null ? intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
                if (byteArrayExtra == null) {
                    j23 j23Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = a23Var.h;
                    j23Var.getClass();
                    if (j23.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = a23Var.g;
                    if (executor6 != null) {
                        executor6.execute(new y13(a23Var, b3));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                }
                jz8 jz8Var = (jz8) d9i.a(byteArrayExtra, jz8.CREATOR);
                jz8Var.getClass();
                LinkedHashMap linkedHashMap = kz8.a;
                x60 x60Var = jz8Var.d;
                Object obj = x60Var;
                if (x60Var == null) {
                    w60 w60Var = jz8Var.e;
                    obj = w60Var;
                    if (w60Var == null) {
                        y60 y60Var = jz8Var.f;
                        obj = y60Var;
                        if (y60Var == null) {
                            fce.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof y60) {
                    y60 y60Var2 = (y60) obj;
                    f44 f44Var = y60Var2.a;
                    f44Var.getClass();
                    h1 h1Var = (h1) kz8.a.get(f44Var);
                    String str = y60Var2.b;
                    c03Var = h1Var == null ? new x03(new h1((byte) 26), b50.i("unknown fido gms exception - ", str)) : (f44Var != f44.x || str == null || qab.f(0, 2, str, "Unable to get sync account") < 0) ? new x03(h1Var, str) : new a03("Passkey registration was cancelled by the user.");
                } else {
                    c03Var = null;
                }
                if (c03Var != null) {
                    CancellationSignal cancellationSignal12 = a23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = a23Var.g;
                    if (executor7 != null) {
                        executor7.execute(new z13(a23Var, c03Var, b3));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                }
                try {
                    z03 e3 = a23.e(jz8Var);
                    CancellationSignal cancellationSignal13 = a23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = a23Var.g;
                    if (executor8 != null) {
                        executor8.execute(new mu2((Object) a23Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = a23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = a23Var.g;
                    if (executor9 != null) {
                        executor9.execute(new w13(a23Var, e4, b));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = a23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (j23.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = a23Var.g;
                    if (executor10 != null) {
                        executor10.execute(new x13(a23Var, th2, b));
                        return;
                    } else {
                        mt5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                u03 u03Var4 = new u03(2, v13.a, q13.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                g23 g23Var = (g23) this.b;
                Executor executor11 = g23Var.g;
                if (executor11 == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var3 = g23Var.f;
                if (l13Var3 == null) {
                    mt5.e("callback");
                    throw null;
                }
                if (v13.b(bundle, u03Var4, executor11, l13Var3, g23Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) b5h.a(bundle);
                Executor executor12 = g23Var.g;
                if (executor12 == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var4 = g23Var.f;
                if (l13Var4 != null) {
                    c8i.a(i7, i, intent4, executor12, l13Var4, g23Var.h);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                u03 u03Var5 = new u03(2, v13.a, q13.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                fw4 fw4Var = (fw4) this.b;
                Executor executor13 = fw4Var.g;
                if (executor13 == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var5 = fw4Var.f;
                if (l13Var5 == null) {
                    mt5.e("callback");
                    throw null;
                }
                if (v13.b(bundle, u03Var5, executor13, l13Var5, fw4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) b5h.a(bundle);
                Executor executor14 = fw4Var.g;
                if (executor14 == null) {
                    mt5.e("executor");
                    throw null;
                }
                l13 l13Var6 = fw4Var.f;
                if (l13Var6 != null) {
                    c8i.a(i8, i, intent5, executor14, l13Var6, fw4Var.h);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            default:
                fq6 fq6Var = (fq6) ((WeakReference) this.b).get();
                if (fq6Var == null || bundle == null) {
                    return;
                }
                synchronized (fq6Var.b) {
                    wy6 wy6Var = fq6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = my6.b;
                    if (binder == null) {
                        yl5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof yl5)) {
                            wl5 wl5Var = new wl5();
                            wl5Var.a = binder;
                            yl5Var = wl5Var;
                        } else {
                            yl5Var = (yl5) queryLocalInterface;
                        }
                    }
                    wy6Var.b(yl5Var);
                    fq6Var.e.c(p18.a(bundle));
                    ArrayList arrayList = fq6Var.c;
                    if (fq6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                fq6Var.d.put(null, new cq6());
                                throw null;
                            }
                            o7f.e();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v03(v13 v13Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = v13Var;
    }
}
