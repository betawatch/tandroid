// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class t33 implements ws4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                v33 v33Var = (v33) obj2;
                Context context = v33Var.e;
                ji0 ji0Var = (ji0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    x33.a(v33Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ji0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal)) {
                            v33Var.f().execute(new rd2(v33Var, (byte) 22));
                        }
                    }
                }
                return iccVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                c43 c43Var = (c43) obj2;
                Context context2 = c43Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    x33.a(c43Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal2)) {
                            Executor executor = c43Var.g;
                            if (executor == null) {
                                pt5.e("executor");
                                throw null;
                            }
                            executor.execute(new a43(c43Var, (byte) 0));
                        }
                    }
                }
                return iccVar;
            case 2:
                h43 h43Var = (h43) obj2;
                Context context3 = h43Var.e;
                y88 y88Var = (y88) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", x33.c(h43Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", y88Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return iccVar;
            default:
                ((eg5) obj3).c.removeCallbacks((ttd) obj2);
                return iccVar;
        }
    }
}
