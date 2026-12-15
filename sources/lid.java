// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lid extends shd {
    public final ytb b;
    public final TaskCompletionSource c;
    public final utf d;

    public lid(int i, ytb ytbVar, TaskCompletionSource taskCompletionSource, utf utfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = ytbVar;
        this.d = utfVar;
        if (i == 2 && ytbVar.b) {
            gi6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // nid
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = z1e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = i9e.a(i2);
                    }
                    a = new em4(str);
                    break;
                } else {
                    if (str == null) {
                        str = i9e.a(i2);
                    }
                    a = new e50(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // nid
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // nid
    public final void c(qgc qgcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qgcVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new eza(qgcVar, taskCompletionSource));
    }

    @Override // nid
    public final void d(khd khdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(khdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(nid.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // shd
    public final xb4[] f(khd khdVar) {
        return this.b.a;
    }

    @Override // shd
    public final boolean g(khd khdVar) {
        return this.b.b;
    }

    @Override // shd
    public final int h(khd khdVar) {
        return this.b.c;
    }
}
