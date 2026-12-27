// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uc3 extends p13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ vc3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc3(vc3 vc3Var, o13 o13Var) {
        super(o13Var);
        this.c = vc3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
