// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r13 implements ns4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r13(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                t13 t13Var = (t13) obj2;
                Context context = t13Var.e;
                bj0 bj0Var = (bj0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j23.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    v13.a(t13Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", bj0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j23.a(cancellationSignal)) {
                            t13Var.f().execute(new w82(t13Var, (byte) 24));
                        }
                    }
                }
                return egfVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                a23 a23Var = (a23) obj2;
                Context context2 = a23Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j23.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    v13.a(a23Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j23.a(cancellationSignal2)) {
                            Executor executor = a23Var.g;
                            if (executor == null) {
                                mt5.e("executor");
                                throw null;
                            }
                            executor.execute(new y13(a23Var, (byte) 0));
                        }
                    }
                }
                return egfVar;
            case 2:
                g23 g23Var = (g23) obj2;
                Context context3 = g23Var.e;
                g98 g98Var = (g98) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j23.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", v13.c(g23Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", g98Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return egfVar;
            default:
                ((dg5) obj3).c.removeCallbacks((azg) obj2);
                return egfVar;
        }
    }
}
