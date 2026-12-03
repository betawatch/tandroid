// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class l43 implements nu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                n43 n43Var = (n43) obj2;
                Context context = n43Var.e;
                hi0 hi0Var = (hi0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d53.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    p43.a(n43Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", hi0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal)) {
                            n43Var.f().execute(new ce2(n43Var, (byte) 22));
                        }
                    }
                }
                return gfcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                u43 u43Var = (u43) obj2;
                Context context2 = u43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d53.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    p43.a(u43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal2)) {
                            Executor executor = u43Var.g;
                            if (executor == null) {
                                qv5.e("executor");
                                throw null;
                            }
                            executor.execute(new s43(u43Var, (byte) 0));
                        }
                    }
                }
                return gfcVar;
            case 2:
                a53 a53Var = (a53) obj2;
                Context context3 = a53Var.e;
                pb8 pb8Var = (pb8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d53.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", p43.c(a53Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", pb8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return gfcVar;
            default:
                ((gi5) obj3).c.removeCallbacks((cxd) obj2);
                return gfcVar;
        }
    }
}
