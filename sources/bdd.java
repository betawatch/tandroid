// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bdd extends lcd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bdd(cb6 cb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = cb6Var;
    }

    @Override // gdd
    public final void a(Status status) {
        this.b.trySetException(new zn(status));
    }

    @Override // gdd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // gdd
    public final /* bridge */ /* synthetic */ void c(pob pobVar, boolean z) {
        byte b = this.c;
    }

    @Override // gdd
    public final void d(dcd dcdVar) {
        try {
            k(dcdVar);
        } catch (DeadObjectException e) {
            a(gdd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(gdd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // lcd
    public final ha4[] f(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.b;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                if (pcdVar == null) {
                    return null;
                }
                return pcdVar.a.b;
        }
    }

    @Override // lcd
    public final boolean g(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.c;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                return pcdVar != null && pcdVar.a.c;
        }
    }

    @Override // lcd
    public final int h(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.d;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                if (pcdVar != null) {
                    return pcdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(dcd dcdVar) {
        switch (this.c) {
            case 0:
                pcd pcdVar = (pcd) this.d;
                qcd qcdVar = pcdVar.a;
                qcdVar.e.a.accept(dcdVar.b, this.b);
                cb6 cb6Var = qcdVar.a.b;
                if (cb6Var != null) {
                    dcdVar.f.put(cb6Var, pcdVar);
                    break;
                }
                break;
            default:
                pcd pcdVar2 = (pcd) dcdVar.f.remove((cb6) this.d);
                if (pcdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((zd9) pcdVar2.b.c).b.accept(dcdVar.b, this.b);
                    pcdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public bdd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bdd(pcd pcdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = pcdVar;
    }

    private final /* bridge */ /* synthetic */ void i(pob pobVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(pob pobVar, boolean z) {
    }
}
