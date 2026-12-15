// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ka3 extends rz2 {
    public aia a;
    public /* synthetic */ Object b;
    public final /* synthetic */ aia c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(aia aiaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = aiaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.l(this);
    }
}
