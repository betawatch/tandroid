// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ba3 extends xy2 {
    public Object a;
    public na3 b;
    public lr2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ na3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = na3Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
