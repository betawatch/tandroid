// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class noa extends ey2 {
    public ooa a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ooa c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noa(ooa ooaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = ooaVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
