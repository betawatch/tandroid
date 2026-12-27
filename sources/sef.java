// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sef extends cef {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sef(yk6 yk6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = yk6Var;
    }

    @Override // xef
    public final void a(Status status) {
        this.b.trySetException(new aq(status));
    }

    @Override // xef
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // xef
    public final /* bridge */ /* synthetic */ void c(l8b l8bVar, boolean z) {
        byte b = this.c;
    }

    @Override // xef
    public final void d(udf udfVar) {
        try {
            k(udfVar);
        } catch (DeadObjectException e) {
            a(xef.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(xef.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // cef
    public final ig4[] f(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.b;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                if (gefVar == null) {
                    return null;
                }
                return gefVar.a.b;
        }
    }

    @Override // cef
    public final boolean g(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.c;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                return gefVar != null && gefVar.a.c;
        }
    }

    @Override // cef
    public final int h(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.d;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                if (gefVar != null) {
                    return gefVar.a.d;
                }
                return -1;
        }
    }

    public final void k(udf udfVar) {
        switch (this.c) {
            case 0:
                gef gefVar = (gef) this.d;
                hef hefVar = gefVar.a;
                hefVar.e.a.accept(udfVar.b, this.b);
                yk6 yk6Var = hefVar.a.b;
                if (yk6Var != null) {
                    udfVar.f.put(yk6Var, gefVar);
                    break;
                }
                break;
            default:
                gef gefVar2 = (gef) udfVar.f.remove((yk6) this.d);
                if (gefVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((qq9) gefVar2.b.c).b.accept(udfVar.b, this.b);
                    gefVar2.a.a.b = null;
                    break;
                }
        }
    }

    public sef(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sef(gef gefVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = gefVar;
    }

    private final /* bridge */ /* synthetic */ void i(l8b l8bVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(l8b l8bVar, boolean z) {
    }
}
