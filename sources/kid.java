// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kid extends uhd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kid(pe6 pe6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = pe6Var;
    }

    @Override // pid
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override // pid
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // pid
    public final /* bridge */ /* synthetic */ void c(sgc sgcVar, boolean z) {
        byte b = this.c;
    }

    @Override // pid
    public final void d(mhd mhdVar) {
        try {
            k(mhdVar);
        } catch (DeadObjectException e) {
            a(pid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(pid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // uhd
    public final yb4[] f(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.b;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                if (yhdVar == null) {
                    return null;
                }
                return yhdVar.a.b;
        }
    }

    @Override // uhd
    public final boolean g(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.c;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                return yhdVar != null && yhdVar.a.c;
        }
    }

    @Override // uhd
    public final int h(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.d;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                if (yhdVar != null) {
                    return yhdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(mhd mhdVar) {
        switch (this.c) {
            case 0:
                yhd yhdVar = (yhd) this.d;
                zhd zhdVar = yhdVar.a;
                zhdVar.e.a.accept(mhdVar.b, this.b);
                pe6 pe6Var = zhdVar.a.b;
                if (pe6Var != null) {
                    mhdVar.f.put(pe6Var, yhdVar);
                    break;
                }
                break;
            default:
                yhd yhdVar2 = (yhd) mhdVar.f.remove((pe6) this.d);
                if (yhdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((gi9) yhdVar2.b.c).b.accept(mhdVar.b, this.b);
                    yhdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public kid(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kid(yhd yhdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = yhdVar;
    }

    private final /* bridge */ /* synthetic */ void i(sgc sgcVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(sgc sgcVar, boolean z) {
    }
}
