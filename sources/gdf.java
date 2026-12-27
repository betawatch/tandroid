// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gdf extends ncf {
    public final cmd b;
    public final TaskCompletionSource c;
    public final nkb d;

    public gdf(int i, cmd cmdVar, TaskCompletionSource taskCompletionSource, nkb nkbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = cmdVar;
        this.d = nkbVar;
        if (i == 2 && cmdVar.b) {
            no6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // idf
    public final void a(Status status) {
        this.c.trySetException(this.d.e(status));
    }

    @Override // idf
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // idf
    public final void c(m7b m7bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) m7bVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new y4b(m7bVar, taskCompletionSource));
    }

    @Override // idf
    public final void d(fcf fcfVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(fcfVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(idf.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // ncf
    public final hg4[] f(fcf fcfVar) {
        return this.b.a;
    }

    @Override // ncf
    public final boolean g(fcf fcfVar) {
        return this.b.b;
    }

    @Override // ncf
    public final int h(fcf fcfVar) {
        return this.b.c;
    }
}
