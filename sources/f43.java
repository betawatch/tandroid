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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f43 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f43(hw6 hw6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(hw6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        s33 a;
        String string;
        Bundle bundle2;
        l33 a2;
        boolean z;
        l33 l33Var;
        kr5 kr5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                e43 e43Var = new e43(2, g53.a, b53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                g43 g43Var = (g43) this.b;
                Executor executor = g43Var.g;
                if (executor == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var = g43Var.f;
                if (w43Var == null) {
                    ry5.e("callback");
                    throw null;
                }
                if (g53.b(bundle, e43Var, executor, w43Var, g43Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) e9e.a(bundle);
                boolean z2 = g53.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(g43Var, b3);
                CancellationSignal cancellationSignal = g43Var.h;
                if (i != -1) {
                    mj9 mj9Var = new mj9();
                    mj9Var.a = new k33(eue.a(i), (byte) 2);
                    if (i == 0) {
                        mj9Var.a = new j33("activity is cancelled by the user.");
                    }
                    f53 f53Var = new f53(a2Var, mj9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!t53.a(cancellationSignal)) {
                        f53Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = g43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (t53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = g43Var.g;
                        if (executor2 != null) {
                            executor2.execute(new a43(g43Var, b3));
                            return;
                        } else {
                            ry5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : hte.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = g43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (t53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = g43Var.g;
                        if (executor3 != null) {
                            executor3.execute(new qy2((Object) g43Var, (Object) a, (byte) 10));
                            return;
                        } else {
                            ry5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = l33.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                vi6.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = uie.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = g43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = g43Var.g;
                    if (executor4 != null) {
                        executor4.execute(new c43(g43Var, a2, b3));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                e43 e43Var2 = new e43(2, g53.a, b53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                e53 e53Var = (e53) this.b;
                if (g53.b(bundle, e43Var2, e53Var.f(), e53Var.e(), e53Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = g53.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(e53Var, b2);
                CancellationSignal cancellationSignal5 = e53Var.h;
                if (i != -1) {
                    mj9 mj9Var2 = new mj9();
                    mj9Var2.a = new uz4(eue.a(i), (byte) 2);
                    if (i == 0) {
                        mj9Var2.a = new sz4("activity is cancelled by the user.");
                    }
                    f53 f53Var2 = new f53(a2Var2, mj9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal5)) {
                        return;
                    }
                    f53Var2.invoke();
                    return;
                }
                try {
                    f4f.a(e53Var.e);
                    yz4 d = e53Var.d(umd.f(intent2));
                    CancellationSignal cancellationSignal6 = e53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal6)) {
                        return;
                    }
                    e53Var.f().execute(new qy2((Object) e53Var, (Object) d, (byte) 14));
                    return;
                } catch (bp e) {
                    mj9 mj9Var3 = new mj9();
                    mj9Var3.a = new uz4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        mj9Var3.a = new sz4(e.getMessage());
                    } else if (g53.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        mj9Var3.a = new wz4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = e53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal7)) {
                        return;
                    }
                    e53Var.f().execute(new qy2((Object) e53Var, (Object) mj9Var3, (byte) 15));
                    return;
                } catch (vz4 e2) {
                    CancellationSignal cancellationSignal8 = e53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal8)) {
                        return;
                    }
                    e53Var.f().execute(new d53(e53Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    uz4 uz4Var = new uz4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = e53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal9)) {
                        return;
                    }
                    e53Var.f().execute(new qy2((Object) e53Var, (Object) uz4Var, (byte) 13));
                    return;
                }
            case 2:
                bundle.getClass();
                e43 e43Var3 = new e43(2, g53.a, b53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                l53 l53Var = (l53) this.b;
                Executor executor5 = l53Var.g;
                if (executor5 == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var2 = l53Var.f;
                if (w43Var2 == null) {
                    ry5.e("callback");
                    throw null;
                }
                if (g53.b(bundle, e43Var3, executor5, w43Var2, l53Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = g53.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) l53Var, (byte) 3);
                CancellationSignal cancellationSignal10 = l53Var.h;
                if (i != -1) {
                    mj9 mj9Var4 = new mj9();
                    mj9Var4.a = new k33(eue.a(i), (byte) 2);
                    if (i == 0) {
                        mj9Var4.a = new j33("activity is cancelled by the user.");
                    }
                    f53 f53Var3 = new f53(a2Var3, mj9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!t53.a(cancellationSignal10)) {
                        f53Var3.invoke();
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
                    t53 t53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = l53Var.h;
                    t53Var.getClass();
                    if (t53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = l53Var.g;
                    if (executor6 != null) {
                        executor6.execute(new j53(l53Var, b3));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                }
                v89 v89Var = (v89) ycf.a(byteArrayExtra, v89.CREATOR);
                v89Var.getClass();
                LinkedHashMap linkedHashMap = w89.a;
                k60 k60Var = v89Var.d;
                Object obj = k60Var;
                if (k60Var == null) {
                    j60 j60Var = v89Var.e;
                    obj = j60Var;
                    if (j60Var == null) {
                        l60 l60Var = v89Var.f;
                        obj = l60Var;
                        if (l60Var == null) {
                            cub.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof l60) {
                    l60 l60Var2 = (l60) obj;
                    n74 n74Var = l60Var2.a;
                    n74Var.getClass();
                    i1 i1Var = (i1) w89.a.get(n74Var);
                    String str = l60Var2.b;
                    l33Var = i1Var == null ? new h43(new i1((byte) 26), o40.j("unknown fido gms exception - ", str)) : (n74Var != n74.x || str == null || jpb.f(0, 2, str, "Unable to get sync account") < 0) ? new h43(i1Var, str) : new j33("Passkey registration was cancelled by the user.");
                } else {
                    l33Var = null;
                }
                if (l33Var != null) {
                    CancellationSignal cancellationSignal12 = l53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = l53Var.g;
                    if (executor7 != null) {
                        executor7.execute(new k53(l53Var, l33Var, b3));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                }
                try {
                    j43 e3 = l53.e(v89Var);
                    CancellationSignal cancellationSignal13 = l53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = l53Var.g;
                    if (executor8 != null) {
                        executor8.execute(new qy2((Object) l53Var, (Object) e3, (byte) 17));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = l53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = l53Var.g;
                    if (executor9 != null) {
                        executor9.execute(new h53(l53Var, e4, b));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = l53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (t53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = l53Var.g;
                    if (executor10 != null) {
                        executor10.execute(new i53(l53Var, th2, b));
                        return;
                    } else {
                        ry5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                e43 e43Var4 = new e43(2, g53.a, b53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                q53 q53Var = (q53) this.b;
                Executor executor11 = q53Var.g;
                if (executor11 == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var3 = q53Var.f;
                if (w43Var3 == null) {
                    ry5.e("callback");
                    throw null;
                }
                if (g53.b(bundle, e43Var4, executor11, w43Var3, q53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) e9e.a(bundle);
                Executor executor12 = q53Var.g;
                if (executor12 == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var4 = q53Var.f;
                if (w43Var4 != null) {
                    gcf.a(i7, i, intent4, executor12, w43Var4, q53Var.h);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                e43 e43Var5 = new e43(2, g53.a, b53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                tz4 tz4Var = (tz4) this.b;
                Executor executor13 = tz4Var.g;
                if (executor13 == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var5 = tz4Var.f;
                if (w43Var5 == null) {
                    ry5.e("callback");
                    throw null;
                }
                if (g53.b(bundle, e43Var5, executor13, w43Var5, tz4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) e9e.a(bundle);
                Executor executor14 = tz4Var.g;
                if (executor14 == null) {
                    ry5.e("executor");
                    throw null;
                }
                w43 w43Var6 = tz4Var.f;
                if (w43Var6 != null) {
                    gcf.a(i8, i, intent5, executor14, w43Var6, tz4Var.h);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                hw6 hw6Var = (hw6) ((WeakReference) this.b).get();
                if (hw6Var == null || bundle == null) {
                    return;
                }
                synchronized (hw6Var.b) {
                    z47 z47Var = hw6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = p47.b;
                    if (binder == null) {
                        kr5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof kr5)) {
                            ir5 ir5Var = new ir5();
                            ir5Var.a = binder;
                            kr5Var = ir5Var;
                        } else {
                            kr5Var = (kr5) queryLocalInterface;
                        }
                    }
                    z47Var.b(kr5Var);
                    hw6Var.e.c(k88.a(bundle));
                    ArrayList arrayList = hw6Var.c;
                    if (hw6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                hw6Var.d.put(null, new ew6());
                                throw null;
                            }
                            xhc.e();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f43(g53 g53Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = g53Var;
    }
}
