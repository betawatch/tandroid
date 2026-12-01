// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class edd extends lcd {
    public final apb b;
    public final TaskCompletionSource c;
    public final lof d;

    public edd(int i, apb apbVar, TaskCompletionSource taskCompletionSource, lof lofVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = apbVar;
        this.d = lofVar;
        if (i == 2 && apbVar.b) {
            ue6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // gdd
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = qwd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = h3e.a(i2);
                    }
                    a = new ek4(str);
                    break;
                } else {
                    if (str == null) {
                        str = h3e.a(i2);
                    }
                    a = new f40(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // gdd
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // gdd
    public final void c(pob pobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) pobVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new whb(pobVar, taskCompletionSource));
    }

    @Override // gdd
    public final void d(dcd dcdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(dcdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(gdd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // lcd
    public final ha4[] f(dcd dcdVar) {
        return this.b.a;
    }

    @Override // lcd
    public final boolean g(dcd dcdVar) {
        return this.b.b;
    }

    @Override // lcd
    public final int h(dcd dcdVar) {
        return this.b.c;
    }
}
