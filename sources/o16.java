// default package

import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class o16 extends wfc {
    public final /* synthetic */ kw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o16(Iterator it, kw4 kw4Var) {
        super(it);
        this.b = kw4Var;
    }

    @Override // wfc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
