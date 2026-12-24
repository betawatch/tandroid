// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class kgf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pua b;

    public /* synthetic */ kgf(pua puaVar, byte b) {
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
