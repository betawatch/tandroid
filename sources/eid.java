// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eid extends nid {
    public final th0 b;

    public eid(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
    }

    @Override // nid
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // nid
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, d37.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // nid
    public final void c(qgc qgcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qgcVar.b;
        th0 th0Var = this.b;
        map.put(th0Var, valueOf);
        th0Var.b(new ejd(qgcVar, th0Var));
    }

    @Override // nid
    public final void d(khd khdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(khdVar.b);
                } catch (DeadObjectException e) {
                    th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
