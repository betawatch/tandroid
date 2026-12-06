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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class s33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s33(mt6 mt6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(mt6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        f33 a;
        String string;
        Bundle bundle2;
        x23 a2;
        boolean z;
        x23 x23Var;
        wo5 wo5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                r33 r33Var = new r33(2, s43.a, n43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                t33 t33Var = (t33) this.b;
                Executor executor = t33Var.g;
                if (executor == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var = t33Var.f;
                if (j43Var == null) {
                    dw5.e("callback");
                    throw null;
                }
                if (s43.b(bundle, r33Var, executor, j43Var, t33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) k3e.a(bundle);
                boolean z2 = s43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(t33Var, b3);
                CancellationSignal cancellationSignal = t33Var.h;
                if (i != -1) {
                    of9 of9Var = new of9();
                    of9Var.a = new w23(joe.a(i), (byte) 2);
                    if (i == 0) {
                        of9Var.a = new v23("activity is cancelled by the user.");
                    }
                    r43 r43Var = new r43(a2Var, of9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!g53.a(cancellationSignal)) {
                        r43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (g53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = t33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new n33(t33Var, b3));
                            return;
                        } else {
                            dw5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : nne.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (g53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = t33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new dx2((Object) t33Var, (Object) a, (byte) 11));
                            return;
                        } else {
                            dw5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = x23.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                eg6.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = yle.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = t33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = t33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new p33(t33Var, a2, b3));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                r33 r33Var2 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                q43 q43Var = (q43) this.b;
                if (s43.b(bundle, r33Var2, q43Var.f(), q43Var.e(), q43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = s43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(q43Var, b2);
                CancellationSignal cancellationSignal5 = q43Var.h;
                if (i != -1) {
                    of9 of9Var2 = new of9();
                    of9Var2.a = new vy4(joe.a(i), (byte) 2);
                    if (i == 0) {
                        of9Var2.a = new ty4("activity is cancelled by the user.");
                    }
                    r43 r43Var2 = new r43(a2Var2, of9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal5)) {
                        return;
                    }
                    r43Var2.invoke();
                    return;
                }
                try {
                    eye.a(q43Var.e);
                    zy4 d = q43Var.d(ugd.f(intent2));
                    CancellationSignal cancellationSignal6 = q43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal6)) {
                        return;
                    }
                    q43Var.f().execute(new dx2((Object) q43Var, (Object) d, (byte) 15));
                    return;
                } catch (to e) {
                    of9 of9Var3 = new of9();
                    of9Var3.a = new vy4(e.getMessage(), (byte) 2);
                    byte b4 = 16;
                    if (e.getStatusCode() == 16) {
                        of9Var3.a = new ty4(e.getMessage());
                    } else if (s43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        of9Var3.a = new xy4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = q43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal7)) {
                        return;
                    }
                    q43Var.f().execute(new dx2(q43Var, of9Var3, b4));
                    return;
                } catch (wy4 e2) {
                    CancellationSignal cancellationSignal8 = q43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal8)) {
                        return;
                    }
                    q43Var.f().execute(new p43(q43Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    vy4 vy4Var = new vy4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = q43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal9)) {
                        return;
                    }
                    q43Var.f().execute(new dx2((Object) q43Var, (Object) vy4Var, (byte) 14));
                    return;
                }
            case 2:
                bundle.getClass();
                r33 r33Var3 = new r33(2, s43.a, n43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                x43 x43Var = (x43) this.b;
                Executor executor5 = x43Var.g;
                if (executor5 == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var2 = x43Var.f;
                if (j43Var2 == null) {
                    dw5.e("callback");
                    throw null;
                }
                if (s43.b(bundle, r33Var3, executor5, j43Var2, x43Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = s43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) x43Var, (byte) 3);
                CancellationSignal cancellationSignal10 = x43Var.h;
                if (i != -1) {
                    of9 of9Var4 = new of9();
                    of9Var4.a = new w23(joe.a(i), (byte) 2);
                    if (i == 0) {
                        of9Var4.a = new v23("activity is cancelled by the user.");
                    }
                    r43 r43Var3 = new r43(a2Var3, of9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!g53.a(cancellationSignal10)) {
                        r43Var3.invoke();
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
                    g53 g53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = x43Var.h;
                    g53Var.getClass();
                    if (g53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = x43Var.g;
                    if (executor6 != null) {
                        executor6.execute(new v43(x43Var, b3));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                }
                v49 v49Var = (v49) x6f.a(byteArrayExtra, v49.CREATOR);
                v49Var.getClass();
                LinkedHashMap linkedHashMap = w49.a;
                e60 e60Var = v49Var.d;
                Object obj = e60Var;
                if (e60Var == null) {
                    d60 d60Var = v49Var.e;
                    obj = d60Var;
                    if (d60Var == null) {
                        f60 f60Var = v49Var.f;
                        obj = f60Var;
                        if (f60Var == null) {
                            fpb.c("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof f60) {
                    f60 f60Var2 = (f60) obj;
                    w64 w64Var = f60Var2.a;
                    w64Var.getClass();
                    i1 i1Var = (i1) w49.a.get(w64Var);
                    String str = f60Var2.b;
                    x23Var = i1Var == null ? new u33(new i1((byte) 26), f10.i("unknown fido gms exception - ", str)) : (w64Var != w64.x || str == null || vkb.f(0, 2, str, "Unable to get sync account") < 0) ? new u33(i1Var, str) : new v23("Passkey registration was cancelled by the user.");
                } else {
                    x23Var = null;
                }
                if (x23Var != null) {
                    CancellationSignal cancellationSignal12 = x43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = x43Var.g;
                    if (executor7 != null) {
                        executor7.execute(new w43(x43Var, x23Var, b3));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                }
                try {
                    w33 e3 = x43.e(v49Var);
                    CancellationSignal cancellationSignal13 = x43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = x43Var.g;
                    if (executor8 != null) {
                        executor8.execute(new dx2((Object) x43Var, (Object) e3, (byte) 18));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = x43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = x43Var.g;
                    if (executor9 != null) {
                        executor9.execute(new t43(x43Var, e4, b));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = x43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (g53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = x43Var.g;
                    if (executor10 != null) {
                        executor10.execute(new u43(x43Var, th2, b));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                r33 r33Var4 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                d53 d53Var = (d53) this.b;
                Executor executor11 = d53Var.g;
                if (executor11 == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var3 = d53Var.f;
                if (j43Var3 == null) {
                    dw5.e("callback");
                    throw null;
                }
                if (s43.b(bundle, r33Var4, executor11, j43Var3, d53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) k3e.a(bundle);
                Executor executor12 = d53Var.g;
                if (executor12 == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var4 = d53Var.f;
                if (j43Var4 != null) {
                    f6f.a(i7, i, intent4, executor12, j43Var4, d53Var.h);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                r33 r33Var5 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                uy4 uy4Var = (uy4) this.b;
                Executor executor13 = uy4Var.g;
                if (executor13 == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var5 = uy4Var.f;
                if (j43Var5 == null) {
                    dw5.e("callback");
                    throw null;
                }
                if (s43.b(bundle, r33Var5, executor13, j43Var5, uy4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) k3e.a(bundle);
                Executor executor14 = uy4Var.g;
                if (executor14 == null) {
                    dw5.e("executor");
                    throw null;
                }
                j43 j43Var6 = uy4Var.f;
                if (j43Var6 != null) {
                    f6f.a(i8, i, intent5, executor14, j43Var6, uy4Var.h);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                mt6 mt6Var = (mt6) ((WeakReference) this.b).get();
                if (mt6Var == null || bundle == null) {
                    return;
                }
                synchronized (mt6Var.b) {
                    d27 d27Var = mt6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = t17.b;
                    if (binder == null) {
                        wo5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof wo5)) {
                            uo5 uo5Var = new uo5();
                            uo5Var.a = binder;
                            wo5Var = uo5Var;
                        } else {
                            wo5Var = (wo5) queryLocalInterface;
                        }
                    }
                    d27Var.b(wo5Var);
                    mt6Var.e.c(p48.b(bundle));
                    ArrayList arrayList = mt6Var.c;
                    if (mt6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                mt6Var.d.put(null, new jt6());
                                throw null;
                            }
                            lec.d();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s33(s43 s43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = s43Var;
    }
}
