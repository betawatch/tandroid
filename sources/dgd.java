// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dgd extends mgd {
    public final th0 b;

    public dgd(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
    }

    @Override // mgd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // mgd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, xz6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // mgd
    public final void c(qec qecVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qecVar.b;
        th0 th0Var = this.b;
        map.put(th0Var, valueOf);
        th0Var.b(new bhd(qecVar, th0Var));
    }

    @Override // mgd
    public final void d(jfd jfdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(jfdVar.b);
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
