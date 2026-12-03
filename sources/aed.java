// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class aed extends kdd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aed(vb6 vb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = vb6Var;
    }

    @Override // fed
    public final void a(Status status) {
        this.b.trySetException(new no(status));
    }

    @Override // fed
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // fed
    public final /* bridge */ /* synthetic */ void c(pib pibVar, boolean z) {
        byte b = this.c;
    }

    @Override // fed
    public final void d(cdd cddVar) {
        try {
            k(cddVar);
        } catch (DeadObjectException e) {
            a(fed.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(fed.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // kdd
    public final ab4[] f(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.b;
            default:
                odd oddVar = (odd) cddVar.f.get((vb6) obj);
                if (oddVar == null) {
                    return null;
                }
                return oddVar.a.b;
        }
    }

    @Override // kdd
    public final boolean g(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.c;
            default:
                odd oddVar = (odd) cddVar.f.get((vb6) obj);
                return oddVar != null && oddVar.a.c;
        }
    }

    @Override // kdd
    public final int h(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.d;
            default:
                odd oddVar = (odd) cddVar.f.get((vb6) obj);
                if (oddVar != null) {
                    return oddVar.a.d;
                }
                return -1;
        }
    }

    public final void k(cdd cddVar) {
        switch (this.c) {
            case 0:
                odd oddVar = (odd) this.d;
                pdd pddVar = oddVar.a;
                pddVar.e.a.accept(cddVar.b, this.b);
                vb6 vb6Var = pddVar.a.b;
                if (vb6Var != null) {
                    cddVar.f.put(vb6Var, oddVar);
                    break;
                }
                break;
            default:
                odd oddVar2 = (odd) cddVar.f.remove((vb6) this.d);
                if (oddVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((pe9) oddVar2.b.c).b.accept(cddVar.b, this.b);
                    oddVar2.a.a.b = null;
                    break;
                }
        }
    }

    public aed(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aed(odd oddVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = oddVar;
    }

    private final /* bridge */ /* synthetic */ void i(pib pibVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(pib pibVar, boolean z) {
    }
}
