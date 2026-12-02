// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class uga extends ey2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vga b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uga(vga vgaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = vgaVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
