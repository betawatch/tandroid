// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class igg extends sfg {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public igg(g96 g96Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = g96Var;
    }

    @Override // ngg
    public final void a(Status status) {
        this.b.trySetException(new pp(status));
    }

    @Override // ngg
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // ngg
    public final /* bridge */ /* synthetic */ void c(ubg ubgVar, boolean z) {
        byte b = this.c;
    }

    @Override // ngg
    public final void d(kfg kfgVar) {
        try {
            k(kfgVar);
        } catch (DeadObjectException e) {
            a(ngg.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(ngg.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // sfg
    public final a94[] f(kfg kfgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((wfg) obj).a.b;
            default:
                wfg wfgVar = (wfg) kfgVar.f.get((g96) obj);
                if (wfgVar == null) {
                    return null;
                }
                return wfgVar.a.b;
        }
    }

    @Override // sfg
    public final boolean g(kfg kfgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((wfg) obj).a.c;
            default:
                wfg wfgVar = (wfg) kfgVar.f.get((g96) obj);
                return wfgVar != null && wfgVar.a.c;
        }
    }

    @Override // sfg
    public final int h(kfg kfgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((wfg) obj).a.d;
            default:
                wfg wfgVar = (wfg) kfgVar.f.get((g96) obj);
                if (wfgVar != null) {
                    return wfgVar.a.d;
                }
                return -1;
        }
    }

    public final void k(kfg kfgVar) {
        switch (this.c) {
            case 0:
                wfg wfgVar = (wfg) this.d;
                xfg xfgVar = wfgVar.a;
                xfgVar.e.a.accept(kfgVar.b, this.b);
                g96 g96Var = xfgVar.a.b;
                if (g96Var != null) {
                    kfgVar.f.put(g96Var, wfgVar);
                    break;
                }
                break;
            default:
                wfg wfgVar2 = (wfg) kfgVar.f.remove((g96) this.d);
                if (wfgVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((aa9) wfgVar2.b.c).b.accept(kfgVar.b, this.b);
                    wfgVar2.a.a.b = null;
                    break;
                }
        }
    }

    public igg(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public igg(wfg wfgVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = wfgVar;
    }

    private final /* bridge */ /* synthetic */ void i(ubg ubgVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(ubg ubgVar, boolean z) {
    }
}
