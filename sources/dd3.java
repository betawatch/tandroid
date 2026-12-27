// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dd3 extends q13 {
    public ld3 a;
    public rjb b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ld3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd3(ld3 ld3Var, p13 p13Var) {
        super(p13Var);
        this.e = ld3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
