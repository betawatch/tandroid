// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class laf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;

    public /* synthetic */ laf(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
