// default package

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements wd, Continuation, qo7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ pe(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 9:
                runnable.run();
                break;
            case 10:
                runnable.run();
                break;
            case 11:
                runnable.run();
                break;
            case 12:
                runnable.run();
                break;
            case 13:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
        return true;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                eeVar.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                runnable.run();
                break;
            case 5:
                runnable.run();
                break;
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                runnable.run();
                break;
            case 7:
                runnable.run();
                break;
            case 8:
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 15:
                runnable.run();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        this.b.run();
        return Tasks.forResult(null);
    }
}
