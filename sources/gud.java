// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gud extends ntd {
    public final a3c b;
    public final TaskCompletionSource c;
    public final ukb d;

    public gud(int i, a3c a3cVar, TaskCompletionSource taskCompletionSource, ukb ukbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = a3cVar;
        this.d = ukbVar;
        if (i == 2 && a3cVar.b) {
            to6.k("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // iud
    public final void a(Status status) {
        this.c.trySetException(this.d.d(status));
    }

    @Override // iud
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // iud
    public final void c(t7b t7bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) t7bVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new f5b(t7bVar, taskCompletionSource));
    }

    @Override // iud
    public final void d(ftd ftdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(ftdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(iud.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // ntd
    public final ng4[] f(ftd ftdVar) {
        return this.b.a;
    }

    @Override // ntd
    public final boolean g(ftd ftdVar) {
        return this.b.b;
    }

    @Override // ntd
    public final int h(ftd ftdVar) {
        return this.b.c;
    }
}
