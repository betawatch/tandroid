// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kgd extends tgd {
    public final sh0 b;

    public kgd(int i, sh0 sh0Var) {
        super(i);
        this.b = sh0Var;
    }

    @Override // tgd
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // tgd
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, j07.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // tgd
    public final void c(vec vecVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) vecVar.b;
        sh0 sh0Var = this.b;
        map.put(sh0Var, valueOf);
        sh0Var.b(new jhd(vecVar, sh0Var));
    }

    @Override // tgd
    public final void d(qfd qfdVar) {
        try {
            sh0 sh0Var = this.b;
            try {
                try {
                    sh0Var.n(qfdVar.b);
                } catch (DeadObjectException e) {
                    sh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                sh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
