// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class q7f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ koa b;

    public /* synthetic */ q7f(koa koaVar, byte b) {
        this.a = b;
        this.b = koaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
