// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class q8f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ apa b;

    public /* synthetic */ q8f(apa apaVar, byte b) {
        this.a = b;
        this.b = apaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
