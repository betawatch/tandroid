// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jad extends q9d {
    public final mmb b;
    public final TaskCompletionSource c;
    public final rlf d;

    public jad(int i, mmb mmbVar, TaskCompletionSource taskCompletionSource, rlf rlfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = mmbVar;
        this.d = rlfVar;
        if (i == 2 && mmbVar.b) {
            kr5.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // lad
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = ptd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = nzd.a(i2);
                    }
                    a = new cj4(str);
                    break;
                } else {
                    if (str == null) {
                        str = nzd.a(i2);
                    }
                    a = new v30(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // lad
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // lad
    public final void c(qkc qkcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) qkcVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new z9b(qkcVar, taskCompletionSource));
    }

    @Override // lad
    public final void d(i9d i9dVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(i9dVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(lad.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // q9d
    public final j94[] f(i9d i9dVar) {
        return this.b.a;
    }

    @Override // q9d
    public final boolean g(i9d i9dVar) {
        return this.b.b;
    }

    @Override // q9d
    public final int h(i9d i9dVar) {
        return this.b.c;
    }
}
