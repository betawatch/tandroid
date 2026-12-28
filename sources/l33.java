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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l33(gv6 gv6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(gv6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        z23 a;
        String string;
        Bundle bundle2;
        s23 a2;
        boolean z;
        s23 s23Var;
        ar5 ar5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                k33 k33Var = new k33(2, m43.a, h43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                m33 m33Var = (m33) this.b;
                Executor executor = m33Var.g;
                if (executor == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var = m33Var.f;
                if (c43Var == null) {
                    uy5.f("callback");
                    throw null;
                }
                if (m43.b(bundle, k33Var, executor, c43Var, m33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) htg.a(bundle);
                boolean z2 = m43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(m33Var, b3);
                CancellationSignal cancellationSignal = m33Var.h;
                if (i != -1) {
                    ug9 ug9Var = new ug9();
                    ug9Var.a = new r23(sfh.a(i), (byte) 2);
                    if (i == 0) {
                        ug9Var.a = new q23("activity is cancelled by the user.");
                    }
                    l43 l43Var = new l43(z1Var, ug9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!a53.a(cancellationSignal)) {
                        l43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = m33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (a53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = m33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new g33(m33Var, b3));
                            return;
                        } else {
                            uy5.f("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.e("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : kfh.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = m33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (a53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = m33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new yw2((Object) m33Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            uy5.f("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.d(intent);
                    } else {
                        int i4 = s23.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                ji6.l("Bundle was missing exception type.");
                                return;
                            }
                            a2 = mdh.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = m33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = m33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new i33(m33Var, a2, b3));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                k33 k33Var2 = new k33(2, m43.a, h43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                k43 k43Var = (k43) this.b;
                if (m43.b(bundle, k33Var2, k43Var.f(), k43Var.e(), k43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = m43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(k43Var, b2);
                CancellationSignal cancellationSignal5 = k43Var.h;
                if (i != -1) {
                    ug9 ug9Var2 = new ug9();
                    ug9Var2.a = new p05(sfh.a(i), (byte) 2);
                    if (i == 0) {
                        ug9Var2.a = new n05("activity is cancelled by the user.");
                    }
                    l43 l43Var2 = new l43(z1Var2, ug9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal5)) {
                        return;
                    }
                    l43Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    boh.a(k43Var.e);
                    t05 d = k43Var.d(c6g.f(intent2));
                    CancellationSignal cancellationSignal6 = k43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal6)) {
                        return;
                    }
                    k43Var.f().execute(new yw2(k43Var, d, b4));
                    return;
                } catch (np e) {
                    ug9 ug9Var3 = new ug9();
                    ug9Var3.a = new p05(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        ug9Var3.a = new n05(e.getMessage());
                    } else if (m43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        ug9Var3.a = new r05(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = k43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal7)) {
                        return;
                    }
                    k43Var.f().execute(new yw2((Object) k43Var, (Object) ug9Var3, (byte) 17));
                    return;
                } catch (q05 e2) {
                    CancellationSignal cancellationSignal8 = k43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal8)) {
                        return;
                    }
                    k43Var.f().execute(new j43(k43Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    p05 p05Var = new p05(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = k43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal9)) {
                        return;
                    }
                    k43Var.f().execute(new yw2((Object) k43Var, (Object) p05Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                k33 k33Var3 = new k33(2, m43.a, h43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                r43 r43Var = (r43) this.b;
                Executor executor5 = r43Var.g;
                if (executor5 == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var2 = r43Var.f;
                if (c43Var2 == null) {
                    uy5.f("callback");
                    throw null;
                }
                if (m43.b(bundle, k33Var3, executor5, c43Var2, r43Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = m43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) r43Var, (byte) 3);
                CancellationSignal cancellationSignal10 = r43Var.h;
                if (i != -1) {
                    ug9 ug9Var4 = new ug9();
                    ug9Var4.a = new r23(sfh.a(i), (byte) 2);
                    if (i == 0) {
                        ug9Var4.a = new q23("activity is cancelled by the user.");
                    }
                    l43 l43Var3 = new l43(z1Var3, ug9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!a53.a(cancellationSignal10)) {
                        l43Var3.invoke();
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
                    a53 a53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = r43Var.h;
                    a53Var.getClass();
                    if (a53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = r43Var.g;
                    if (executor6 != null) {
                        executor6.execute(new p43(r43Var, b3));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                }
                i69 i69Var = (i69) xwh.a(byteArrayExtra, i69.CREATOR);
                i69Var.getClass();
                LinkedHashMap linkedHashMap = j69.a;
                d70 d70Var = i69Var.d;
                Object obj = d70Var;
                if (d70Var == null) {
                    c70 c70Var = i69Var.e;
                    obj = c70Var;
                    if (c70Var == null) {
                        e70 e70Var = i69Var.f;
                        obj = e70Var;
                        if (e70Var == null) {
                            vce.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof e70) {
                    e70 e70Var2 = (e70) obj;
                    w74 w74Var = e70Var2.a;
                    w74Var.getClass();
                    h1 h1Var = (h1) j69.a.get(w74Var);
                    String str = e70Var2.b;
                    s23Var = h1Var == null ? new n33(new h1((byte) 26), h50.i("unknown fido gms exception - ", str)) : (w74Var != w74.x || str == null || ilb.f(0, 2, str, "Unable to get sync account") < 0) ? new n33(h1Var, str) : new q23("Passkey registration was cancelled by the user.");
                } else {
                    s23Var = null;
                }
                if (s23Var != null) {
                    CancellationSignal cancellationSignal12 = r43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = r43Var.g;
                    if (executor7 != null) {
                        executor7.execute(new q43(r43Var, s23Var, b3));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                }
                try {
                    p33 e3 = r43.e(i69Var);
                    CancellationSignal cancellationSignal13 = r43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = r43Var.g;
                    if (executor8 != null) {
                        executor8.execute(new yw2((Object) r43Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = r43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = r43Var.g;
                    if (executor9 != null) {
                        executor9.execute(new n43(r43Var, e4, b));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = r43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (a53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = r43Var.g;
                    if (executor10 != null) {
                        executor10.execute(new o43(r43Var, th2, b));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                k33 k33Var4 = new k33(2, m43.a, h43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                x43 x43Var = (x43) this.b;
                Executor executor11 = x43Var.g;
                if (executor11 == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var3 = x43Var.f;
                if (c43Var3 == null) {
                    uy5.f("callback");
                    throw null;
                }
                if (m43.b(bundle, k33Var4, executor11, c43Var3, x43Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) htg.a(bundle);
                Executor executor12 = x43Var.g;
                if (executor12 == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var4 = x43Var.f;
                if (c43Var4 != null) {
                    dwh.a(i7, i, intent4, executor12, c43Var4, x43Var.h);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                k33 k33Var5 = new k33(2, m43.a, h43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                o05 o05Var = (o05) this.b;
                Executor executor13 = o05Var.g;
                if (executor13 == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var5 = o05Var.f;
                if (c43Var5 == null) {
                    uy5.f("callback");
                    throw null;
                }
                if (m43.b(bundle, k33Var5, executor13, c43Var5, o05Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) htg.a(bundle);
                Executor executor14 = o05Var.g;
                if (executor14 == null) {
                    uy5.f("executor");
                    throw null;
                }
                c43 c43Var6 = o05Var.f;
                if (c43Var6 != null) {
                    dwh.a(i8, i, intent5, executor14, c43Var6, o05Var.h);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                gv6 gv6Var = (gv6) ((WeakReference) this.b).get();
                if (gv6Var == null || bundle == null) {
                    return;
                }
                synchronized (gv6Var.b) {
                    u37 u37Var = gv6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = k37.b;
                    if (binder == null) {
                        ar5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof ar5)) {
                            yq5 yq5Var = new yq5();
                            yq5Var.a = binder;
                            ar5Var = yq5Var;
                        } else {
                            ar5Var = (ar5) queryLocalInterface;
                        }
                    }
                    u37Var.b(ar5Var);
                    gv6Var.e.c(x68.f(bundle));
                    ArrayList arrayList = gv6Var.c;
                    if (gv6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                gv6Var.d.put(null, new dv6());
                                throw null;
                            }
                            wte.g();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l33(m43 m43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = m43Var;
    }
}
