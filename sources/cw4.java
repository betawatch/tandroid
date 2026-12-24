// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cw4 extends dw4 {
    public final /* synthetic */ Iterable[] a;

    public cw4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        bw4 bw4Var = new bw4(this, this.a.length);
        r76 r76Var = new r76();
        r76Var.b = q76.e;
        r76Var.c = bw4Var;
        return r76Var;
    }
}
