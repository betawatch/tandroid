// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class e93 extends ey2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ f93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e93(f93 f93Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = f93Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
