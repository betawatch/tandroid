// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p76 extends vnc {
    public final /* synthetic */ m15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p76(Iterator it, m15 m15Var) {
        super(it);
        this.b = m15Var;
    }

    @Override // vnc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
