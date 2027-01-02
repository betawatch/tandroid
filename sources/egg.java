// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class egg extends ngg {
    public final ci0 b;

    public egg(int i, ci0 ci0Var) {
        super(i);
        this.b = ci0Var;
    }

    @Override // ngg
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // ngg
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, tm6.r(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // ngg
    public final void c(ubg ubgVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) ubgVar.b;
        ci0 ci0Var = this.b;
        map.put(ci0Var, valueOf);
        ci0Var.b(new chg(ubgVar, ci0Var));
    }

    @Override // ngg
    public final void d(kfg kfgVar) {
        try {
            ci0 ci0Var = this.b;
            try {
                try {
                    ci0Var.n(kfgVar.b);
                } catch (DeadObjectException e) {
                    ci0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ci0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
