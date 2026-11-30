// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ubd extends dcd {
    public final jg0 b;

    public ubd(int i, jg0 jg0Var) {
        super(i);
        this.b = jg0Var;
    }

    @Override // dcd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // dcd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, uv6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // dcd
    public final void c(ylc ylcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) ylcVar.b;
        jg0 jg0Var = this.b;
        map.put(jg0Var, valueOf);
        jg0Var.b(new scd(ylcVar, jg0Var));
    }

    @Override // dcd
    public final void d(abd abdVar) {
        try {
            jg0 jg0Var = this.b;
            try {
                try {
                    jg0Var.n(abdVar.b);
                } catch (DeadObjectException e) {
                    jg0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                jg0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
