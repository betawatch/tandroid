// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e73 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                g73 g73Var = (g73) obj2;
                Context context = g73Var.e;
                bk0 bk0Var = (bk0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!v73.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    i73.a(g73Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", bk0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!v73.a(cancellationSignal)) {
                            g73Var.f().execute(new wc2(g73Var, (byte) 24));
                        }
                    }
                }
                return fceVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                n73 n73Var = (n73) obj2;
                Context context2 = n73Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!v73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    i73.a(n73Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!v73.a(cancellationSignal2)) {
                            Executor executor = n73Var.g;
                            if (executor == null) {
                                g46.f("executor");
                                throw null;
                            }
                            executor.execute(new l73(n73Var, (byte) 0));
                        }
                    }
                }
                return fceVar;
            case 2:
                s73 s73Var = (s73) obj2;
                Context context3 = s73Var.e;
                gm8 gm8Var = (gm8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!v73.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", i73.c(s73Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", gm8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return fceVar;
            default:
                ((lq5) obj3).c.removeCallbacks((dwf) obj2);
                return fceVar;
        }
    }
}
