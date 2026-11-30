// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ov5 extends o5c {
    public final /* synthetic */ bt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov5(Iterator it, bt4 bt4Var) {
        super(it);
        this.b = bt4Var;
    }

    @Override // o5c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
