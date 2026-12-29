// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jh3 implements nh3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ jh3(mh3 mh3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = mh3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // nh3
    public final ScheduledFuture a(be3 be3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                return mh3Var.b.scheduleAtFixedRate(new kh3(mh3Var, runnable, be3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return mh3Var.b.scheduleWithFixedDelay(new kh3(mh3Var, runnable, be3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
