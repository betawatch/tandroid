// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ry3 extends xpe {
    public final /* synthetic */ xpe a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public ry3(xpe xpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = xpeVar;
        this.b = threadPoolExecutor;
    }

    @Override // xpe
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // xpe
    public final void b(sda sdaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(sdaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
