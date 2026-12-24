// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kl5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public kl5(Looper looper) {
        this.a = (byte) 0;
        this.b = new yj9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yj9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new i3a(runnable, (byte) 0));
                break;
            default:
                ((yj9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ kl5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
