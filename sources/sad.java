// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sad extends cad {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sad(w96 w96Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = w96Var;
    }

    @Override // xad
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override // xad
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // xad
    public final /* bridge */ /* synthetic */ void c(nmb nmbVar, boolean z) {
        byte b = this.c;
    }

    @Override // xad
    public final void d(u9d u9dVar) {
        try {
            k(u9dVar);
        } catch (DeadObjectException e) {
            a(xad.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(xad.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // cad
    public final da4[] f(u9d u9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gad) obj).a.b;
            default:
                gad gadVar = (gad) u9dVar.f.get((w96) obj);
                if (gadVar == null) {
                    return null;
                }
                return gadVar.a.b;
        }
    }

    @Override // cad
    public final boolean g(u9d u9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gad) obj).a.c;
            default:
                gad gadVar = (gad) u9dVar.f.get((w96) obj);
                return gadVar != null && gadVar.a.c;
        }
    }

    @Override // cad
    public final int h(u9d u9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gad) obj).a.d;
            default:
                gad gadVar = (gad) u9dVar.f.get((w96) obj);
                if (gadVar != null) {
                    return gadVar.a.d;
                }
                return -1;
        }
    }

    public final void k(u9d u9dVar) {
        switch (this.c) {
            case 0:
                gad gadVar = (gad) this.d;
                had hadVar = gadVar.a;
                hadVar.e.a.accept(u9dVar.b, this.b);
                w96 w96Var = hadVar.a.b;
                if (w96Var != null) {
                    u9dVar.f.put(w96Var, gadVar);
                    break;
                }
                break;
            default:
                gad gadVar2 = (gad) u9dVar.f.remove((w96) this.d);
                if (gadVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((yb9) gadVar2.b.c).b.accept(u9dVar.b, this.b);
                    gadVar2.a.a.b = null;
                    break;
                }
        }
    }

    public sad(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sad(gad gadVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = gadVar;
    }

    private final /* bridge */ /* synthetic */ void i(nmb nmbVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(nmb nmbVar, boolean z) {
    }
}
