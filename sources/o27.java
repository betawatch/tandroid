// default package

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o27 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o27(kq2 kq2Var, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        this.b = kq2Var;
        this.c = cancellationToken;
        this.d = cancellationTokenSource;
        this.e = callable;
        this.f = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj3;
                String str = (String) obj4;
                u27 u27Var = (u27) obj;
                if (u27Var.C0 == this) {
                    u27Var.C0 = null;
                    w8d w8dVar = u27Var.A0;
                    if (w8dVar != null || u27Var.z0) {
                        if (u27Var.z0) {
                            return;
                        }
                        u27Var.T(true, w8dVar, (String) obj5, "");
                        return;
                    }
                    u27Var.u0 = str;
                    TLObject g2 = rd7Var.g2(str);
                    if (g2 instanceof w8d) {
                        u27Var.R((w8d) g2);
                        return;
                    }
                    s5e s5eVar = new s5e();
                    s5eVar.username = u27Var.u0;
                    u27Var.x0 = ConnectionsManager.getInstance(u27Var.f).sendRequest(s5eVar, new cv0((Object) this, str, (Object) rd7Var, obj2, (byte) 8));
                    return;
                }
                return;
            default:
                kq2 kq2Var = (kq2) obj5;
                CancellationToken cancellationToken = (CancellationToken) obj4;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj3;
                Callable callable = (Callable) obj2;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                AtomicBoolean atomicBoolean = (AtomicBoolean) kq2Var.c;
                try {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            kq2Var.h();
                            atomicBoolean.set(true);
                        }
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        }
                        Object call = callable.call();
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        } else {
                            taskCompletionSource.setResult(call);
                            return;
                        }
                    } catch (RuntimeException e) {
                        throw new jh7("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    } else {
                        taskCompletionSource.setException(e2);
                        return;
                    }
                }
        }
    }

    public o27(u27 u27Var, String str, String str2, rd7 rd7Var, hg7 hg7Var) {
        this.f = u27Var;
        this.b = str;
        this.c = str2;
        this.d = rd7Var;
        this.e = hg7Var;
    }
}
