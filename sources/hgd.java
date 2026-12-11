// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hgd extends rfd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hgd(qd6 qd6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = qd6Var;
    }

    @Override // mgd
    public final void a(Status status) {
        this.b.trySetException(new ap(status));
    }

    @Override // mgd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // mgd
    public final /* bridge */ /* synthetic */ void c(qec qecVar, boolean z) {
        byte b = this.c;
    }

    @Override // mgd
    public final void d(jfd jfdVar) {
        try {
            k(jfdVar);
        } catch (DeadObjectException e) {
            a(mgd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(mgd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // rfd
    public final hb4[] f(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.b;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                if (vfdVar == null) {
                    return null;
                }
                return vfdVar.a.b;
        }
    }

    @Override // rfd
    public final boolean g(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.c;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                return vfdVar != null && vfdVar.a.c;
        }
    }

    @Override // rfd
    public final int h(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.d;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                if (vfdVar != null) {
                    return vfdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(jfd jfdVar) {
        switch (this.c) {
            case 0:
                vfd vfdVar = (vfd) this.d;
                wfd wfdVar = vfdVar.a;
                wfdVar.e.a.accept(jfdVar.b, this.b);
                qd6 qd6Var = wfdVar.a.b;
                if (qd6Var != null) {
                    jfdVar.f.put(qd6Var, vfdVar);
                    break;
                }
                break;
            default:
                vfd vfdVar2 = (vfd) jfdVar.f.remove((qd6) this.d);
                if (vfdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((ah9) vfdVar2.b.c).b.accept(jfdVar.b, this.b);
                    vfdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public hgd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hgd(vfd vfdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = vfdVar;
    }

    private final /* bridge */ /* synthetic */ void i(qec qecVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(qec qecVar, boolean z) {
    }
}
