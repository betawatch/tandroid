// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kzh implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zqa b;

    public /* synthetic */ kzh(zqa zqaVar, byte b) {
        this.a = b;
        this.b = zqaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
