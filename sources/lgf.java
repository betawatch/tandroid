// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class lgf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pua b;

    public /* synthetic */ lgf(pua puaVar, byte b) {
        this.a = b;
        this.b = puaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
