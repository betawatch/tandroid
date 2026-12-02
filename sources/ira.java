// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ira extends ey2 {
    public jn7 a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ kra d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ira(kra kraVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = kraVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, this);
    }
}
