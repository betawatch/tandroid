// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cdd extends mcd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cdd(cb6 cb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = cb6Var;
    }

    @Override // hdd
    public final void a(Status status) {
        this.b.trySetException(new zn(status));
    }

    @Override // hdd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // hdd
    public final /* bridge */ /* synthetic */ void c(qob qobVar, boolean z) {
        byte b = this.c;
    }

    @Override // hdd
    public final void d(ecd ecdVar) {
        try {
            k(ecdVar);
        } catch (DeadObjectException e) {
            a(hdd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(hdd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // mcd
    public final ga4[] f(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.b;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                if (qcdVar == null) {
                    return null;
                }
                return qcdVar.a.b;
        }
    }

    @Override // mcd
    public final boolean g(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.c;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                return qcdVar != null && qcdVar.a.c;
        }
    }

    @Override // mcd
    public final int h(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.d;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                if (qcdVar != null) {
                    return qcdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ecd ecdVar) {
        switch (this.c) {
            case 0:
                qcd qcdVar = (qcd) this.d;
                rcd rcdVar = qcdVar.a;
                rcdVar.e.a.accept(ecdVar.b, this.b);
                cb6 cb6Var = rcdVar.a.b;
                if (cb6Var != null) {
                    ecdVar.f.put(cb6Var, qcdVar);
                    break;
                }
                break;
            default:
                qcd qcdVar2 = (qcd) ecdVar.f.remove((cb6) this.d);
                if (qcdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((ae9) qcdVar2.b.c).b.accept(ecdVar.b, this.b);
                    qcdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public cdd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cdd(qcd qcdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = qcdVar;
    }

    private final /* bridge */ /* synthetic */ void i(qob qobVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(qob qobVar, boolean z) {
    }
}
