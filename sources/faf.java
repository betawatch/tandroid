// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class faf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqa b;

    public /* synthetic */ faf(hqa hqaVar, byte b) {
        this.a = b;
        this.b = hqaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
