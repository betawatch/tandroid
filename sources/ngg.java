// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ngg extends wfg {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ngg(jb6 jb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = jb6Var;
    }

    @Override // sgg
    public final void a(Status status) {
        this.b.trySetException(new pp(status));
    }

    @Override // sgg
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // sgg
    public final /* bridge */ /* synthetic */ void c(k49 k49Var, boolean z) {
        byte b = this.c;
    }

    @Override // sgg
    public final void d(ofg ofgVar) {
        try {
            k(ofgVar);
        } catch (DeadObjectException e) {
            a(sgg.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(sgg.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // wfg
    public final sa4[] f(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.b;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                if (aggVar == null) {
                    return null;
                }
                return aggVar.a.b;
        }
    }

    @Override // wfg
    public final boolean g(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.c;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                return aggVar != null && aggVar.a.c;
        }
    }

    @Override // wfg
    public final int h(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.d;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                if (aggVar != null) {
                    return aggVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ofg ofgVar) {
        switch (this.c) {
            case 0:
                agg aggVar = (agg) this.d;
                bgg bggVar = aggVar.a;
                bggVar.e.a.accept(ofgVar.b, this.b);
                jb6 jb6Var = bggVar.a.b;
                if (jb6Var != null) {
                    ofgVar.f.put(jb6Var, aggVar);
                    break;
                }
                break;
            default:
                agg aggVar2 = (agg) ofgVar.f.remove((jb6) this.d);
                if (aggVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((td9) aggVar2.b.c).b.accept(ofgVar.b, this.b);
                    aggVar2.a.a.b = null;
                    break;
                }
        }
    }

    public ngg(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ngg(agg aggVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = aggVar;
    }

    private final /* bridge */ /* synthetic */ void i(k49 k49Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(k49 k49Var, boolean z) {
    }
}
