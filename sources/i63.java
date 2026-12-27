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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i63 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i63(d27 d27Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(d27Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        v53 a;
        String string;
        Bundle bundle2;
        n53 a2;
        boolean z;
        n53 n53Var;
        pw5 pw5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                h63 h63Var = new h63(2, j73.a, e73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                j63 j63Var = (j63) this.b;
                Executor executor = j63Var.g;
                if (executor == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var = j63Var.f;
                if (a73Var == null) {
                    i46.f("callback");
                    throw null;
                }
                if (j73.b(bundle, h63Var, executor, a73Var, j63Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) p2g.a(bundle);
                boolean z2 = j73.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(j63Var, b3);
                CancellationSignal cancellationSignal = j63Var.h;
                if (i != -1) {
                    zp9 zp9Var = new zp9();
                    zp9Var.a = new m53(uog.a(i), (byte) 2);
                    if (i == 0) {
                        zp9Var.a = new l53("activity is cancelled by the user.");
                    }
                    i73 i73Var = new i73(z1Var, zp9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!w73.a(cancellationSignal)) {
                        i73Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = j63Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (w73.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = j63Var.g;
                        if (executor2 != null) {
                            executor2.execute(new d63(j63Var, b3));
                            return;
                        } else {
                            i46.f("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : qng.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = j63Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (w73.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = j63Var.g;
                        if (executor3 != null) {
                            executor3.execute(new sz2((Object) j63Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            i46.f("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.b(intent);
                    } else {
                        int i4 = n53.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                po6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = zlg.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = j63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = j63Var.g;
                    if (executor4 != null) {
                        executor4.execute(new f63(j63Var, a2, b3));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                h63 h63Var2 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                h73 h73Var = (h73) this.b;
                if (j73.b(bundle, h63Var2, h73Var.f(), h73Var.e(), h73Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = j73.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(h73Var, b2);
                CancellationSignal cancellationSignal5 = h73Var.h;
                if (i != -1) {
                    zp9 zp9Var2 = new zp9();
                    zp9Var2.a = new q45(uog.a(i), (byte) 2);
                    if (i == 0) {
                        zp9Var2.a = new o45("activity is cancelled by the user.");
                    }
                    i73 i73Var2 = new i73(z1Var2, zp9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal5)) {
                        return;
                    }
                    i73Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    hxg.a(h73Var.e);
                    u45 d = h73Var.d(uff.f(intent2));
                    CancellationSignal cancellationSignal6 = h73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal6)) {
                        return;
                    }
                    h73Var.f().execute(new sz2(h73Var, d, b4));
                    return;
                } catch (aq e) {
                    zp9 zp9Var3 = new zp9();
                    zp9Var3.a = new q45(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        zp9Var3.a = new o45(e.getMessage());
                    } else if (j73.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        zp9Var3.a = new s45(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = h73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal7)) {
                        return;
                    }
                    h73Var.f().execute(new sz2((Object) h73Var, (Object) zp9Var3, (byte) 17));
                    return;
                } catch (r45 e2) {
                    CancellationSignal cancellationSignal8 = h73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal8)) {
                        return;
                    }
                    h73Var.f().execute(new g73(h73Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    q45 q45Var = new q45(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = h73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal9)) {
                        return;
                    }
                    h73Var.f().execute(new sz2((Object) h73Var, (Object) q45Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                h63 h63Var3 = new h63(2, j73.a, e73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                o73 o73Var = (o73) this.b;
                Executor executor5 = o73Var.g;
                if (executor5 == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var2 = o73Var.f;
                if (a73Var2 == null) {
                    i46.f("callback");
                    throw null;
                }
                if (j73.b(bundle, h63Var3, executor5, a73Var2, o73Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = j73.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) o73Var, (byte) 3);
                CancellationSignal cancellationSignal10 = o73Var.h;
                if (i != -1) {
                    zp9 zp9Var4 = new zp9();
                    zp9Var4.a = new m53(uog.a(i), (byte) 2);
                    if (i == 0) {
                        zp9Var4.a = new l53("activity is cancelled by the user.");
                    }
                    i73 i73Var3 = new i73(z1Var3, zp9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!w73.a(cancellationSignal10)) {
                        i73Var3.invoke();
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
                    w73 w73Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = o73Var.h;
                    w73Var.getClass();
                    if (w73.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = o73Var.g;
                    if (executor6 != null) {
                        executor6.execute(new m73(o73Var, b3));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                }
                if9 if9Var = (if9) h6h.a(byteArrayExtra, if9.CREATOR);
                if9Var.getClass();
                LinkedHashMap linkedHashMap = jf9.a;
                t70 t70Var = if9Var.d;
                Object obj = t70Var;
                if (t70Var == null) {
                    s70 s70Var = if9Var.e;
                    obj = s70Var;
                    if (s70Var == null) {
                        u70 u70Var = if9Var.f;
                        obj = u70Var;
                        if (u70Var == null) {
                            dld.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof u70) {
                    u70 u70Var2 = (u70) obj;
                    mb4 mb4Var = u70Var2.a;
                    mb4Var.getClass();
                    h1 h1Var = (h1) jf9.a.get(mb4Var);
                    String str = u70Var2.b;
                    n53Var = h1Var == null ? new k63(new h1((byte) 26), w50.i("unknown fido gms exception - ", str)) : (mb4Var != mb4.x || str == null || wwb.f(0, 2, str, "Unable to get sync account") < 0) ? new k63(h1Var, str) : new l53("Passkey registration was cancelled by the user.");
                } else {
                    n53Var = null;
                }
                if (n53Var != null) {
                    CancellationSignal cancellationSignal12 = o73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = o73Var.g;
                    if (executor7 != null) {
                        executor7.execute(new n73(o73Var, n53Var, b3));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                }
                try {
                    m63 e3 = o73.e(if9Var);
                    CancellationSignal cancellationSignal13 = o73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = o73Var.g;
                    if (executor8 != null) {
                        executor8.execute(new sz2((Object) o73Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = o73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = o73Var.g;
                    if (executor9 != null) {
                        executor9.execute(new k73(o73Var, e4, b));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = o73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (w73.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = o73Var.g;
                    if (executor10 != null) {
                        executor10.execute(new l73(o73Var, th2, b));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                h63 h63Var4 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                t73 t73Var = (t73) this.b;
                Executor executor11 = t73Var.g;
                if (executor11 == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var3 = t73Var.f;
                if (a73Var3 == null) {
                    i46.f("callback");
                    throw null;
                }
                if (j73.b(bundle, h63Var4, executor11, a73Var3, t73Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) p2g.a(bundle);
                Executor executor12 = t73Var.g;
                if (executor12 == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var4 = t73Var.f;
                if (a73Var4 != null) {
                    p5h.a(i7, i, intent4, executor12, a73Var4, t73Var.h);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                h63 h63Var5 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                p45 p45Var = (p45) this.b;
                Executor executor13 = p45Var.g;
                if (executor13 == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var5 = p45Var.f;
                if (a73Var5 == null) {
                    i46.f("callback");
                    throw null;
                }
                if (j73.b(bundle, h63Var5, executor13, a73Var5, p45Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) p2g.a(bundle);
                Executor executor14 = p45Var.g;
                if (executor14 == null) {
                    i46.f("executor");
                    throw null;
                }
                a73 a73Var6 = p45Var.f;
                if (a73Var6 != null) {
                    p5h.a(i8, i, intent5, executor14, a73Var6, p45Var.h);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                d27 d27Var = (d27) ((WeakReference) this.b).get();
                if (d27Var == null || bundle == null) {
                    return;
                }
                synchronized (d27Var.b) {
                    ra7 ra7Var = d27Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = ha7.b;
                    if (binder == null) {
                        pw5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof pw5)) {
                            nw5 nw5Var = new nw5();
                            nw5Var.a = binder;
                            pw5Var = nw5Var;
                        } else {
                            pw5Var = (pw5) queryLocalInterface;
                        }
                    }
                    ra7Var.b(pw5Var);
                    d27Var.e.c(re8.b(bundle));
                    ArrayList arrayList = d27Var.c;
                    if (d27Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                d27Var.d.put(null, new a27());
                                throw null;
                            }
                            zwd.f();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i63(j73 j73Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = j73Var;
    }
}
