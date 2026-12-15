// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v0a extends rz2 {
    public aia a;
    public kq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ aia d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0a(aia aiaVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = aiaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.a0(this);
    }
}
