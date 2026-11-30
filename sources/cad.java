// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cad extends lad {
    public final jg0 b;

    public cad(int i, jg0 jg0Var) {
        super(i);
        this.b = jg0Var;
    }

    @Override // lad
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // lad
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, uv6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // lad
    public final void c(qkc qkcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qkcVar.b;
        jg0 jg0Var = this.b;
        map.put(jg0Var, valueOf);
        jg0Var.b(new abd(qkcVar, jg0Var));
    }

    @Override // lad
    public final void d(i9d i9dVar) {
        try {
            jg0 jg0Var = this.b;
            try {
                try {
                    jg0Var.n(i9dVar.b);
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
