// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k63 implements xz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k63(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                m63 m63Var = (m63) obj2;
                Context context = m63Var.e;
                ej0 ej0Var = (ej0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    o63.a(m63Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", ej0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal)) {
                            m63Var.f().execute(new og2(m63Var, (byte) 21));
                        }
                    }
                }
                return fscVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                t63 t63Var = (t63) obj2;
                Context context2 = t63Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    o63.a(t63Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b73.a(cancellationSignal2)) {
                            Executor executor = t63Var.g;
                            if (executor == null) {
                                j36.e("executor");
                                throw null;
                            }
                            executor.execute(new r63(t63Var, (byte) 0));
                        }
                    }
                }
                return fscVar;
            case 2:
                y63 y63Var = (y63) obj2;
                Context context3 = y63Var.e;
                yl8 yl8Var = (yl8) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", o63.c(y63Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", yl8Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return fscVar;
            default:
                ((pp5) obj3).c.removeCallbacks((vbe) obj2);
                return fscVar;
        }
    }
}
