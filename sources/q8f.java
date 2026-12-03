// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class q8f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zoa b;

    public /* synthetic */ q8f(zoa zoaVar, byte b) {
        this.a = b;
        this.b = zoaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
