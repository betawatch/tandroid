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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class n33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n33(vs6 vs6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(vs6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        a33 a;
        String string;
        Bundle bundle2;
        s23 a2;
        boolean z;
        s23 s23Var;
        io5 io5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                m33 m33Var = new m33(2, o43.a, j43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                o33 o33Var = (o33) this.b;
                Executor executor = o33Var.g;
                if (executor == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var = o33Var.f;
                if (e43Var == null) {
                    pv5.e("callback");
                    throw null;
                }
                if (o43.b(bundle, m33Var, executor, e43Var, o33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) q1e.a(bundle);
                boolean z2 = o43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(o33Var, b3);
                CancellationSignal cancellationSignal = o33Var.h;
                if (i != -1) {
                    zd9 zd9Var = new zd9();
                    zd9Var.a = new r23(pme.a(i), (byte) 2);
                    if (i == 0) {
                        zd9Var.a = new q23("activity is cancelled by the user.");
                    }
                    n43 n43Var = new n43(a2Var, zd9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!c53.a(cancellationSignal)) {
                        n43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = o33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (c53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = o33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new i33(o33Var, b3));
                            return;
                        } else {
                            pv5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : tle.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = o33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (c53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = o33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new yw2((Object) o33Var, (Object) a, (byte) 11));
                            return;
                        } else {
                            pv5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = s23.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                of6.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = eke.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = o33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = o33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new k33(o33Var, a2, b3));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                m33 m33Var2 = new m33(2, o43.a, j43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                m43 m43Var = (m43) this.b;
                if (o43.b(bundle, m33Var2, m43Var.f(), m43Var.e(), m43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = o43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(m43Var, b2);
                CancellationSignal cancellationSignal5 = m43Var.h;
                if (i != -1) {
                    zd9 zd9Var2 = new zd9();
                    zd9Var2.a = new gy4(pme.a(i), (byte) 2);
                    if (i == 0) {
                        zd9Var2.a = new ey4("activity is cancelled by the user.");
                    }
                    n43 n43Var2 = new n43(a2Var2, zd9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal5)) {
                        return;
                    }
                    n43Var2.invoke();
                    return;
                }
                try {
                    kwe.a(m43Var.e);
                    ky4 d = m43Var.d(afd.f(intent2));
                    CancellationSignal cancellationSignal6 = m43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal6)) {
                        return;
                    }
                    m43Var.f().execute(new yw2((Object) m43Var, (Object) d, (byte) 15));
                    return;
                } catch (hy4 e) {
                    CancellationSignal cancellationSignal7 = m43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal7)) {
                        return;
                    }
                    m43Var.f().execute(new l43(m43Var, e, b3));
                    return;
                } catch (no e2) {
                    zd9 zd9Var3 = new zd9();
                    zd9Var3.a = new gy4(e2.getMessage(), (byte) 2);
                    byte b4 = 16;
                    if (e2.getStatusCode() == 16) {
                        zd9Var3.a = new ey4(e2.getMessage());
                    } else if (o43.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                        zd9Var3.a = new iy4(e2.getMessage());
                    }
                    CancellationSignal cancellationSignal8 = m43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal8)) {
                        return;
                    }
                    m43Var.f().execute(new yw2(m43Var, zd9Var3, b4));
                    return;
                } catch (Throwable th) {
                    gy4 gy4Var = new gy4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = m43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal9)) {
                        return;
                    }
                    m43Var.f().execute(new yw2((Object) m43Var, (Object) gy4Var, (byte) 14));
                    return;
                }
            case 2:
                bundle.getClass();
                m33 m33Var3 = new m33(2, o43.a, j43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                t43 t43Var = (t43) this.b;
                Executor executor5 = t43Var.g;
                if (executor5 == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var2 = t43Var.f;
                if (e43Var2 == null) {
                    pv5.e("callback");
                    throw null;
                }
                if (o43.b(bundle, m33Var3, executor5, e43Var2, t43Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = o43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) t43Var, (byte) 3);
                CancellationSignal cancellationSignal10 = t43Var.h;
                if (i != -1) {
                    zd9 zd9Var4 = new zd9();
                    zd9Var4.a = new r23(pme.a(i), (byte) 2);
                    if (i == 0) {
                        zd9Var4.a = new q23("activity is cancelled by the user.");
                    }
                    n43 n43Var3 = new n43(a2Var3, zd9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!c53.a(cancellationSignal10)) {
                        n43Var3.invoke();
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
                    c53 c53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = t43Var.h;
                    c53Var.getClass();
                    if (c53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = t43Var.g;
                    if (executor6 != null) {
                        executor6.execute(new r43(t43Var, b3));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                }
                e39 e39Var = (e39) z4f.a(byteArrayExtra, e39.CREATOR);
                e39Var.getClass();
                LinkedHashMap linkedHashMap = f39.a;
                y50 y50Var = e39Var.d;
                Object obj = y50Var;
                if (y50Var == null) {
                    x50 x50Var = e39Var.e;
                    obj = x50Var;
                    if (x50Var == null) {
                        z50 z50Var = e39Var.f;
                        obj = z50Var;
                        if (z50Var == null) {
                            knb.g("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof z50) {
                    z50 z50Var2 = (z50) obj;
                    s64 s64Var = z50Var2.a;
                    s64Var.getClass();
                    i1 i1Var = (i1) f39.a.get(s64Var);
                    String str = z50Var2.b;
                    s23Var = i1Var == null ? new p33(new i1((byte) 26), z00.i("unknown fido gms exception - ", str)) : (s64Var != s64.x || str == null || ajb.f(0, 2, str, "Unable to get sync account") < 0) ? new p33(i1Var, str) : new q23("Passkey registration was cancelled by the user.");
                } else {
                    s23Var = null;
                }
                if (s23Var != null) {
                    CancellationSignal cancellationSignal12 = t43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = t43Var.g;
                    if (executor7 != null) {
                        executor7.execute(new s43(t43Var, s23Var, b3));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                }
                try {
                    r33 e3 = t43.e(e39Var);
                    CancellationSignal cancellationSignal13 = t43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = t43Var.g;
                    if (executor8 != null) {
                        executor8.execute(new yw2((Object) t43Var, (Object) e3, (byte) 18));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = t43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = t43Var.g;
                    if (executor9 != null) {
                        executor9.execute(new p43(t43Var, e4, b));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = t43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (c53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = t43Var.g;
                    if (executor10 != null) {
                        executor10.execute(new q43(t43Var, th2, b));
                        return;
                    } else {
                        pv5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                m33 m33Var4 = new m33(2, o43.a, j43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                z43 z43Var = (z43) this.b;
                Executor executor11 = z43Var.g;
                if (executor11 == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var3 = z43Var.f;
                if (e43Var3 == null) {
                    pv5.e("callback");
                    throw null;
                }
                if (o43.b(bundle, m33Var4, executor11, e43Var3, z43Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) q1e.a(bundle);
                Executor executor12 = z43Var.g;
                if (executor12 == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var4 = z43Var.f;
                if (e43Var4 != null) {
                    f4f.a(i7, i, intent4, executor12, e43Var4, z43Var.h);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                m33 m33Var5 = new m33(2, o43.a, j43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                fy4 fy4Var = (fy4) this.b;
                Executor executor13 = fy4Var.g;
                if (executor13 == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var5 = fy4Var.f;
                if (e43Var5 == null) {
                    pv5.e("callback");
                    throw null;
                }
                if (o43.b(bundle, m33Var5, executor13, e43Var5, fy4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) q1e.a(bundle);
                Executor executor14 = fy4Var.g;
                if (executor14 == null) {
                    pv5.e("executor");
                    throw null;
                }
                e43 e43Var6 = fy4Var.f;
                if (e43Var6 != null) {
                    f4f.a(i8, i, intent5, executor14, e43Var6, fy4Var.h);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                vs6 vs6Var = (vs6) ((WeakReference) this.b).get();
                if (vs6Var == null || bundle == null) {
                    return;
                }
                synchronized (vs6Var.b) {
                    m17 m17Var = vs6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = c17.b;
                    if (binder == null) {
                        io5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof io5)) {
                            go5 go5Var = new go5();
                            go5Var.a = binder;
                            io5Var = go5Var;
                        } else {
                            io5Var = (io5) queryLocalInterface;
                        }
                    }
                    m17Var.b(io5Var);
                    vs6Var.e.c(b38.b(bundle));
                    ArrayList arrayList = vs6Var.c;
                    if (vs6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                vs6Var.d.put(null, new ss6());
                                throw null;
                            }
                            rkc.c();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n33(o43 o43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = o43Var;
    }
}
