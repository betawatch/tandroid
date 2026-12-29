// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s8g extends b9g {
    public final ji0 b;

    public s8g(int i, ji0 ji0Var) {
        super(i);
        this.b = ji0Var;
    }

    @Override // b9g
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // b9g
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, zt6.q(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // b9g
    public final void c(uk9 uk9Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) uk9Var.b;
        ji0 ji0Var = this.b;
        map.put(ji0Var, valueOf);
        ji0Var.b(new s9g(uk9Var, ji0Var));
    }

    @Override // b9g
    public final void d(y7g y7gVar) {
        try {
            ji0 ji0Var = this.b;
            try {
                try {
                    ji0Var.n(y7gVar.b);
                } catch (DeadObjectException e) {
                    ji0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ji0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
