// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mvd extends wud {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mvd(el6 el6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = el6Var;
    }

    @Override // rvd
    public final void a(Status status) {
        this.b.trySetException(new cq(status));
    }

    @Override // rvd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // rvd
    public final /* bridge */ /* synthetic */ void c(s8b s8bVar, boolean z) {
        byte b = this.c;
    }

    @Override // rvd
    public final void d(oud oudVar) {
        try {
            k(oudVar);
        } catch (DeadObjectException e) {
            a(rvd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(rvd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // wud
    public final pg4[] f(oud oudVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((avd) obj).a.b;
            default:
                avd avdVar = (avd) oudVar.f.get((el6) obj);
                if (avdVar == null) {
                    return null;
                }
                return avdVar.a.b;
        }
    }

    @Override // wud
    public final boolean g(oud oudVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((avd) obj).a.c;
            default:
                avd avdVar = (avd) oudVar.f.get((el6) obj);
                return avdVar != null && avdVar.a.c;
        }
    }

    @Override // wud
    public final int h(oud oudVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((avd) obj).a.d;
            default:
                avd avdVar = (avd) oudVar.f.get((el6) obj);
                if (avdVar != null) {
                    return avdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(oud oudVar) {
        switch (this.c) {
            case 0:
                avd avdVar = (avd) this.d;
                bvd bvdVar = avdVar.a;
                bvdVar.e.a.accept(oudVar.b, this.b);
                el6 el6Var = bvdVar.a.b;
                if (el6Var != null) {
                    oudVar.f.put(el6Var, avdVar);
                    break;
                }
                break;
            default:
                avd avdVar2 = (avd) oudVar.f.remove((el6) this.d);
                if (avdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((wq9) avdVar2.b.c).b.accept(oudVar.b, this.b);
                    avdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public mvd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mvd(avd avdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = avdVar;
    }

    private final /* bridge */ /* synthetic */ void i(s8b s8bVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(s8b s8bVar, boolean z) {
    }
}
