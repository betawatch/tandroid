// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mid extends whd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mid(re6 re6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = re6Var;
    }

    @Override // rid
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override // rid
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // rid
    public final /* bridge */ /* synthetic */ void c(ugc ugcVar, boolean z) {
        byte b = this.c;
    }

    @Override // rid
    public final void d(ohd ohdVar) {
        try {
            k(ohdVar);
        } catch (DeadObjectException e) {
            a(rid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(rid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // whd
    public final yb4[] f(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.b;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                if (aidVar == null) {
                    return null;
                }
                return aidVar.a.b;
        }
    }

    @Override // whd
    public final boolean g(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.c;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                return aidVar != null && aidVar.a.c;
        }
    }

    @Override // whd
    public final int h(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.d;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                if (aidVar != null) {
                    return aidVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ohd ohdVar) {
        switch (this.c) {
            case 0:
                aid aidVar = (aid) this.d;
                bid bidVar = aidVar.a;
                bidVar.e.a.accept(ohdVar.b, this.b);
                re6 re6Var = bidVar.a.b;
                if (re6Var != null) {
                    ohdVar.f.put(re6Var, aidVar);
                    break;
                }
                break;
            default:
                aid aidVar2 = (aid) ohdVar.f.remove((re6) this.d);
                if (aidVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((ii9) aidVar2.b.c).b.accept(ohdVar.b, this.b);
                    aidVar2.a.a.b = null;
                    break;
                }
        }
    }

    public mid(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mid(aid aidVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = aidVar;
    }

    private final /* bridge */ /* synthetic */ void i(ugc ugcVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(ugc ugcVar, boolean z) {
    }
}
