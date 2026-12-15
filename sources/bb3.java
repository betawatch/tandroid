// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bb3 extends rz2 {
    public jb3 a;
    public hab b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ jb3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb3(jb3 jb3Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
