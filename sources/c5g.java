// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c5g extends m4g {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c5g(te6 te6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = te6Var;
    }

    @Override // h5g
    public final void a(Status status) {
        this.b.trySetException(new np(status));
    }

    @Override // h5g
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // h5g
    public final /* bridge */ /* synthetic */ void c(cj9 cj9Var, boolean z) {
        byte b = this.c;
    }

    @Override // h5g
    public final void d(e4g e4gVar) {
        try {
            k(e4gVar);
        } catch (DeadObjectException e) {
            a(h5g.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(h5g.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // m4g
    public final sc4[] f(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.b;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                if (q4gVar == null) {
                    return null;
                }
                return q4gVar.a.b;
        }
    }

    @Override // m4g
    public final boolean g(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.c;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                return q4gVar != null && q4gVar.a.c;
        }
    }

    @Override // m4g
    public final int h(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.d;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                if (q4gVar != null) {
                    return q4gVar.a.d;
                }
                return -1;
        }
    }

    public final void k(e4g e4gVar) {
        switch (this.c) {
            case 0:
                q4g q4gVar = (q4g) this.d;
                r4g r4gVar = q4gVar.a;
                r4gVar.e.a.accept(e4gVar.b, this.b);
                te6 te6Var = r4gVar.a.b;
                if (te6Var != null) {
                    e4gVar.f.put(te6Var, q4gVar);
                    break;
                }
                break;
            default:
                q4g q4gVar2 = (q4g) e4gVar.f.remove((te6) this.d);
                if (q4gVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((lh9) q4gVar2.b.c).b.accept(e4gVar.b, this.b);
                    q4gVar2.a.a.b = null;
                    break;
                }
        }
    }

    public c5g(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c5g(q4g q4gVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = q4gVar;
    }

    private final /* bridge */ /* synthetic */ void i(cj9 cj9Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(cj9 cj9Var, boolean z) {
    }
}
