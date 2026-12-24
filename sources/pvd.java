// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pvd extends wud {
    public final g4c b;
    public final TaskCompletionSource c;
    public final tlb d;

    public pvd(int i, g4c g4cVar, TaskCompletionSource taskCompletionSource, tlb tlbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = g4cVar;
        this.d = tlbVar;
        if (i == 2 && g4cVar.b) {
            wo6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // rvd
    public final void a(Status status) {
        this.c.trySetException(this.d.d(status));
    }

    @Override // rvd
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // rvd
    public final void c(s8b s8bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) s8bVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new e6b(s8bVar, taskCompletionSource));
    }

    @Override // rvd
    public final void d(oud oudVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(oudVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(rvd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // wud
    public final pg4[] f(oud oudVar) {
        return this.b.a;
    }

    @Override // wud
    public final boolean g(oud oudVar) {
        return this.b.b;
    }

    @Override // wud
    public final int h(oud oudVar) {
        return this.b.c;
    }
}
