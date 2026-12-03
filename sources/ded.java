// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ded extends kdd {
    public final tpb b;
    public final TaskCompletionSource c;
    public final lpf d;

    public ded(int i, tpb tpbVar, TaskCompletionSource taskCompletionSource, lpf lpfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = tpbVar;
        this.d = lpfVar;
        if (i == 2 && tpbVar.b) {
            nf6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // fed
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = qxd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = h4e.a(i2);
                    }
                    a = new xk4(str);
                    break;
                } else {
                    if (str == null) {
                        str = h4e.a(i2);
                    }
                    a = new s40(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // fed
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // fed
    public final void c(pib pibVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) pibVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new ipb(pibVar, taskCompletionSource));
    }

    @Override // fed
    public final void d(cdd cddVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(cddVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(fed.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // kdd
    public final ab4[] f(cdd cddVar) {
        return this.b.a;
    }

    @Override // kdd
    public final boolean g(cdd cddVar) {
        return this.b.b;
    }

    @Override // kdd
    public final int h(cdd cddVar) {
        return this.b.c;
    }
}
