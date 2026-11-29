// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class i5f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fma b;

    public /* synthetic */ i5f(fma fmaVar, byte b) {
        this.a = b;
        this.b = fmaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
