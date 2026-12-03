// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
