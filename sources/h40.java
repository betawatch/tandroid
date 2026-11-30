// default package

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class h40 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Handler b;

    public /* synthetic */ h40(Handler handler, byte b) {
        this.a = b;
        this.b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.post(runnable);
    }
}
