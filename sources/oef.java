// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oef extends xef {
    public final cj0 b;

    public oef(int i, cj0 cj0Var) {
        super(i);
        this.b = cj0Var;
    }

    @Override // xef
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // xef
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, qz6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // xef
    public final void c(l8b l8bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) l8bVar.b;
        cj0 cj0Var = this.b;
        map.put(cj0Var, valueOf);
        cj0Var.b(new off(l8bVar, cj0Var));
    }

    @Override // xef
    public final void d(udf udfVar) {
        try {
            cj0 cj0Var = this.b;
            try {
                try {
                    cj0Var.n(udfVar.b);
                } catch (DeadObjectException e) {
                    cj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                cj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
