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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r03 implements ns4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ r03(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                w03 w03Var = (w03) obj5;
                Context context = w03Var.e;
                Executor executor = (Executor) obj4;
                l13 l13Var = (l13) obj3;
                d03 d03Var = (d03) obj;
                PendingIntent pendingIntent = d03Var.a;
                i03 i03Var = d03Var.b;
                if (pendingIntent != null) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    v13.a(w03Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j23.a(cancellationSignal)) {
                            Executor executor2 = w03Var.g;
                            if (executor2 == null) {
                                mt5.e("executor");
                                throw null;
                            }
                            executor2.execute(new q03(w03Var, (byte) 0));
                        }
                    }
                } else if (i03Var == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!j23.a(cancellationSignal)) {
                        executor.execute(new p03(l13Var, (byte) 1));
                    }
                    return egfVar;
                }
                if (i03Var != null) {
                    j03 a = grh.a(i03Var.a, i03Var.b);
                    if (a instanceof z03) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j23.a(cancellationSignal)) {
                            executor.execute(new mu2((Object) l13Var, a, (byte) 11));
                        }
                        return egfVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!j23.a(cancellationSignal)) {
                        executor.execute(new p03(l13Var, (byte) 0));
                    }
                }
                return egfVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                fw4 fw4Var = (fw4) obj5;
                Context context2 = fw4Var.e;
                Executor executor3 = (Executor) obj4;
                l13 l13Var2 = (l13) obj3;
                g98 g98Var = (g98) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j23.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    v13.a(fw4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", g98Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j23.a(cancellationSignal2)) {
                            executor3.execute(new p03(l13Var2, (byte) 9));
                        }
                    }
                }
                return egfVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                hm8 hm8Var = (hm8) obj3;
                tk7 tk7Var = (tk7) obj;
                ((jh5) obj6).getClass();
                hm8 hm8Var2 = jh5.c;
                hm8 hm8Var3 = jh5.d;
                String str3 = "";
                if (((String) q1i.a(tk7Var, hm8Var3, "")).equals(str)) {
                    hm8 d = jh5.d(tk7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        jh5.f(tk7Var, str);
                        HashSet hashSet = new HashSet((Collection) q1i.a(tk7Var, hm8Var, new HashSet()));
                        hashSet.add(str);
                        tk7Var.d(hm8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) q1i.a(tk7Var, hm8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) q1i.a(tk7Var, hm8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : tk7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((hm8) entry.getKey()).a;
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
                    tk7Var.d(new hm8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    tk7Var.d(hm8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) q1i.a(tk7Var, hm8Var, new HashSet()));
                hashSet4.add(str);
                tk7Var.d(hm8Var, hashSet4);
                tk7Var.d(hm8Var2, Long.valueOf(longValue + 1));
                tk7Var.d(hm8Var3, str);
                return obj2;
        }
    }
}
