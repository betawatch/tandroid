// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iid extends rid {
    public final th0 b;

    public iid(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
    }

    @Override // rid
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // rid
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, g37.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // rid
    public final void c(ugc ugcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) ugcVar.b;
        th0 th0Var = this.b;
        map.put(th0Var, valueOf);
        th0Var.b(new ijd(ugcVar, th0Var));
    }

    @Override // rid
    public final void d(ohd ohdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(ohdVar.b);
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
