// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jgg extends sgg {
    public final di0 b;

    public jgg(int i, di0 di0Var) {
        super(i);
        this.b = di0Var;
    }

    @Override // sgg
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // sgg
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, zo6.q(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // sgg
    public final void c(k49 k49Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) k49Var.b;
        di0 di0Var = this.b;
        map.put(di0Var, valueOf);
        di0Var.b(new hhg(k49Var, di0Var));
    }

    @Override // sgg
    public final void d(ofg ofgVar) {
        try {
            di0 di0Var = this.b;
            try {
                try {
                    di0Var.n(ofgVar.b);
                } catch (DeadObjectException e) {
                    di0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                di0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
