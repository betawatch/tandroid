// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cid extends jhd {
    public final rtb b;
    public final TaskCompletionSource c;
    public final ktf d;

    public cid(int i, rtb rtbVar, TaskCompletionSource taskCompletionSource, ktf ktfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = rtbVar;
        this.d = ktfVar;
        if (i == 2 && rtbVar.b) {
            ei6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // eid
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = p1e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = y8e.a(i2);
                    }
                    a = new cm4(str);
                    break;
                } else {
                    if (str == null) {
                        str = y8e.a(i2);
                    }
                    a = new e50(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // eid
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // eid
    public final void c(bza bzaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) bzaVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new jgc(bzaVar, taskCompletionSource));
    }

    @Override // eid
    public final void d(bhd bhdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(bhdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(eid.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // jhd
    public final vb4[] f(bhd bhdVar) {
        return this.b.a;
    }

    @Override // jhd
    public final boolean g(bhd bhdVar) {
        return this.b.b;
    }

    @Override // jhd
    public final int h(bhd bhdVar) {
        return this.b.c;
    }
}
