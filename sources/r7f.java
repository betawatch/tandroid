// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
