// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p16 extends bye {
    public final /* synthetic */ gx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p16(Iterator it, gx4 gx4Var) {
        super(it);
        this.b = gx4Var;
    }

    @Override // bye
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
