// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pid extends whd {
    public final eub b;
    public final TaskCompletionSource c;
    public final ytf d;

    public pid(int i, eub eubVar, TaskCompletionSource taskCompletionSource, ytf ytfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = eubVar;
        this.d = ytfVar;
        if (i == 2 && eubVar.b) {
            ji6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // rid
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = d2e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = m9e.a(i2);
                    }
                    a = new fm4(str);
                    break;
                } else {
                    if (str == null) {
                        str = m9e.a(i2);
                    }
                    a = new e50(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // rid
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // rid
    public final void c(ugc ugcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) ugcVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new hza(ugcVar, taskCompletionSource));
    }

    @Override // rid
    public final void d(ohd ohdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(ohdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(rid.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // whd
    public final yb4[] f(ohd ohdVar) {
        return this.b.a;
    }

    @Override // whd
    public final boolean g(ohd ohdVar) {
        return this.b.b;
    }

    @Override // whd
    public final int h(ohd ohdVar) {
        return this.b.c;
    }
}
