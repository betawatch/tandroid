// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oz3 extends svh {
    public final /* synthetic */ svh a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public oz3(svh svhVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = svhVar;
        this.b = threadPoolExecutor;
    }

    @Override // svh
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // svh
    public final void b(sca scaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(scaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
