// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uf4 extends xy2 {
    public wf4 a;
    public df4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ wf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf4(wf4 wf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = wf4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
