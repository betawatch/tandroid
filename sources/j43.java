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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j43 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j43(dv6 dv6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(dv6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        w33 a;
        String string;
        Bundle bundle2;
        o33 a2;
        boolean z;
        o33 o33Var;
        wq5 wq5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                i43 i43Var = new i43(2, k53.a, f53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                k43 k43Var = (k43) this.b;
                Executor executor = k43Var.g;
                if (executor == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var = k43Var.f;
                if (a53Var == null) {
                    dy5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var, executor, a53Var, k43Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) y5e.a(bundle);
                boolean z2 = k53.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(k43Var, b3);
                CancellationSignal cancellationSignal = k43Var.h;
                if (i != -1) {
                    oh9 oh9Var = new oh9();
                    oh9Var.a = new n33(bre.a(i), (byte) 2);
                    if (i == 0) {
                        oh9Var.a = new m33("activity is cancelled by the user.");
                    }
                    j53 j53Var = new j53(a2Var, oh9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y53.a(cancellationSignal)) {
                        j53Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = k43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (y53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = k43Var.g;
                        if (executor2 != null) {
                            executor2.execute(new e43(k43Var, b3));
                            return;
                        } else {
                            dy5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : hqe.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = k43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (y53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = k43Var.g;
                        if (executor3 != null) {
                            executor3.execute(new ty2((Object) k43Var, (Object) a, (byte) 10));
                            return;
                        } else {
                            dy5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = o33.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                gi6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = soe.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = k43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = k43Var.g;
                    if (executor4 != null) {
                        executor4.execute(new g43(k43Var, a2, b3));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                i43 i43Var2 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                i53 i53Var = (i53) this.b;
                if (k53.b(bundle, i43Var2, i53Var.f(), i53Var.e(), i53Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = k53.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(i53Var, b2);
                CancellationSignal cancellationSignal5 = i53Var.h;
                if (i != -1) {
                    oh9 oh9Var2 = new oh9();
                    oh9Var2.a = new nz4(bre.a(i), (byte) 2);
                    if (i == 0) {
                        oh9Var2.a = new lz4("activity is cancelled by the user.");
                    }
                    j53 j53Var2 = new j53(a2Var2, oh9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal5)) {
                        return;
                    }
                    j53Var2.invoke();
                    return;
                }
                try {
                    w0f.a(i53Var.e);
                    rz4 d = i53Var.d(ijd.f(intent2));
                    CancellationSignal cancellationSignal6 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal6)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) d, (byte) 14));
                    return;
                } catch (bp e) {
                    oh9 oh9Var3 = new oh9();
                    oh9Var3.a = new nz4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        oh9Var3.a = new lz4(e.getMessage());
                    } else if (k53.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        oh9Var3.a = new pz4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal7)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) oh9Var3, (byte) 15));
                    return;
                } catch (oz4 e2) {
                    CancellationSignal cancellationSignal8 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal8)) {
                        return;
                    }
                    i53Var.f().execute(new h53(i53Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    nz4 nz4Var = new nz4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal9)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) nz4Var, (byte) 13));
                    return;
                }
            case 2:
                bundle.getClass();
                i43 i43Var3 = new i43(2, k53.a, f53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                p53 p53Var = (p53) this.b;
                Executor executor5 = p53Var.g;
                if (executor5 == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var2 = p53Var.f;
                if (a53Var2 == null) {
                    dy5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var3, executor5, a53Var2, p53Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = k53.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) p53Var, (byte) 3);
                CancellationSignal cancellationSignal10 = p53Var.h;
                if (i != -1) {
                    oh9 oh9Var4 = new oh9();
                    oh9Var4.a = new n33(bre.a(i), (byte) 2);
                    if (i == 0) {
                        oh9Var4.a = new m33("activity is cancelled by the user.");
                    }
                    j53 j53Var3 = new j53(a2Var3, oh9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y53.a(cancellationSignal10)) {
                        j53Var3.invoke();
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
                    y53 y53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = p53Var.h;
                    y53Var.getClass();
                    if (y53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = p53Var.g;
                    if (executor6 != null) {
                        executor6.execute(new n53(p53Var, b3));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                }
                y69 y69Var = (y69) n9f.a(byteArrayExtra, y69.CREATOR);
                y69Var.getClass();
                LinkedHashMap linkedHashMap = z69.a;
                k60 k60Var = y69Var.d;
                Object obj = k60Var;
                if (k60Var == null) {
                    j60 j60Var = y69Var.e;
                    obj = j60Var;
                    if (j60Var == null) {
                        l60 l60Var = y69Var.f;
                        obj = l60Var;
                        if (l60Var == null) {
                            prb.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof l60) {
                    l60 l60Var2 = (l60) obj;
                    p74 p74Var = l60Var2.a;
                    p74Var.getClass();
                    i1 i1Var = (i1) z69.a.get(p74Var);
                    String str = l60Var2.b;
                    o33Var = i1Var == null ? new l43(new i1((byte) 26), o40.j("unknown fido gms exception - ", str)) : (p74Var != p74.x || str == null || fnb.f(0, 2, str, "Unable to get sync account") < 0) ? new l43(i1Var, str) : new m33("Passkey registration was cancelled by the user.");
                } else {
                    o33Var = null;
                }
                if (o33Var != null) {
                    CancellationSignal cancellationSignal12 = p53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = p53Var.g;
                    if (executor7 != null) {
                        executor7.execute(new o53(p53Var, o33Var, b3));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                }
                try {
                    n43 e3 = p53.e(y69Var);
                    CancellationSignal cancellationSignal13 = p53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = p53Var.g;
                    if (executor8 != null) {
                        executor8.execute(new ty2((Object) p53Var, (Object) e3, (byte) 17));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = p53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = p53Var.g;
                    if (executor9 != null) {
                        executor9.execute(new l53(p53Var, e4, b));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = p53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = p53Var.g;
                    if (executor10 != null) {
                        executor10.execute(new m53(p53Var, th2, b));
                        return;
                    } else {
                        dy5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                i43 i43Var4 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                v53 v53Var = (v53) this.b;
                Executor executor11 = v53Var.g;
                if (executor11 == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var3 = v53Var.f;
                if (a53Var3 == null) {
                    dy5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var4, executor11, a53Var3, v53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) y5e.a(bundle);
                Executor executor12 = v53Var.g;
                if (executor12 == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var4 = v53Var.f;
                if (a53Var4 != null) {
                    z8f.a(i7, i, intent4, executor12, a53Var4, v53Var.h);
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                i43 i43Var5 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                mz4 mz4Var = (mz4) this.b;
                Executor executor13 = mz4Var.g;
                if (executor13 == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var5 = mz4Var.f;
                if (a53Var5 == null) {
                    dy5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var5, executor13, a53Var5, mz4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) y5e.a(bundle);
                Executor executor14 = mz4Var.g;
                if (executor14 == null) {
                    dy5.e("executor");
                    throw null;
                }
                a53 a53Var6 = mz4Var.f;
                if (a53Var6 != null) {
                    z8f.a(i8, i, intent5, executor14, a53Var6, mz4Var.h);
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            default:
                dv6 dv6Var = (dv6) ((WeakReference) this.b).get();
                if (dv6Var == null || bundle == null) {
                    return;
                }
                synchronized (dv6Var.b) {
                    t37 t37Var = dv6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = j37.b;
                    if (binder == null) {
                        wq5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof wq5)) {
                            uq5 uq5Var = new uq5();
                            uq5Var.a = binder;
                            wq5Var = uq5Var;
                        } else {
                            wq5Var = (wq5) queryLocalInterface;
                        }
                    }
                    t37Var.b(wq5Var);
                    dv6Var.e.c(q68.b(bundle));
                    ArrayList arrayList = dv6Var.c;
                    if (dv6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                dv6Var.d.put(null, new av6());
                                throw null;
                            }
                            nfc.e();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j43(k53 k53Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = k53Var;
    }
}
