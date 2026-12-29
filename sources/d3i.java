// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class d3i implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssa b;

    public /* synthetic */ d3i(ssa ssaVar, byte b) {
        this.a = b;
        this.b = ssaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
