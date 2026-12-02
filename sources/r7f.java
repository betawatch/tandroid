// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class r7f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ loa b;

    public /* synthetic */ r7f(loa loaVar, byte b) {
        this.a = b;
        this.b = loaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
