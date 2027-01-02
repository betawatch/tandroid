// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lgg extends sfg {
    public final cre b;
    public final TaskCompletionSource c;
    public final cj2 d;

    public lgg(int i, cre creVar, TaskCompletionSource taskCompletionSource, cj2 cj2Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = creVar;
        this.d = cj2Var;
        if (i == 2 && creVar.b) {
            ld6.l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // ngg
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 14:
                a = c0h.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i != 8) {
                    if (str == null) {
                        str = joh.a(i2);
                    }
                    a = new ti4(str);
                    break;
                } else {
                    if (str == null) {
                        str = joh.a(i2);
                    }
                    a = new s50(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // ngg
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // ngg
    public final void c(ubg ubgVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) ubgVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new lq8(ubgVar, taskCompletionSource));
    }

    @Override // ngg
    public final void d(kfg kfgVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(kfgVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ngg.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // sfg
    public final a94[] f(kfg kfgVar) {
        return this.b.a;
    }

    @Override // sfg
    public final boolean g(kfg kfgVar) {
        return this.b.b;
    }

    @Override // sfg
    public final int h(kfg kfgVar) {
        return this.b.c;
    }
}
