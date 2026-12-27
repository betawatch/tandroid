// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class d63 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d63(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                i63 i63Var = (i63) obj5;
                Context context = i63Var.e;
                Executor executor = (Executor) obj4;
                z63 z63Var = (z63) obj3;
                n53 n53Var = (n53) obj;
                PendingIntent pendingIntent = n53Var.a;
                t53 t53Var = n53Var.b;
                if (pendingIntent != null) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    i73.a(i63Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!v73.a(cancellationSignal)) {
                            Executor executor2 = i63Var.g;
                            if (executor2 == null) {
                                g46.f("executor");
                                throw null;
                            }
                            executor2.execute(new c63(i63Var, (byte) 0));
                        }
                    }
                } else if (t53Var == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!v73.a(cancellationSignal)) {
                        executor.execute(new b63(z63Var, (byte) 1));
                    }
                    return fceVar;
                }
                if (t53Var != null) {
                    u53 a = smg.a(t53Var.a, t53Var.b);
                    if (a instanceof l63) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!v73.a(cancellationSignal)) {
                            executor.execute(new rz2((Object) z63Var, a, (byte) 11));
                        }
                        return fceVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!v73.a(cancellationSignal)) {
                        executor.execute(new b63(z63Var, (byte) 0));
                    }
                }
                return fceVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                o45 o45Var = (o45) obj5;
                Context context2 = o45Var.e;
                Executor executor3 = (Executor) obj4;
                z63 z63Var2 = (z63) obj3;
                gm8 gm8Var = (gm8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!v73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    i73.a(o45Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", gm8Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!v73.a(cancellationSignal2)) {
                            executor3.execute(new b63(z63Var2, (byte) 9));
                        }
                    }
                }
                return fceVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                xz8 xz8Var = (xz8) obj3;
                yw7 yw7Var = (yw7) obj;
                ((ur5) obj6).getClass();
                xz8 xz8Var2 = ur5.c;
                xz8 xz8Var3 = ur5.d;
                String str3 = "";
                if (((String) ixg.a(yw7Var, xz8Var3, "")).equals(str)) {
                    xz8 d = ur5.d(yw7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        ur5.f(yw7Var, str);
                        HashSet hashSet = new HashSet((Collection) ixg.a(yw7Var, xz8Var, new HashSet()));
                        hashSet.add(str);
                        yw7Var.d(xz8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) ixg.a(yw7Var, xz8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) ixg.a(yw7Var, xz8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : yw7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((xz8) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    yw7Var.d(new xz8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    yw7Var.d(xz8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) ixg.a(yw7Var, xz8Var, new HashSet()));
                hashSet4.add(str);
                yw7Var.d(xz8Var, hashSet4);
                yw7Var.d(xz8Var2, Long.valueOf(longValue + 1));
                yw7Var.d(xz8Var3, str);
                return obj2;
        }
    }
}
