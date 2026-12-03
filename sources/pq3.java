// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pq3 implements Executor {
    public static final pq3 b = new pq3(0);
    public static final /* synthetic */ pq3 c = new pq3(1);
    public static final /* synthetic */ pq3 d = new pq3(2);
    public static final /* synthetic */ pq3 e = new pq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ pq3(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
