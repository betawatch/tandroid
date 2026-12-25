// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aw4 extends bw4 {
    public final /* synthetic */ Iterable[] a;

    public aw4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        zv4 zv4Var = new zv4(this, this.a.length);
        o76 o76Var = new o76();
        o76Var.b = n76.e;
        o76Var.c = zv4Var;
        return o76Var;
    }
}
