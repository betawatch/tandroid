// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class op4 extends xy2 {
    public pp4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ pp4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op4(pp4 pp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = pp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
