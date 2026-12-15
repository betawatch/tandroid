// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ka3 extends rz2 {
    public cia a;
    public /* synthetic */ Object b;
    public final /* synthetic */ cia c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(cia ciaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = ciaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.l(this);
    }
}
