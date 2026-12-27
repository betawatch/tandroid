// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class f73 implements w05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // w05
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                h73 h73Var = (h73) obj2;
                Context context = h73Var.e;
                bk0 bk0Var = (bk0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    j73.a(h73Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", bk0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal)) {
                            h73Var.f().execute(new xc2(h73Var, (byte) 24));
                        }
                    }
                }
                return rdeVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                o73 o73Var = (o73) obj2;
                Context context2 = o73Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    j73.a(o73Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal2)) {
                            Executor executor = o73Var.g;
                            if (executor == null) {
                                i46.f("executor");
                                throw null;
                            }
                            executor.execute(new m73(o73Var, (byte) 0));
                        }
                    }
                }
                return rdeVar;
            case 2:
                t73 t73Var = (t73) obj2;
                Context context3 = t73Var.e;
                gn8 gn8Var = (gn8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", j73.c(t73Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", gn8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return rdeVar;
            default:
                ((nq5) obj3).c.removeCallbacks((sxf) obj2);
                return rdeVar;
        }
    }
}
