// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m5b extends q13 {
    public Object a;
    public sx7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ p5b d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5b(p5b p5bVar, p13 p13Var) {
        super(p13Var);
        this.d = p5bVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
