// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gid extends pid {
    public final th0 b;

    public gid(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
    }

    @Override // pid
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // pid
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, e37.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // pid
    public final void c(sgc sgcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) sgcVar.b;
        th0 th0Var = this.b;
        map.put(th0Var, valueOf);
        th0Var.b(new gjd(sgcVar, th0Var));
    }

    @Override // pid
    public final void d(mhd mhdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(mhdVar.b);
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
