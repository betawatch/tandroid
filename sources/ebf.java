// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ebf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qra b;

    public /* synthetic */ ebf(qra qraVar, byte b) {
        this.a = b;
        this.b = qraVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
