// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sw9 extends ey2 {
    public sda a;
    public jn7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ sda d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw9(sda sdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.d = sdaVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.E(this);
    }
}
