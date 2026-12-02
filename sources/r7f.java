// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
