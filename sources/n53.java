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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n53 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n53(z07 z07Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(z07Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        a53 a;
        String string;
        Bundle bundle2;
        t43 a2;
        boolean z;
        t43 t43Var;
        rv5 rv5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                m53 m53Var = new m53(2, o63.a, j63.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                o53 o53Var = (o53) this.b;
                Executor executor = o53Var.g;
                if (executor == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var = o53Var.f;
                if (e63Var == null) {
                    j36.e("callback");
                    throw null;
                }
                if (o63.b(bundle, m53Var, executor, e63Var, o53Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) sge.a(bundle);
                boolean z2 = o63.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(o53Var, b3);
                CancellationSignal cancellationSignal = o53Var.h;
                if (i != -1) {
                    mo9 mo9Var = new mo9();
                    mo9Var.a = new s43(v2f.a(i), (byte) 2);
                    if (i == 0) {
                        mo9Var.a = new r43("activity is cancelled by the user.");
                    }
                    n63 n63Var = new n63(z1Var, mo9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b73.a(cancellationSignal)) {
                        n63Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = o53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (b73.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = o53Var.g;
                        if (executor2 != null) {
                            executor2.execute(new i53(o53Var, b3));
                            return;
                        } else {
                            j36.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : v1f.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = o53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (b73.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = o53Var.g;
                        if (executor3 != null) {
                            executor3.execute(new xy2((Object) o53Var, (Object) a, (byte) 11));
                            return;
                        } else {
                            j36.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.b(intent);
                    } else {
                        int i4 = t43.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                nn6.k("Bundle was missing exception type.");
                                return;
                            }
                            a2 = a0f.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = o53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = o53Var.g;
                    if (executor4 != null) {
                        executor4.execute(new k53(o53Var, a2, b3));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                m53 m53Var2 = new m53(2, o63.a, j63.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                m63 m63Var = (m63) this.b;
                if (o63.b(bundle, m53Var2, m63Var.f(), m63Var.e(), m63Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = o63.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(m63Var, b2);
                CancellationSignal cancellationSignal5 = m63Var.h;
                if (i != -1) {
                    mo9 mo9Var2 = new mo9();
                    mo9Var2.a = new r35(v2f.a(i), (byte) 2);
                    if (i == 0) {
                        mo9Var2.a = new p35("activity is cancelled by the user.");
                    }
                    n63 n63Var2 = new n63(z1Var2, mo9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal5)) {
                        return;
                    }
                    n63Var2.invoke();
                    return;
                }
                try {
                    nbf.a(m63Var.e);
                    v35 d = m63Var.d(aud.f(intent2));
                    CancellationSignal cancellationSignal6 = m63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal6)) {
                        return;
                    }
                    m63Var.f().execute(new xy2((Object) m63Var, (Object) d, (byte) 15));
                    return;
                } catch (cp e) {
                    mo9 mo9Var3 = new mo9();
                    mo9Var3.a = new r35(e.getMessage(), (byte) 2);
                    byte b4 = 16;
                    if (e.getStatusCode() == 16) {
                        mo9Var3.a = new p35(e.getMessage());
                    } else if (o63.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        mo9Var3.a = new t35(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = m63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal7)) {
                        return;
                    }
                    m63Var.f().execute(new xy2(m63Var, mo9Var3, b4));
                    return;
                } catch (s35 e2) {
                    CancellationSignal cancellationSignal8 = m63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal8)) {
                        return;
                    }
                    m63Var.f().execute(new l63(m63Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    r35 r35Var = new r35(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = m63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal9)) {
                        return;
                    }
                    m63Var.f().execute(new xy2((Object) m63Var, (Object) r35Var, (byte) 14));
                    return;
                }
            case 2:
                bundle.getClass();
                m53 m53Var3 = new m53(2, o63.a, j63.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                t63 t63Var = (t63) this.b;
                Executor executor5 = t63Var.g;
                if (executor5 == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var2 = t63Var.f;
                if (e63Var2 == null) {
                    j36.e("callback");
                    throw null;
                }
                if (o63.b(bundle, m53Var3, executor5, e63Var2, t63Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = o63.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) t63Var, (byte) 3);
                CancellationSignal cancellationSignal10 = t63Var.h;
                if (i != -1) {
                    mo9 mo9Var4 = new mo9();
                    mo9Var4.a = new s43(v2f.a(i), (byte) 2);
                    if (i == 0) {
                        mo9Var4.a = new r43("activity is cancelled by the user.");
                    }
                    n63 n63Var3 = new n63(z1Var3, mo9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b73.a(cancellationSignal10)) {
                        n63Var3.invoke();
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
                    b73 b73Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = t63Var.h;
                    b73Var.getClass();
                    if (b73.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = t63Var.g;
                    if (executor6 != null) {
                        executor6.execute(new r63(t63Var, b3));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                }
                td9 td9Var = (td9) jkf.a(byteArrayExtra, td9.CREATOR);
                td9Var.getClass();
                LinkedHashMap linkedHashMap = ud9.a;
                v60 v60Var = td9Var.d;
                Object obj = v60Var;
                if (v60Var == null) {
                    u60 u60Var = td9Var.e;
                    obj = u60Var;
                    if (u60Var == null) {
                        w60 w60Var = td9Var.f;
                        obj = w60Var;
                        if (w60Var == null) {
                            wzb.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof w60) {
                    w60 w60Var2 = (w60) obj;
                    la4 la4Var = w60Var2.a;
                    la4Var.getClass();
                    h1 h1Var = (h1) ud9.a.get(la4Var);
                    String str = w60Var2.b;
                    t43Var = h1Var == null ? new p53(new h1((byte) 26), y40.i("unknown fido gms exception - ", str)) : (la4Var != la4.x || str == null || cvb.f(0, 2, str, "Unable to get sync account") < 0) ? new p53(h1Var, str) : new r43("Passkey registration was cancelled by the user.");
                } else {
                    t43Var = null;
                }
                if (t43Var != null) {
                    CancellationSignal cancellationSignal12 = t63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = t63Var.g;
                    if (executor7 != null) {
                        executor7.execute(new s63(t63Var, t43Var, b3));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                }
                try {
                    r53 e3 = t63.e(td9Var);
                    CancellationSignal cancellationSignal13 = t63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = t63Var.g;
                    if (executor8 != null) {
                        executor8.execute(new xy2((Object) t63Var, (Object) e3, (byte) 18));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = t63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = t63Var.g;
                    if (executor9 != null) {
                        executor9.execute(new p63(t63Var, e4, b));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = t63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b73.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = t63Var.g;
                    if (executor10 != null) {
                        executor10.execute(new q63(t63Var, th2, b));
                        return;
                    } else {
                        j36.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                m53 m53Var4 = new m53(2, o63.a, j63.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                y63 y63Var = (y63) this.b;
                Executor executor11 = y63Var.g;
                if (executor11 == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var3 = y63Var.f;
                if (e63Var3 == null) {
                    j36.e("callback");
                    throw null;
                }
                if (o63.b(bundle, m53Var4, executor11, e63Var3, y63Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) sge.a(bundle);
                Executor executor12 = y63Var.g;
                if (executor12 == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var4 = y63Var.f;
                if (e63Var4 != null) {
                    tjf.a(i7, i, intent4, executor12, e63Var4, y63Var.h);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                m53 m53Var5 = new m53(2, o63.a, j63.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                q35 q35Var = (q35) this.b;
                Executor executor13 = q35Var.g;
                if (executor13 == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var5 = q35Var.f;
                if (e63Var5 == null) {
                    j36.e("callback");
                    throw null;
                }
                if (o63.b(bundle, m53Var5, executor13, e63Var5, q35Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) sge.a(bundle);
                Executor executor14 = q35Var.g;
                if (executor14 == null) {
                    j36.e("executor");
                    throw null;
                }
                e63 e63Var6 = q35Var.f;
                if (e63Var6 != null) {
                    tjf.a(i8, i, intent5, executor14, e63Var6, q35Var.h);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                z07 z07Var = (z07) ((WeakReference) this.b).get();
                if (z07Var == null || bundle == null) {
                    return;
                }
                synchronized (z07Var.b) {
                    n97 n97Var = z07Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = d97.b;
                    if (binder == null) {
                        rv5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof rv5)) {
                            pv5 pv5Var = new pv5();
                            pv5Var.a = binder;
                            rv5Var = pv5Var;
                        } else {
                            rv5Var = (rv5) queryLocalInterface;
                        }
                    }
                    n97Var.b(rv5Var);
                    z07Var.e.c(hd8.a(bundle));
                    ArrayList arrayList = z07Var.c;
                    if (z07Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                z07Var.d.put(null, new w07());
                                throw null;
                            }
                            nhc.g();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n53(o63 o63Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = o63Var;
    }
}
