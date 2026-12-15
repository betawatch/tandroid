// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dh4 extends rz2 {
    public fh4 a;
    public mg4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ fh4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(fh4 fh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = fh4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
