// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ta3 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ua3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(ua3 ua3Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = ua3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
