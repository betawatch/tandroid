// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oad extends xad {
    public final kh0 b;

    public oad(int i, kh0 kh0Var) {
        super(i);
        this.b = kh0Var;
    }

    @Override // xad
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // xad
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, ow6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // xad
    public final void c(nmb nmbVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) nmbVar.b;
        kh0 kh0Var = this.b;
        map.put(kh0Var, valueOf);
        kh0Var.b(new mbd(nmbVar, kh0Var));
    }

    @Override // xad
    public final void d(u9d u9dVar) {
        try {
            kh0 kh0Var = this.b;
            try {
                try {
                    kh0Var.n(u9dVar.b);
                } catch (DeadObjectException e) {
                    kh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                kh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
