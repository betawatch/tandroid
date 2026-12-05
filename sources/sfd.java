// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sfd extends zed {
    public final hrb b;
    public final TaskCompletionSource c;
    public final arf d;

    public sfd(int i, hrb hrbVar, TaskCompletionSource taskCompletionSource, arf arfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = hrbVar;
        this.d = arfVar;
        if (i == 2 && hrbVar.b) {
            zf6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // ufd
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = gzd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = x5e.a(i2);
                    }
                    a = new il4(str);
                    break;
                } else {
                    if (str == null) {
                        str = x5e.a(i2);
                    }
                    a = new t40(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // ufd
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // ufd
    public final void c(dkb dkbVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) dkbVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new wqb(dkbVar, taskCompletionSource));
    }

    @Override // ufd
    public final void d(red redVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(redVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ufd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // zed
    public final ab4[] f(red redVar) {
        return this.b.a;
    }

    @Override // zed
    public final boolean g(red redVar) {
        return this.b.b;
    }

    @Override // zed
    public final int h(red redVar) {
        return this.b.c;
    }
}
