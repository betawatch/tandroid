// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ivd extends rvd {
    public final fj0 b;

    public ivd(int i, fj0 fj0Var) {
        super(i);
        this.b = fj0Var;
    }

    @Override // rvd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // rvd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, yz6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // rvd
    public final void c(s8b s8bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) s8bVar.b;
        fj0 fj0Var = this.b;
        map.put(fj0Var, valueOf);
        fj0Var.b(new iwd(s8bVar, fj0Var));
    }

    @Override // rvd
    public final void d(oud oudVar) {
        try {
            fj0 fj0Var = this.b;
            try {
                try {
                    fj0Var.n(oudVar.b);
                } catch (DeadObjectException e) {
                    fj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                fj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
