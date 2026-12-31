// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rai implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yla b;

    public /* synthetic */ rai(yla ylaVar, byte b) {
        this.a = b;
        this.b = ylaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
