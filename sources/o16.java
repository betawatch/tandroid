// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
