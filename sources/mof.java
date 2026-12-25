// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mof implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f1b b;

    public /* synthetic */ mof(f1b f1bVar, byte b) {
        this.a = b;
        this.b = f1bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
