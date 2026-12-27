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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h63 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h63(p17 p17Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(p17Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        u53 a;
        String string;
        Bundle bundle2;
        m53 a2;
        boolean z;
        m53 m53Var;
        nw5 nw5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                g63 g63Var = new g63(2, i73.a, d73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                i63 i63Var = (i63) this.b;
                Executor executor = i63Var.g;
                if (executor == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var = i63Var.f;
                if (z63Var == null) {
                    g46.f("callback");
                    throw null;
                }
                if (i73.b(bundle, g63Var, executor, z63Var, i63Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) d1g.a(bundle);
                boolean z2 = i73.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                z1 z1Var = new z1(i63Var, b3);
                CancellationSignal cancellationSignal = i63Var.h;
                if (i != -1) {
                    ap9 ap9Var = new ap9();
                    ap9Var.a = new l53(nng.a(i), (byte) 2);
                    if (i == 0) {
                        ap9Var.a = new k53("activity is cancelled by the user.");
                    }
                    h73 h73Var = new h73(z1Var, ap9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!v73.a(cancellationSignal)) {
                        h73Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = i63Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (v73.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = i63Var.g;
                        if (executor2 != null) {
                            executor2.execute(new c63(i63Var, b3));
                            return;
                        } else {
                            g46.f("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : smg.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = i63Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (v73.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = i63Var.g;
                        if (executor3 != null) {
                            executor3.execute(new rz2((Object) i63Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            g46.f("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.b(intent);
                    } else {
                        int i4 = m53.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                no6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = qkg.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = i63Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = i63Var.g;
                    if (executor4 != null) {
                        executor4.execute(new e63(i63Var, a2, b3));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                g63 g63Var2 = new g63(2, i73.a, d73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                g73 g73Var = (g73) this.b;
                if (i73.b(bundle, g63Var2, g73Var.f(), g73Var.e(), g73Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = i73.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                z1 z1Var2 = new z1(g73Var, b2);
                CancellationSignal cancellationSignal5 = g73Var.h;
                if (i != -1) {
                    ap9 ap9Var2 = new ap9();
                    ap9Var2.a = new p45(nng.a(i), (byte) 2);
                    if (i == 0) {
                        ap9Var2.a = new n45("activity is cancelled by the user.");
                    }
                    h73 h73Var2 = new h73(z1Var2, ap9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal5)) {
                        return;
                    }
                    h73Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    uvg.a(g73Var.e);
                    t45 d = g73Var.d(fef.f(intent2));
                    CancellationSignal cancellationSignal6 = g73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal6)) {
                        return;
                    }
                    g73Var.f().execute(new rz2(g73Var, d, b4));
                    return;
                } catch (aq e) {
                    ap9 ap9Var3 = new ap9();
                    ap9Var3.a = new p45(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        ap9Var3.a = new n45(e.getMessage());
                    } else if (i73.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        ap9Var3.a = new r45(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = g73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal7)) {
                        return;
                    }
                    g73Var.f().execute(new rz2((Object) g73Var, (Object) ap9Var3, (byte) 17));
                    return;
                } catch (q45 e2) {
                    CancellationSignal cancellationSignal8 = g73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal8)) {
                        return;
                    }
                    g73Var.f().execute(new f73(g73Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    p45 p45Var = new p45(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = g73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal9)) {
                        return;
                    }
                    g73Var.f().execute(new rz2((Object) g73Var, (Object) p45Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                g63 g63Var3 = new g63(2, i73.a, d73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                n73 n73Var = (n73) this.b;
                Executor executor5 = n73Var.g;
                if (executor5 == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var2 = n73Var.f;
                if (z63Var2 == null) {
                    g46.f("callback");
                    throw null;
                }
                if (i73.b(bundle, g63Var3, executor5, z63Var2, n73Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = i73.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                z1 z1Var3 = new z1((Object) n73Var, (byte) 3);
                CancellationSignal cancellationSignal10 = n73Var.h;
                if (i != -1) {
                    ap9 ap9Var4 = new ap9();
                    ap9Var4.a = new l53(nng.a(i), (byte) 2);
                    if (i == 0) {
                        ap9Var4.a = new k53("activity is cancelled by the user.");
                    }
                    h73 h73Var3 = new h73(z1Var3, ap9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!v73.a(cancellationSignal10)) {
                        h73Var3.invoke();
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
                    v73 v73Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = n73Var.h;
                    v73Var.getClass();
                    if (v73.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = n73Var.g;
                    if (executor6 != null) {
                        executor6.execute(new l73(n73Var, b3));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                }
                ie9 ie9Var = (ie9) t4h.a(byteArrayExtra, ie9.CREATOR);
                ie9Var.getClass();
                LinkedHashMap linkedHashMap = je9.a;
                t70 t70Var = ie9Var.d;
                Object obj = t70Var;
                if (t70Var == null) {
                    s70 s70Var = ie9Var.e;
                    obj = s70Var;
                    if (s70Var == null) {
                        u70 u70Var = ie9Var.f;
                        obj = u70Var;
                        if (u70Var == null) {
                            ujd.b("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof u70) {
                    u70 u70Var2 = (u70) obj;
                    lb4 lb4Var = u70Var2.a;
                    lb4Var.getClass();
                    h1 h1Var = (h1) je9.a.get(lb4Var);
                    String str = u70Var2.b;
                    m53Var = h1Var == null ? new j63(new h1((byte) 26), w50.i("unknown fido gms exception - ", str)) : (lb4Var != lb4.x || str == null || yvb.f(0, 2, str, "Unable to get sync account") < 0) ? new j63(h1Var, str) : new k53("Passkey registration was cancelled by the user.");
                } else {
                    m53Var = null;
                }
                if (m53Var != null) {
                    CancellationSignal cancellationSignal12 = n73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = n73Var.g;
                    if (executor7 != null) {
                        executor7.execute(new m73(n73Var, m53Var, b3));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                }
                try {
                    l63 e3 = n73.e(ie9Var);
                    CancellationSignal cancellationSignal13 = n73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = n73Var.g;
                    if (executor8 != null) {
                        executor8.execute(new rz2((Object) n73Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = n73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = n73Var.g;
                    if (executor9 != null) {
                        executor9.execute(new j73(n73Var, e4, b));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = n73Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (v73.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = n73Var.g;
                    if (executor10 != null) {
                        executor10.execute(new k73(n73Var, th2, b));
                        return;
                    } else {
                        g46.f("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                g63 g63Var4 = new g63(2, i73.a, d73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                s73 s73Var = (s73) this.b;
                Executor executor11 = s73Var.g;
                if (executor11 == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var3 = s73Var.f;
                if (z63Var3 == null) {
                    g46.f("callback");
                    throw null;
                }
                if (i73.b(bundle, g63Var4, executor11, z63Var3, s73Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) d1g.a(bundle);
                Executor executor12 = s73Var.g;
                if (executor12 == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var4 = s73Var.f;
                if (z63Var4 != null) {
                    b4h.a(i7, i, intent4, executor12, z63Var4, s73Var.h);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                g63 g63Var5 = new g63(2, i73.a, d73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                o45 o45Var = (o45) this.b;
                Executor executor13 = o45Var.g;
                if (executor13 == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var5 = o45Var.f;
                if (z63Var5 == null) {
                    g46.f("callback");
                    throw null;
                }
                if (i73.b(bundle, g63Var5, executor13, z63Var5, o45Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) d1g.a(bundle);
                Executor executor14 = o45Var.g;
                if (executor14 == null) {
                    g46.f("executor");
                    throw null;
                }
                z63 z63Var6 = o45Var.f;
                if (z63Var6 != null) {
                    b4h.a(i8, i, intent5, executor14, z63Var6, o45Var.h);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                p17 p17Var = (p17) ((WeakReference) this.b).get();
                if (p17Var == null || bundle == null) {
                    return;
                }
                synchronized (p17Var.b) {
                    da7 da7Var = p17Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = t97.b;
                    if (binder == null) {
                        nw5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof nw5)) {
                            lw5 lw5Var = new lw5();
                            lw5Var.a = binder;
                            nw5Var = lw5Var;
                        } else {
                            nw5Var = (nw5) queryLocalInterface;
                        }
                    }
                    da7Var.b(nw5Var);
                    p17Var.e.c(rd8.f(bundle));
                    ArrayList arrayList = p17Var.c;
                    if (p17Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                p17Var.d.put(null, new m17());
                                throw null;
                            }
                            mvd.f();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h63(i73 i73Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = i73Var;
    }
}
