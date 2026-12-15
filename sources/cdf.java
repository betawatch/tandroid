// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class cdf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysa b;

    public /* synthetic */ cdf(ysa ysaVar, byte b) {
        this.a = b;
        this.b = ysaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
