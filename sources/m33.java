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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m33(mw6 mw6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(mw6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        a33 a;
        String string;
        Bundle bundle2;
        t23 a2;
        boolean z;
        t23 t23Var;
        cr5 cr5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                l33 l33Var = new l33(2, n43.a, i43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                n33 n33Var = (n33) this.b;
                Executor executor = n33Var.g;
                if (executor == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var = n33Var.f;
                if (d43Var == null) {
                    vy5.f("callback");
                    throw null;
                }
                if (n43.b(bundle, l33Var, executor, d43Var, n33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) bxg.a(bundle);
                boolean z2 = n43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(n33Var, b3);
                CancellationSignal cancellationSignal = n33Var.h;
                if (i != -1) {
                    mi9 mi9Var = new mi9();
                    mi9Var.a = new s23(ijh.a(i), (byte) 2);
                    if (i == 0) {
                        mi9Var.a = new r23("activity is cancelled by the user.");
                    }
                    m43 m43Var = new m43(z1Var, mi9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b53.a(cancellationSignal)) {
                        m43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = n33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (b53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = n33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new h33(n33Var, b3));
                            return;
                        } else {
                            vy5.f("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.e("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : djh.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = n33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (b53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = n33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new zw2((Object) n33Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            vy5.f("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.d(intent);
                    } else {
                        int i4 = t23.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                ej6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = chh.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = n33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = n33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new j33(n33Var, a2, b3));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                l33 l33Var2 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                l43 l43Var = (l43) this.b;
                if (n43.b(bundle, l33Var2, l43Var.f(), l43Var.e(), l43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = n43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(l43Var, b2);
                CancellationSignal cancellationSignal5 = l43Var.h;
                if (i != -1) {
                    mi9 mi9Var2 = new mi9();
                    mi9Var2.a = new q05(ijh.a(i), (byte) 2);
                    if (i == 0) {
                        mi9Var2.a = new o05("activity is cancelled by the user.");
                    }
                    m43 m43Var2 = new m43(z1Var2, mi9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal5)) {
                        return;
                    }
                    m43Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    qrh.a(l43Var.e);
                    u05 d = l43Var.d(w9g.f(intent2));
                    CancellationSignal cancellationSignal6 = l43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal6)) {
                        return;
                    }
                    l43Var.f().execute(new zw2(l43Var, d, b4));
                    return;
                } catch (np e) {
                    mi9 mi9Var3 = new mi9();
                    mi9Var3.a = new q05(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        mi9Var3.a = new o05(e.getMessage());
                    } else if (n43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        mi9Var3.a = new s05(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = l43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal7)) {
                        return;
                    }
                    l43Var.f().execute(new zw2((Object) l43Var, (Object) mi9Var3, (byte) 17));
                    return;
                } catch (r05 e2) {
                    CancellationSignal cancellationSignal8 = l43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal8)) {
                        return;
                    }
                    l43Var.f().execute(new k43(l43Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    q05 q05Var = new q05(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = l43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal9)) {
                        return;
                    }
                    l43Var.f().execute(new zw2((Object) l43Var, (Object) q05Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                l33 l33Var3 = new l33(2, n43.a, i43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                s43 s43Var = (s43) this.b;
                Executor executor5 = s43Var.g;
                if (executor5 == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var2 = s43Var.f;
                if (d43Var2 == null) {
                    vy5.f("callback");
                    throw null;
                }
                if (n43.b(bundle, l33Var3, executor5, d43Var2, s43Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = n43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) s43Var, (byte) 3);
                CancellationSignal cancellationSignal10 = s43Var.h;
                if (i != -1) {
                    mi9 mi9Var4 = new mi9();
                    mi9Var4.a = new s23(ijh.a(i), (byte) 2);
                    if (i == 0) {
                        mi9Var4.a = new r23("activity is cancelled by the user.");
                    }
                    m43 m43Var3 = new m43(z1Var3, mi9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!b53.a(cancellationSignal10)) {
                        m43Var3.invoke();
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
                    b53 b53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = s43Var.h;
                    b53Var.getClass();
                    if (b53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = s43Var.g;
                    if (executor6 != null) {
                        executor6.execute(new q43(s43Var, b3));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                }
                b89 b89Var = (b89) p0i.a(byteArrayExtra, b89.CREATOR);
                b89Var.getClass();
                LinkedHashMap linkedHashMap = c89.a;
                d70 d70Var = b89Var.d;
                Object obj = d70Var;
                if (d70Var == null) {
                    c70 c70Var = b89Var.e;
                    obj = c70Var;
                    if (c70Var == null) {
                        e70 e70Var = b89Var.f;
                        obj = e70Var;
                        if (e70Var == null) {
                            rfe.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof e70) {
                    e70 e70Var2 = (e70) obj;
                    x74 x74Var = e70Var2.a;
                    x74Var.getClass();
                    h1 h1Var = (h1) c89.a.get(x74Var);
                    String str = e70Var2.b;
                    t23Var = h1Var == null ? new o33(new h1((byte) 26), h50.i("unknown fido gms exception - ", str)) : (x74Var != x74.x || str == null || inb.f(0, 2, str, "Unable to get sync account") < 0) ? new o33(h1Var, str) : new r23("Passkey registration was cancelled by the user.");
                } else {
                    t23Var = null;
                }
                if (t23Var != null) {
                    CancellationSignal cancellationSignal12 = s43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = s43Var.g;
                    if (executor7 != null) {
                        executor7.execute(new r43(s43Var, t23Var, b3));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                }
                try {
                    q33 e3 = s43.e(b89Var);
                    CancellationSignal cancellationSignal13 = s43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = s43Var.g;
                    if (executor8 != null) {
                        executor8.execute(new zw2((Object) s43Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = s43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = s43Var.g;
                    if (executor9 != null) {
                        executor9.execute(new o43(s43Var, e4, b));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = s43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (b53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = s43Var.g;
                    if (executor10 != null) {
                        executor10.execute(new p43(s43Var, th2, b));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                l33 l33Var4 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                y43 y43Var = (y43) this.b;
                Executor executor11 = y43Var.g;
                if (executor11 == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var3 = y43Var.f;
                if (d43Var3 == null) {
                    vy5.f("callback");
                    throw null;
                }
                if (n43.b(bundle, l33Var4, executor11, d43Var3, y43Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) bxg.a(bundle);
                Executor executor12 = y43Var.g;
                if (executor12 == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var4 = y43Var.f;
                if (d43Var4 != null) {
                    vzh.a(i7, i, intent4, executor12, d43Var4, y43Var.h);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                l33 l33Var5 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                p05 p05Var = (p05) this.b;
                Executor executor13 = p05Var.g;
                if (executor13 == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var5 = p05Var.f;
                if (d43Var5 == null) {
                    vy5.f("callback");
                    throw null;
                }
                if (n43.b(bundle, l33Var5, executor13, d43Var5, p05Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) bxg.a(bundle);
                Executor executor14 = p05Var.g;
                if (executor14 == null) {
                    vy5.f("executor");
                    throw null;
                }
                d43 d43Var6 = p05Var.f;
                if (d43Var6 != null) {
                    vzh.a(i8, i, intent5, executor14, d43Var6, p05Var.h);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                mw6 mw6Var = (mw6) ((WeakReference) this.b).get();
                if (mw6Var == null || bundle == null) {
                    return;
                }
                synchronized (mw6Var.b) {
                    b57 b57Var = mw6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = r47.b;
                    if (binder == null) {
                        cr5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof cr5)) {
                            ar5 ar5Var = new ar5();
                            ar5Var.a = binder;
                            cr5Var = ar5Var;
                        } else {
                            cr5Var = (cr5) queryLocalInterface;
                        }
                    }
                    b57Var.b(cr5Var);
                    mw6Var.e.c(p88.b(bundle));
                    ArrayList arrayList = mw6Var.c;
                    if (mw6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                mw6Var.d.put(null, new jw6());
                                throw null;
                            }
                            cze.e();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m33(n43 n43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = n43Var;
    }
}
