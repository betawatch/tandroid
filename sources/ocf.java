// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ocf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssa b;

    public /* synthetic */ ocf(ssa ssaVar, byte b) {
        this.a = b;
        this.b = ssaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
