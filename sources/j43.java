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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j43 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j43(ev6 ev6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ev6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        w33 a;
        String string;
        Bundle bundle2;
        o33 a2;
        boolean z;
        o33 o33Var;
        xq5 xq5Var;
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
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var = k43Var.f;
                if (a53Var == null) {
                    ey5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var, executor, a53Var, k43Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) a6e.a(bundle);
                boolean z2 = k53.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(k43Var, b3);
                CancellationSignal cancellationSignal = k43Var.h;
                if (i != -1) {
                    ph9 ph9Var = new ph9();
                    ph9Var.a = new n33(dre.a(i), (byte) 2);
                    if (i == 0) {
                        ph9Var.a = new m33("activity is cancelled by the user.");
                    }
                    j53 j53Var = new j53(a2Var, ph9Var, b);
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
                            ey5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : jqe.a(string, bundle2);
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
                            ey5.e("executor");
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
                                hi6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = uoe.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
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
                        ey5.e("executor");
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
                    ph9 ph9Var2 = new ph9();
                    ph9Var2.a = new oz4(dre.a(i), (byte) 2);
                    if (i == 0) {
                        ph9Var2.a = new mz4("activity is cancelled by the user.");
                    }
                    j53 j53Var2 = new j53(a2Var2, ph9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal5)) {
                        return;
                    }
                    j53Var2.invoke();
                    return;
                }
                try {
                    y0f.a(i53Var.e);
                    sz4 d = i53Var.d(kjd.f(intent2));
                    CancellationSignal cancellationSignal6 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal6)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) d, (byte) 14));
                    return;
                } catch (bp e) {
                    ph9 ph9Var3 = new ph9();
                    ph9Var3.a = new oz4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        ph9Var3.a = new mz4(e.getMessage());
                    } else if (k53.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        ph9Var3.a = new qz4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal7)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) ph9Var3, (byte) 15));
                    return;
                } catch (pz4 e2) {
                    CancellationSignal cancellationSignal8 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal8)) {
                        return;
                    }
                    i53Var.f().execute(new h53(i53Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    oz4 oz4Var = new oz4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = i53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y53.a(cancellationSignal9)) {
                        return;
                    }
                    i53Var.f().execute(new ty2((Object) i53Var, (Object) oz4Var, (byte) 13));
                    return;
                }
            case 2:
                bundle.getClass();
                i43 i43Var3 = new i43(2, k53.a, f53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                p53 p53Var = (p53) this.b;
                Executor executor5 = p53Var.g;
                if (executor5 == null) {
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var2 = p53Var.f;
                if (a53Var2 == null) {
                    ey5.e("callback");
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
                    ph9 ph9Var4 = new ph9();
                    ph9Var4.a = new n33(dre.a(i), (byte) 2);
                    if (i == 0) {
                        ph9Var4.a = new m33("activity is cancelled by the user.");
                    }
                    j53 j53Var3 = new j53(a2Var3, ph9Var4, b);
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
                        ey5.e("executor");
                        throw null;
                    }
                }
                z69 z69Var = (z69) p9f.a(byteArrayExtra, z69.CREATOR);
                z69Var.getClass();
                LinkedHashMap linkedHashMap = a79.a;
                k60 k60Var = z69Var.d;
                Object obj = k60Var;
                if (k60Var == null) {
                    j60 j60Var = z69Var.e;
                    obj = j60Var;
                    if (j60Var == null) {
                        l60 l60Var = z69Var.f;
                        obj = l60Var;
                        if (l60Var == null) {
                            trb.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof l60) {
                    l60 l60Var2 = (l60) obj;
                    q74 q74Var = l60Var2.a;
                    q74Var.getClass();
                    i1 i1Var = (i1) a79.a.get(q74Var);
                    String str = l60Var2.b;
                    o33Var = i1Var == null ? new l43(new i1((byte) 26), o40.j("unknown fido gms exception - ", str)) : (q74Var != q74.x || str == null || inb.f(0, 2, str, "Unable to get sync account") < 0) ? new l43(i1Var, str) : new m33("Passkey registration was cancelled by the user.");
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
                        ey5.e("executor");
                        throw null;
                    }
                }
                try {
                    n43 e3 = p53.e(z69Var);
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
                        ey5.e("executor");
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
                        ey5.e("executor");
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
                        ey5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                i43 i43Var4 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                v53 v53Var = (v53) this.b;
                Executor executor11 = v53Var.g;
                if (executor11 == null) {
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var3 = v53Var.f;
                if (a53Var3 == null) {
                    ey5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var4, executor11, a53Var3, v53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) a6e.a(bundle);
                Executor executor12 = v53Var.g;
                if (executor12 == null) {
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var4 = v53Var.f;
                if (a53Var4 != null) {
                    b9f.a(i7, i, intent4, executor12, a53Var4, v53Var.h);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                i43 i43Var5 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                nz4 nz4Var = (nz4) this.b;
                Executor executor13 = nz4Var.g;
                if (executor13 == null) {
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var5 = nz4Var.f;
                if (a53Var5 == null) {
                    ey5.e("callback");
                    throw null;
                }
                if (k53.b(bundle, i43Var5, executor13, a53Var5, nz4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) a6e.a(bundle);
                Executor executor14 = nz4Var.g;
                if (executor14 == null) {
                    ey5.e("executor");
                    throw null;
                }
                a53 a53Var6 = nz4Var.f;
                if (a53Var6 != null) {
                    b9f.a(i8, i, intent5, executor14, a53Var6, nz4Var.h);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            default:
                ev6 ev6Var = (ev6) ((WeakReference) this.b).get();
                if (ev6Var == null || bundle == null) {
                    return;
                }
                synchronized (ev6Var.b) {
                    u37 u37Var = ev6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = k37.b;
                    if (binder == null) {
                        xq5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof xq5)) {
                            vq5 vq5Var = new vq5();
                            vq5Var.a = binder;
                            xq5Var = vq5Var;
                        } else {
                            xq5Var = (xq5) queryLocalInterface;
                        }
                    }
                    u37Var.b(xq5Var);
                    ev6Var.e.c(r68.b(bundle));
                    ArrayList arrayList = ev6Var.c;
                    if (ev6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                ev6Var.d.put(null, new bv6());
                                throw null;
                            }
                            pfc.e();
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
