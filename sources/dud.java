// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dud extends ntd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dud(cl6 cl6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = cl6Var;
    }

    @Override // iud
    public final void a(Status status) {
        this.b.trySetException(new cq(status));
    }

    @Override // iud
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // iud
    public final /* bridge */ /* synthetic */ void c(t7b t7bVar, boolean z) {
        byte b = this.c;
    }

    @Override // iud
    public final void d(ftd ftdVar) {
        try {
            k(ftdVar);
        } catch (DeadObjectException e) {
            a(iud.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(iud.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // ntd
    public final ng4[] f(ftd ftdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rtd) obj).a.b;
            default:
                rtd rtdVar = (rtd) ftdVar.f.get((cl6) obj);
                if (rtdVar == null) {
                    return null;
                }
                return rtdVar.a.b;
        }
    }

    @Override // ntd
    public final boolean g(ftd ftdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rtd) obj).a.c;
            default:
                rtd rtdVar = (rtd) ftdVar.f.get((cl6) obj);
                return rtdVar != null && rtdVar.a.c;
        }
    }

    @Override // ntd
    public final int h(ftd ftdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rtd) obj).a.d;
            default:
                rtd rtdVar = (rtd) ftdVar.f.get((cl6) obj);
                if (rtdVar != null) {
                    return rtdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ftd ftdVar) {
        switch (this.c) {
            case 0:
                rtd rtdVar = (rtd) this.d;
                std stdVar = rtdVar.a;
                stdVar.e.a.accept(ftdVar.b, this.b);
                cl6 cl6Var = stdVar.a.b;
                if (cl6Var != null) {
                    ftdVar.f.put(cl6Var, rtdVar);
                    break;
                }
                break;
            default:
                rtd rtdVar2 = (rtd) ftdVar.f.remove((cl6) this.d);
                if (rtdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((wp9) rtdVar2.b.c).b.accept(ftdVar.b, this.b);
                    rtdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public dud(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dud(rtd rtdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = rtdVar;
    }

    private final /* bridge */ /* synthetic */ void i(t7b t7bVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(t7b t7bVar, boolean z) {
    }
}
