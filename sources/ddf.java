// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ddf extends ncf {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ddf(wk6 wk6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = wk6Var;
    }

    @Override // idf
    public final void a(Status status) {
        this.b.trySetException(new aq(status));
    }

    @Override // idf
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // idf
    public final /* bridge */ /* synthetic */ void c(m7b m7bVar, boolean z) {
        byte b = this.c;
    }

    @Override // idf
    public final void d(fcf fcfVar) {
        try {
            k(fcfVar);
        } catch (DeadObjectException e) {
            a(idf.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(idf.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // ncf
    public final hg4[] f(fcf fcfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rcf) obj).a.b;
            default:
                rcf rcfVar = (rcf) fcfVar.f.get((wk6) obj);
                if (rcfVar == null) {
                    return null;
                }
                return rcfVar.a.b;
        }
    }

    @Override // ncf
    public final boolean g(fcf fcfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rcf) obj).a.c;
            default:
                rcf rcfVar = (rcf) fcfVar.f.get((wk6) obj);
                return rcfVar != null && rcfVar.a.c;
        }
    }

    @Override // ncf
    public final int h(fcf fcfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rcf) obj).a.d;
            default:
                rcf rcfVar = (rcf) fcfVar.f.get((wk6) obj);
                if (rcfVar != null) {
                    return rcfVar.a.d;
                }
                return -1;
        }
    }

    public final void k(fcf fcfVar) {
        switch (this.c) {
            case 0:
                rcf rcfVar = (rcf) this.d;
                scf scfVar = rcfVar.a;
                scfVar.e.a.accept(fcfVar.b, this.b);
                wk6 wk6Var = scfVar.a.b;
                if (wk6Var != null) {
                    fcfVar.f.put(wk6Var, rcfVar);
                    break;
                }
                break;
            default:
                rcf rcfVar2 = (rcf) fcfVar.f.remove((wk6) this.d);
                if (rcfVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((rp9) rcfVar2.b.c).b.accept(fcfVar.b, this.b);
                    rcfVar2.a.a.b = null;
                    break;
                }
        }
    }

    public ddf(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ddf(rcf rcfVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = rcfVar;
    }

    private final /* bridge */ /* synthetic */ void i(m7b m7bVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(m7b m7bVar, boolean z) {
    }
}
